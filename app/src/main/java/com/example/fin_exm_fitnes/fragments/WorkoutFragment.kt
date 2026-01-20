
package com.example.fin_exm_fitnes.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fin_exm_fitnes.R
import com.example.fin_exm_fitnes.adapter.WorkoutAdapter
import com.example.fin_exm_fitnes.databinding.FragmentWorkoutBinding
import com.example.fin_exm_fitnes.model.Workout

class WorkoutFragment : Fragment() {

    private var _binding: FragmentWorkoutBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWorkoutBinding.inflate(inflater, container, false)

        // 🔹 Back button setup
        val tvBack = binding.root.findViewById<TextView>(R.id.tvBack)
        tvBack.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DashboardFragment())
                .commit()
        }

        // 🔹 Workout list
        val workoutList = listOf(
            Workout(
                "Running",
                30,
                "https://images.unsplash.com/photo-1549576490-b0b4831ef60a"
            ),
            Workout(
                "Cycling",
                45,
                "https://images.unsplash.com/photo-1502904550040-7534597429ae"
            ),
            Workout(
                "Yoga",
                25,
                "https://images.unsplash.com/photo-1554344058-2d1d5a1d76d9"
            )
        )

        binding.workoutRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.workoutRecyclerView.adapter = WorkoutAdapter(workoutList)

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
