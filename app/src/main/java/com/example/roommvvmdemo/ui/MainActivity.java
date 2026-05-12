package com.example.roommvvmdemo.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roommvvmdemo.R;
import com.example.roommvvmdemo.data.local.NoteEntity;
import com.example.roommvvmdemo.viewmodel.NoteViewModel;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private NoteViewModel viewModel;
    private TextInputEditText titleInput;
    private TextInputEditText descInput;
    private Button saveBtn;
    private Button clearBtn;
    private NoteAdapter noteAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupViewModel();
        setupListeners();
    }

    private void initViews() {
        titleInput = findViewById(R.id.edit_text_title);
        descInput = findViewById(R.id.edit_text_description);
        saveBtn = findViewById(R.id.button_save);
        clearBtn = findViewById(R.id.button_clear);
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recycler_view_notes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        noteAdapter = new NoteAdapter();
        recyclerView.setAdapter(noteAdapter);
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        viewModel.getNotes().observe(this, notes -> {
            noteAdapter.updateNotes(notes);
        });
    }

    private void setupListeners() {
        saveBtn.setOnClickListener(v -> performSave());

        clearBtn.setOnClickListener(v -> {
            viewModel.deleteAll();
            Toast.makeText(this, "Base de données vidée", Toast.LENGTH_SHORT).show();
        });

        noteAdapter.setOnNoteListener(new NoteAdapter.OnNoteListener() {
            @Override
            public void onNoteClick(NoteEntity note) {
                Toast.makeText(MainActivity.this, "Note: " + note.getTitle(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNoteLongClick(NoteEntity note) {
                viewModel.deleteNote(note);
                Toast.makeText(MainActivity.this, "Note supprimée", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void performSave() {
        String title = titleInput.getText() != null ? titleInput.getText().toString().trim() : "";
        String content = descInput.getText() != null ? descInput.getText().toString().trim() : "";

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        NoteEntity newNote = new NoteEntity(title, content);
        viewModel.addNote(newNote);

        titleInput.setText("");
        descInput.setText("");
        titleInput.clearFocus();
        descInput.clearFocus();

        Toast.makeText(this, "Note enregistrée avec succès", Toast.LENGTH_SHORT).show();
    }
}
