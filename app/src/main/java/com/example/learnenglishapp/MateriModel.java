package com.example.learnenglishapp;

public class MateriModel {
    public String judul;
    public String isi;
    public int gambar;
    public int audioResId;

    public MateriModel(String judul, String isi, int gambar, int audioResId) {
        this.judul = judul;
        this.isi = isi;
        this.gambar = gambar;
        this.audioResId = audioResId;
    }
}
