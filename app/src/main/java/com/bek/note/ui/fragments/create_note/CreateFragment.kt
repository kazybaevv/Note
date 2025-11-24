package com.bek.note.ui.fragments.create_note

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.bek.note.R
import com.bek.note.databinding.FragmentCreateBinding
import com.bek.note.ui.App
import com.bek.note.ui.models.NotesModel


class CreateFragment : Fragment() {
   private lateinit var binding: FragmentCreateBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentCreateBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val desc = binding.etDesc.text.toString()

            App.db.dao().addNote(NotesModel(title = title, desc = desc))
            findNavController().navigateUp()
        }
    }
}