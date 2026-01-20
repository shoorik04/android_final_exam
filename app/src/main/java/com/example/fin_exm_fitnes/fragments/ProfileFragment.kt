package com.example.fin_exm_fitnes.fragments

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.fin_exm_fitnes.R
import com.example.fin_exm_fitnes.data.AppDatabase
import com.example.fin_exm_fitnes.data.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: AppDatabase
    private var selectedPhotoUri: Uri? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        auth = FirebaseAuth.getInstance()
        db = AppDatabase.getDatabase(requireContext())

        val tvBack = view.findViewById<TextView>(R.id.tvBack)
        val ivProfile = view.findViewById<ImageView>(R.id.ivProfile)
        val tvEditPhoto = view.findViewById<TextView>(R.id.tvEditPhoto)
        val etName = view.findViewById<EditText>(R.id.etName)
        val etAge = view.findViewById<EditText>(R.id.etAge)
        val etHeight = view.findViewById<EditText>(R.id.etHeight)
        val etWeight = view.findViewById<EditText>(R.id.etWeight)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        // Load user data
        lifecycleScope.launch {
            val uid = auth.currentUser?.uid ?: return@launch
            val user = db.userDao().getUser(uid)
            user?.let {
                etName.setText(it.name ?: "")
                etAge.setText(it.age ?: "")
                etHeight.setText(it.height ?: "")
                etWeight.setText(it.weight ?: "")
                if (!it.photoUri.isNullOrEmpty()) {
                    selectedPhotoUri = Uri.parse(it.photoUri)
                    ivProfile.setImageURI(selectedPhotoUri)
                }
            }
        }

        // Back
        tvBack.setOnClickListener { parentFragmentManager.popBackStack() }

        // Edit photo
        tvEditPhoto.setOnClickListener { selectPhoto() }

        // Save
        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val age = etAge.text.toString().trim()
            val height = etHeight.text.toString().trim()
            val weight = etWeight.text.toString().trim()

            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Name cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val uid = auth.currentUser?.uid ?: return@setOnClickListener
            val email = auth.currentUser?.email ?: ""

            val user = User(
                uid = uid,
                name = name,
                email = email,
                age = age,
                height = height,
                weight = weight,
                photoUri = selectedPhotoUri?.toString()
            )

            lifecycleScope.launch {
                db.userDao().insert(user)
                val profileUpdates = UserProfileChangeRequest.Builder()
                    .setDisplayName(name)
                    .build()
                auth.currentUser?.updateProfile(profileUpdates)
                Toast.makeText(requireContext(), "Profile updated!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    private fun selectPhoto() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, 1001)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == Activity.RESULT_OK && data != null) {
            selectedPhotoUri = data.data
            view?.findViewById<ImageView>(R.id.ivProfile)?.setImageURI(selectedPhotoUri)
        }
    }
}
