
package com.example.fin_exm_fitnes.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fin_exm_fitnes.databinding.ItemWorkoutBinding
import com.example.fin_exm_fitnes.model.Workout

class WorkoutAdapter(
    private val workouts: List<Workout>
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>() {

    inner class WorkoutViewHolder(
        val binding: ItemWorkoutBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WorkoutViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        val workout = workouts[position]

        holder.binding.tvWorkoutName.text = workout.name
        holder.binding.tvWorkoutDuration.text = "${workout.duration} min"

        Glide.with(holder.itemView.context)
            .load(workout.imageUrl)
            .into(holder.binding.imgWorkout)
    }

    override fun getItemCount(): Int = workouts.size
}
