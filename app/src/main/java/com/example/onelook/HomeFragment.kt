package com.example.onelook

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val greetingText: TextView = view.findViewById(R.id.greetingText)
        val user = UserStorage(requireContext()).getUser()
        greetingText.text = getString(R.string.greeting, user?.name ?: "")
    }
}
