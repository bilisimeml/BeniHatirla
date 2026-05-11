package com.example.benihatirla.fragments

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.benihatirla.R
import com.example.benihatirla.databinding.FragmentUserBinding

class UserFragment : Fragment() {

    private var _binding: FragmentUserBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedPreferences = requireContext().getSharedPreferences("com.example.benihatirla.fragments",
            Context.MODE_PRIVATE)

        // sharedPreference ile kullanıcı adı alma
        val sharedUserName = sharedPreferences.getString("username", "")

        // safeargs ile kullanıcı adı alma
        val userName = UserFragmentArgs.fromBundle(requireArguments()).userName

        binding.txtUserName.text = "Hoş geldin ${userName}"

        binding.floatingActionButton.setOnClickListener {
            logout(it)
        }
    }

    private fun logout(view: View) {
        sharedPreferences.edit().putBoolean("remember", false).apply()
        sharedPreferences.edit().putString("username", "").apply()

        val action = UserFragmentDirections.actionUserFragmentToHomeFragment()
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}