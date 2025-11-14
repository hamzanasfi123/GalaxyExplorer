package com.example.galaxyexplorer.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.galaxyexplorer.R
import com.example.galaxyexplorer.data.SampleGalaxies
import com.example.galaxyexplorer.databinding.FragmentGalaxyListBinding

class GalaxyListFragment : Fragment() {

    private var _binding: FragmentGalaxyListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: GalaxyAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalaxyListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val galaxies = SampleGalaxies.GALAXIES

        adapter = GalaxyAdapter(galaxies) { galaxy ->
            // Navigate to detail, pass id
            val bundle = bundleOf("galaxyId" to galaxy.id)
            findNavController().navigate(R.id.action_list_to_detail, bundle)
        }

        binding.rvGalaxies.adapter = adapter
        binding.rvGalaxies.setHasFixedSize(true)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}