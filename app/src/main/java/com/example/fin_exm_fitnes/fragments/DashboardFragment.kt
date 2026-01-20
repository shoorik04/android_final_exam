package com.example.fin_exm_fitnes.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.fin_exm_fitnes.R
import com.example.fin_exm_fitnes.data.AppDatabase
import com.example.fin_exm_fitnes.data.User
import com.example.fin_exm_fitnes.databinding.FragmentDashboardBinding
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth
    private lateinit var db: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        auth = FirebaseAuth.getInstance()
        db = AppDatabase.getDatabase(requireContext())

        setupClickListeners()
        loadUserInfo()

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        loadUserInfo()
    }

    private fun setupClickListeners() {
        binding.ivProfile.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProfileFragment())
                .addToBackStack(null)
                .commit()
        }

        binding.btnGoToWorkout.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, WorkoutFragment())
                .addToBackStack(null)
                .commit()
        }

        binding.btnSignOut.setOnClickListener {
            auth.signOut()
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AuthFragment())
                .commit()
        }
    }

    private fun loadUserInfo() {
        lifecycleScope.launch {
            val uid = auth.currentUser?.uid ?: return@launch
            val email = auth.currentUser?.email ?: "User"
            val user: User? = db.userDao().getUser(uid)

            val name = user?.name ?: email.substringBefore("@").replaceFirstChar { it.uppercase() }
            binding.tvGreeting.text = "Hello, $name!"

            val photoUri = user?.photoUri
            if (!photoUri.isNullOrEmpty()) {
                Glide.with(binding.ivProfile.context)
                    .load(photoUri) // შეიძლება იყოს Firebase URL ან ადგილობრივი URI
                    .placeholder(R.drawable.ic_profile_placeholder) // დროებითი სურათი
                    .error(R.drawable.ic_profile_placeholder)       // შეცდომის შემთხვევაში
                    .circleCrop() // სურათი ოვალური
                    .into(binding.ivProfile)
            } else {
                binding.ivProfile.setImageResource(R.drawable.ic_profile_placeholder)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}




//package com.example.fin_exm_fitnes.fragments
//
//import android.net.Uri
//import android.os.Bundle
//import android.view.*
//import android.widget.*
//import androidx.fragment.app.Fragment
//import androidx.lifecycle.lifecycleScope
//import com.example.fin_exm_fitnes.R
//import com.example.fin_exm_fitnes.data.AppDatabase
//import com.example.fin_exm_fitnes.data.User
//import com.google.firebase.auth.FirebaseAuth
//import kotlinx.coroutines.launch
//
//class DashboardFragment : Fragment() {
//
//    private lateinit var auth: FirebaseAuth
//    private lateinit var db: AppDatabase
//
//    override fun onCreateView(
//        inflater: LayoutInflater,
//        container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View {
//        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)
//        auth = FirebaseAuth.getInstance()
//        db = AppDatabase.getDatabase(requireContext())
//
//        val ivProfile = view.findViewById<ImageView>(R.id.ivProfile)
//        val tvGreeting = view.findViewById<TextView>(R.id.tvGreeting)
//        val btnGoToWorkout = view.findViewById<Button>(R.id.btnGoToWorkout)
//        val btnSignOut = view.findViewById<Button>(R.id.btnSignOut)
//
//        ivProfile.setOnClickListener {
//            parentFragmentManager.beginTransaction()
//                .replace(R.id.fragment_container, ProfileFragment())
//                .addToBackStack(null)
//                .commit()
//        }
//
//        btnGoToWorkout.setOnClickListener {
//            parentFragmentManager.beginTransaction()
//                .replace(R.id.fragment_container, WorkoutFragment())
//                .addToBackStack(null)
//                .commit()
//        }
//
//        btnSignOut.setOnClickListener {
//            auth.signOut()
//            parentFragmentManager.beginTransaction()
//                .replace(R.id.fragment_container, AuthFragment())
//                .commit()
//        }
//
//        // Load user info
//        loadUserInfo(tvGreeting, ivProfile)
//
//        return view
//    }
//
//    override fun onResume() {
//        super.onResume()
//        view?.let {
//            val ivProfile = it.findViewById<ImageView>(R.id.ivProfile)
//            val tvGreeting = it.findViewById<TextView>(R.id.tvGreeting)
//            loadUserInfo(tvGreeting, ivProfile)
//        }
//    }
//
//    private fun loadUserInfo(tvGreeting: TextView, ivProfile: ImageView) {
//        lifecycleScope.launch {
//            val uid = auth.currentUser?.uid ?: return@launch
//            val email = auth.currentUser?.email ?: "User"
//            val user: User? = db.userDao().getUser(uid)
//
//            val name = user?.name ?: email.substringBefore("@").replaceFirstChar { it.uppercase() }
//            tvGreeting.text = "Hello, $name!"
//
//            val photoUri = user?.photoUri
//            if (!photoUri.isNullOrEmpty()) {
//                ivProfile.setImageURI(Uri.parse(photoUri))
//            } else {
//                ivProfile.setImageResource(R.drawable.ic_profile_placeholder)
//            }
//        }
//    }
//}
