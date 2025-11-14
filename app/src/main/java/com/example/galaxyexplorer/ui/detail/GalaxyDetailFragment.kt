package com.example.galaxyexplorer.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.galaxyexplorer.data.SampleGalaxies
import com.example.galaxyexplorer.databinding.FragmentGalaxyDetailBinding

class GalaxyDetailFragment : Fragment() {

    private var _binding: FragmentGalaxyDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalaxyDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val galaxyId = arguments?.getInt("galaxyId") ?: return
        val galaxy = SampleGalaxies.GALAXIES.firstOrNull { it.id == galaxyId } ?: return

        // Set action bar title
        activity?.title = galaxy.name

        binding.tvDetailName.text = galaxy.name
        binding.tvDetailDesc.text = galaxy.description

        Glide.with(requireContext())
            .load(galaxy.imageUrl)
            .centerCrop()
            .into(binding.imgDetail)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}