package com.example.roommvvmdemo.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roommvvmdemo.R;
import com.example.roommvvmdemo.data.local.NoteEntity;

import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    private List<NoteEntity> noteList = new ArrayList<>();
    private OnNoteListener noteListener;

    public interface OnNoteListener {
        void onNoteClick(NoteEntity note);
        void onNoteLongClick(NoteEntity note);
    }

    public void updateNotes(List<NoteEntity> newNotes) {
        this.noteList = newNotes;
        notifyDataSetChanged();
    }

    public void setOnNoteListener(OnNoteListener listener) {
        this.noteListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NoteEntity current = noteList.get(position);
        holder.titleTv.setText(current.getTitle());
        holder.descTv.setText(current.getContent());
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleTv;
        private final TextView descTv;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTv = itemView.findViewById(R.id.text_view_title);
            descTv = itemView.findViewById(R.id.text_view_description);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (noteListener != null && pos != RecyclerView.NO_POSITION) {
                    noteListener.onNoteClick(noteList.get(pos));
                }
            });

            itemView.setOnLongClickListener(v -> {
                int pos = getAdapterPosition();
                if (noteListener != null && pos != RecyclerView.NO_POSITION) {
                    noteListener.onNoteLongClick(noteList.get(pos));
                    return true;
                }
                return false;
            });
        }
    }
}
