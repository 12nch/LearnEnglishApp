package com.example.learnenglishapp;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.learnenglishapp.databinding.ActivityQuizBinding;

public class QuizActivity extends AppCompatActivity {
    private ActivityQuizBinding binding;
    private int currentIndex = 0;
    private int score = 0;

    private final String[][] quizData = {
            {"What is the meaning of 'Apple'?", "Fruit", "Animal", "Car", "Tool", "A"},
            {"What is the meaning of 'Dog'?", "Cat", "Fruit", "Animal", "Book", "C"},
            {"What is the meaning of 'Book'?", "Table", "Reading material", "Phone", "Bag", "B"},
            {"What is the meaning of 'Water'?", "Fire", "Drink", "Food", "Toy", "B"},
            {"What is the meaning of 'Car'?", "Airplane", "Bike", "Vehicle", "Road", "C"},
            {"What is the meaning of 'Teacher'?", "Cook", "Driver", "Doctor", "Educator", "D"},
            {"What is the meaning of 'Sun'?", "Light", "Cold", "Moon", "Wind", "A"},
            {"What is the meaning of 'Chair'?", "Furniture", "Animal", "Food", "Car", "A"},
            {"What is the meaning of 'Phone'?", "Television", "Device", "Book", "Clock", "B"},
            {"What is the meaning of 'Cat'?", "Bird", "Fish", "Animal", "Insect", "C"},
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityQuizBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        tampilkanSoal();

        // Jawaban listener
        binding.btnJawaban1.setOnClickListener(v -> periksaJawaban("A"));
        binding.btnJawaban2.setOnClickListener(v -> periksaJawaban("B"));
        binding.btnJawaban3.setOnClickListener(v -> periksaJawaban("C"));
        binding.btnJawaban4.setOnClickListener(v -> periksaJawaban("D"));

        // Tombol Next
        binding.btnNext.setOnClickListener(v -> {
            currentIndex++;
            if (currentIndex < quizData.length) {
                tampilkanSoal();
            } else {
                tampilkanSkor();
            }
        });
    }

    private void tampilkanSoal() {
        String[] soal = quizData[currentIndex];
        binding.tvSoal.setText(soal[0]);
        binding.btnJawaban1.setText("A. " + soal[1]);
        binding.btnJawaban2.setText("B. " + soal[2]);
        binding.btnJawaban3.setText("C. " + soal[3]);
        binding.btnJawaban4.setText("D. " + soal[4]);
        binding.tvSkor.setText("Score: " + score);
        binding.btnNext.setEnabled(false);

        // Enable kembali semua tombol
        enableJawaban(true);
    }

    private void periksaJawaban(String pilihan) {
        String jawabanBenar = quizData[currentIndex][5];
        if (pilihan.equals(jawabanBenar)) {
            score++;
        }

        // Disable tombol jawaban
        enableJawaban(false);

        // Aktifkan tombol Next
        binding.btnNext.setEnabled(true);
    }

    private void enableJawaban(boolean aktif) {
        binding.btnJawaban1.setEnabled(aktif);
        binding.btnJawaban2.setEnabled(aktif);
        binding.btnJawaban3.setEnabled(aktif);
        binding.btnJawaban4.setEnabled(aktif);
    }

    private void tampilkanSkor() {
        new AlertDialog.Builder(this)
                .setTitle("Kuis Selesai")
                .setMessage("Skor akhir Anda: " + score + " dari " + quizData.length)
                .setCancelable(false)
                .setPositiveButton("Ulangi", (dialog, which) -> {
                    currentIndex = 0;
                    score = 0;
                    tampilkanSoal();
                })
                .setNegativeButton("Keluar", (dialog, which) -> finish())
                .show();
    }
}