package com.awais.smartshoppinglist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.awais.smartshoppinglist.R
import com.awais.smartshoppinglist.databinding.FragmentHistoryBinding
import com.awais.smartshoppinglist.ui.adapter.HistoryAdapter
import com.awais.smartshoppinglist.viewmodel.ShoppingViewModel
import kotlinx.coroutines.launch

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ShoppingViewModel by viewModels()
    private lateinit var adapter: HistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = HistoryAdapter()
        binding.recyclerView.adapter = adapter

        binding.btnClearCompleted.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle(R.string.clear_history)
                .setMessage(R.string.clear_history_confirm)
                .setPositiveButton(R.string.clear) { _, _ ->
                    viewModel.clearCompleted()
                    Toast.makeText(requireContext(), R.string.history_cleared, Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton(R.string.cancel, null)
                .show()
        }

        viewModel.items.observe(viewLifecycleOwner) { items ->
            val completed = items.filter { it.isPurchased }
            adapter.submitList(completed)
            binding.emptyHistory.visibility = if (completed.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
            binding.recyclerView.visibility = if (completed.isEmpty()) android.view.View.GONE else android.view.View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
