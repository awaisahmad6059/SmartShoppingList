package com.awais.smartshoppinglist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.awais.smartshoppinglist.R
import com.awais.smartshoppinglist.database.entities.ShoppingItem
import com.awais.smartshoppinglist.databinding.FragmentHomeBinding
import com.awais.smartshoppinglist.ui.adapter.ItemHomeAdapter
import com.awais.smartshoppinglist.viewmodel.ShoppingViewModel
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ShoppingViewModel by viewModels()
    private lateinit var adapter: ItemHomeAdapter

    companion object {
        fun newInstance(): HomeFragment = HomeFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ItemHomeAdapter(
            onToggle = { item, isPurchased ->
                viewModel.toggleItem(item, isPurchased)
            },
            onDelete = { item ->
                viewModel.deleteItem(item)
            }
        )

        binding.recyclerView.adapter = adapter

        binding.btnAddItem.setOnClickListener {
            val name = binding.etItemName.text.toString().trim()
            if (name.isEmpty()) {
                binding.etItemName.error = getString(R.string.enter_item_name)
                return@setOnClickListener
            }
            viewModel.addItem(name)
            binding.etItemName.setText("")
            binding.etItemName.requestFocus()
            Toast.makeText(requireContext(), R.string.item_added, Toast.LENGTH_SHORT).show()
        }

        // Allow "Enter" key to add item
        binding.etItemName.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val name = binding.etItemName.text.toString().trim()
                if (name.isNotEmpty()) {
                    viewModel.addItem(name)
                    binding.etItemName.setText("")
                    Toast.makeText(requireContext(), R.string.item_added, Toast.LENGTH_SHORT).show()
                }
                true
            } else false
        }

        viewModel.items.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvItemCount.text = "${items.count { !it.isPurchased }} remaining"
            binding.tvPurchasedCount.text = "${items.count { it.isPurchased }} purchased"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
