package com.example.learnenglishapp;

import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.learnenglishapp.databinding.MateriItemBinding;

import java.util.List;

public class MateriAdapter extends RecyclerView.Adapter<MateriAdapter.ViewHolder> {

    private List<MateriModel> materiList;

    public MateriAdapter(List<MateriModel> materiList) {
        this.materiList = materiList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MateriItemBinding binding;
        MediaPlayer mediaPlayer = null;

        public ViewHolder(MateriItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void releasePlayer() {
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
                mediaPlayer = null;
            }
        }
    }

    @NonNull
    @Override
    public MateriAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        MateriItemBinding binding = MateriItemBinding.inflate(inflater, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MateriAdapter.ViewHolder holder, int position) {
        MateriModel materi = materiList.get(position);
        holder.binding.txtJudul.setText(materi.judul);
        holder.binding.txtIsi.setText(materi.isi);
        holder.binding.imgMateri.setImageResource(materi.gambar);

        holder.binding.btnPlaySuara.setOnClickListener(v -> {
            if (holder.mediaPlayer == null) {
                holder.mediaPlayer = MediaPlayer.create(v.getContext(), materi.audioResId);
            }
            if (!holder.mediaPlayer.isPlaying()) {
                holder.mediaPlayer.start(); // Lanjutkan dari pause jika belum selesai
            }
        });

        holder.binding.btnPauseSuara.setOnClickListener(v -> {
            if (holder.mediaPlayer != null && holder.mediaPlayer.isPlaying()) {
                holder.mediaPlayer.pause(); // Tidak di-release, supaya bisa lanjut
            }
        });

        holder.binding.btnStopSuara.setOnClickListener(v -> {
            if (holder.mediaPlayer != null) {
                holder.mediaPlayer.stop();
                holder.mediaPlayer.release();
                holder.mediaPlayer = null;
            }
        });
    }

    @Override
    public int getItemCount() {
        return materiList.size();
    }
}