package com.example.roommvvmdemo.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.roommvvmdemo.data.NoteRepository;
import com.example.roommvvmdemo.data.local.NoteEntity;
import java.util.List;

public class NoteViewModel extends AndroidViewModel {

    private final NoteRepository repository;
    private final LiveData<List<NoteEntity>> notes;

    public NoteViewModel(@NonNull Application application) {
        super(application);
        repository = new NoteRepository(application);
        notes = repository.getAllNotes();
    }

    public void addNote(NoteEntity note) {
        repository.insert(note);
    }

    public void deleteNote(NoteEntity note) {
        repository.delete(note);
    }

    public void deleteAll() {
        repository.clearAll();
    }

    public LiveData<List<NoteEntity>> getNotes() {
        return notes;
    }
}
