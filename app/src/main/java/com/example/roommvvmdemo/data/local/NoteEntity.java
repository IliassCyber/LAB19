package com.example.roommvvmdemo.data.local;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes_table")
public class NoteEntity {

    @PrimaryKey(autoGenerate = true)
    private int noteId;

    @ColumnInfo(name = "note_title")
    private String title;

    @ColumnInfo(name = "note_desc")
    private String content;

    public NoteEntity(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public int getNoteId() {
        return noteId;
    }

    public void setNoteId(int noteId) {
        this.noteId = noteId;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
