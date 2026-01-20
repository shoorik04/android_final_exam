package com.example.fin_exm_fitnes.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.fin_exm_fitnes.R
import com.example.fin_exm_fitnes.databinding.FragmentAuthBinding
import com.google.firebase.auth.FirebaseAuth

class AuthFragment : Fragment() {

    private var _binding: FragmentAuthBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentAuthBinding.inflate(inflater, container, false)
        auth = FirebaseAuth.getInstance()

        // 🔹 Auto login (თუ უკვე შესულია)
        if (auth.currentUser != null) {
            goToDashboard()
        }

        // 🔹 Keyboard focus
        binding.etEmail.post {
            binding.etEmail.requestFocus()
        }

        // 🔹 SIGN UP
        binding.btnSignUp.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                showToast("Fill all fields")
                return@setOnClickListener
            }

            if (password.length < 6) {
                showToast("Password must be at least 6 characters")
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    showToast("Registration successful")
                    goToDashboard() // ავტომატურად logged in
                }
                .addOnFailureListener {
                    showToast(it.localizedMessage ?: "Registration failed")
                }
        }

        // 🔹 SIGN IN
        binding.btnSignIn.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                showToast("Fill all fields")
                return@setOnClickListener
            }

            if (password.length < 6) {
                showToast("Password must be at least 6 characters")
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener {
                    showToast("Login successful")
                    goToDashboard()
                }
                .addOnFailureListener {
                    showToast("User does not exist or password is incorrect")
                }
        }

        return binding.root
    }

    private fun goToDashboard() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DashboardFragment())
            .commit()
    }

    private fun showToast(msg: String) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
