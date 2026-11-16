package com.awais.smartshoppinglist.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.awais.smartshoppinglist.R
import com.awais.smartshoppinglist.database.entities.ShoppingItem
import com.awais.smartshoppinglist.databinding.ItemHomeBinding
import com.awais.smartshoppinglist.utils.DateUtils

class ItemHomeAdapter(
    private val onToggle: (ShoppingItem, Boolean) -> Unit,
    private val onDelete: (ShoppingItem) -> Unit
) : RecyclerView.Adapter<ItemHomeAdapter.ItemViewHolder>() {

    private var items = emptyList<ShoppingItem>()

    fun submitList(list: List<ShoppingItem>) {
        items = list
        notifyDataSetChanged()
    }

    inner class ItemViewHolder(private val binding: ItemHomeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ShoppingItem) {
            binding.tvItemName.text = item.name
            binding.tvDate.text = DateUtils.formatDateTime(item.createdAt)

            val cb: CheckBox = binding.cbPurchased
            cb.isChecked = item.isPurchased
            cb.setOnCheckedChangeListener(null)
            cb.setOnCheckedChangeListener { _, isChecked ->
                onToggle(item, isChecked)
            }

            binding.btnDelete.setOnClickListener { onDelete(item) }

            if (item.isPurchased) {
                binding.tvItemName.paintFlags = binding.tvItemName.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
                binding.tvItemName.setTextColor(androidx.core.content.ContextCompat.getColor(binding.root.context, R.color.colorOnSurfaceVariant))
            } else {
                binding.tvItemName.paintFlags = binding.tvItemName.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
                binding.tvItemName.setTextColor(androidx.core.content.ContextCompat.getColor(binding.root.context, R.color.colorOnSurface))
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemHomeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
