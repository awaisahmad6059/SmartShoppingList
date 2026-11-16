package com.awais.smartshoppinglist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.awais.smartshoppinglist.R
import com.awais.smartshoppinglist.databinding.FragmentSettingsBinding
import com.awais.smartshoppinglist.utils.PreferenceHelper

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentTheme = PreferenceHelper.themeMode
        binding.radioSystem.isChecked = currentTheme == 0
        binding.radioLight.isChecked = currentTheme == 1
        binding.radioDark.isChecked = currentTheme == 2

        binding.themeGroup.setOnCheckedChangeListener { _, checkedId ->
            val mode = when (checkedId) {
                R.id.radioLight -> 1
                R.id.radioDark -> 2
                else -> 0
            }
            PreferenceHelper.themeMode = mode
            when (mode) {
                1 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                2 -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                else -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
            }
            requireActivity().recreate()
        }

        binding.btnClearHistory.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle(R.string.clear_history)
                .setMessage(R.string.clear_history_confirm)
                .setPositiveButton(R.string.clear) { _, _ ->
                    PreferenceHelper.clearAll()
                }
                .setNegativeButton(R.string.cancel, null)
                .show()
        }

        binding.tvAppVersion.text = "v1.0.0"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
