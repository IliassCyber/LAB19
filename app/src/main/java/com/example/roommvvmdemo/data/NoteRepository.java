package com.example.roommvvmdemo.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.roommvvmdemo.data.local.AppDatabase;
import com.example.roommvvmdemo.data.local.NoteDao;
import com.example.roommvvmdemo.data.local.NoteEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NoteRepository {
    private final NoteDao noteDao;
    private final LiveData<List<NoteEntity>> allNotes;
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    public NoteRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        noteDao = db.noteDao();
        allNotes = noteDao.fetchNotes();
    }

    public void insert(NoteEntity note) {
        executor.execute(() -> noteDao.addNote(note));
    }

    public void delete(NoteEntity note) {
        executor.execute(() -> noteDao.removeNote(note));
    }

    public void clearAll() {
        executor.execute(noteDao::clearAll);
    }

    public LiveData<List<NoteEntity>> getAllNotes() {
        return allNotes;
    }
}
