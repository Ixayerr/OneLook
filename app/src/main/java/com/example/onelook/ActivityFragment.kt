package com.example.onelook

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.launch

class ActivityFragment : Fragment(R.layout.fragment_activity) {

    private val viewModel: ActivityViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = UserActivityAdapter()
        val activitiesList: RecyclerView = view.findViewById(R.id.activitiesList)
        activitiesList.layoutManager = LinearLayoutManager(requireContext())
        activitiesList.adapter = adapter

        view.findViewById<View>(R.id.startActivityButton).setOnClickListener {
            startActivity(Intent(requireContext(), ChooseActivityTypeActivity::class.java))
        }

        // стрілка назад повертає на головний фрагмент
        view.findViewById<View>(R.id.backButton).setOnClickListener {
            requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)
                .selectedItemId = R.id.homeFragment
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.activities.collect { activities ->
                    adapter.submitList(activities)
                }
            }
        }
    }
}
