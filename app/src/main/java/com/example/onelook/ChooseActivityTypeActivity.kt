package com.example.onelook

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class ChooseActivityTypeActivity : AppCompatActivity() {

    private val viewModel: ChooseActivityTypeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_choose_activity_type)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val typesList: RecyclerView = findViewById(R.id.typesList)
        val startButton: TextView = findViewById(R.id.startButton)
        val closeButton: ImageButton = findViewById(R.id.closeButton)

        val adapter = ActivityTypeAdapter { type -> viewModel.selectType(type.id) }
        typesList.layoutManager = GridLayoutManager(this, SPAN_COUNT)
        typesList.adapter = adapter

        closeButton.setOnClickListener { finish() }

        startButton.setOnClickListener {
            val type = viewModel.types.value.find { it.id == viewModel.selectedTypeId.value }
            if (type != null) {
                val message = getString(R.string.activity_started, getString(type.name))
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.types.collect { types -> adapter.submitList(types) }
                }
                launch {
                    viewModel.selectedTypeId.collect { id ->
                        adapter.setSelected(id)
                        // кнопка неактивна, поки не вибрано жодної категорії
                        startButton.isEnabled = id != null
                    }
                }
            }
        }
    }

    companion object {
        private const val SPAN_COUNT = 4
    }
}
