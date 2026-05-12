package com.example.roommvvmdemo.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void addNote(NoteEntity note);

    @Delete
    void removeNote(NoteEntity note);

    @Query("DELETE FROM notes_table")
    void clearAll();

    @Query("SELECT * FROM notes_table ORDER BY noteId DESC")
    LiveData<List<NoteEntity>> fetchNotes();
}
