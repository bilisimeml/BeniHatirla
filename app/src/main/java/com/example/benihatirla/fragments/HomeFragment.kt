package com.example.benihatirla.fragments

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.benihatirla.R
import com.example.benihatirla.databinding.FragmentHomeBinding
import androidx.core.content.edit


class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private var rememberState: Boolean = false

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedPreferences = requireContext().getSharedPreferences("com.example.benihatirla.fragments",
            Context.MODE_PRIVATE)

        rememberState = sharedPreferences.getBoolean("remember", false)

        if (rememberState) {
            loggedIn()
            return
        }

        binding.btnLogin.setOnClickListener {
            login(it)
        }
    }

    private fun loggedIn() {
        val userName = sharedPreferences.getString("username", "")
        val action = HomeFragmentDirections.actionHomeFragmentToUserFragment(userName.toString())
        findNavController().navigate(action)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun login(view: View){
        val userName = binding.etUserName.text.toString()
        val passWord = binding.etPassword.text.toString()

        if (userName.isEmpty() || passWord.isEmpty()){
            binding.etUserName.error = "Lütfen kullanıcı adını giriniz"
            binding.etPassword.error = "Lütfen şifrenizi giriniz"
            Toast.makeText(requireContext(), "Lütfen boş alanları doldurunuz", Toast.LENGTH_LONG).show()
            return
        }else {
            if (binding.cbRemember.isChecked) {
                sharedPreferences.edit { putBoolean("remember", true) }
            }
            sharedPreferences.edit { putString("username", userName) }

            val action = HomeFragmentDirections.actionHomeFragmentToUserFragment(userName)
            findNavController().navigate(action)
        }
    }

}