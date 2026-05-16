package com.yatrimitra.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.yatrimitra.databinding.FragmentProfileBinding
import com.yatrimitra.firebase.FirebaseManager
import com.yatrimitra.ui.LoginActivity

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentProfileBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        val user = FirebaseManager.auth.currentUser

        binding.tvUserName.text =
            user?.displayName ?: "YatriMitra User"

        binding.tvUserEmail.text =
            user?.email ?: "No Email"

        binding.btnLogout.setOnClickListener {

            FirebaseManager.auth.signOut()

            Toast.makeText(
                requireContext(),
                "Logged out",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(
                    requireContext(),
                    LoginActivity::class.java
                )
            )

            requireActivity().finish()
        }
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}