package com.example.entreniplus

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.entreniplus.databinding.FragmentNosotrosBinding

class NosotrosFragment : Fragment() {

    private lateinit var binding: FragmentNosotrosBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentNosotrosBinding.inflate(inflater, container, false)
        return binding.root
    }
}