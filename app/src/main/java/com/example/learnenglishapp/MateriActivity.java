package com.example.learnenglishapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.learnenglishapp.databinding.ActivityMateriBinding;

import java.util.ArrayList;
import java.util.List;

public class MateriActivity extends AppCompatActivity {
    private ActivityMateriBinding binding;
    private List<MateriModel> daftarMateri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMateriBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Data materi
        List<MateriModel> daftarMateri = getDaftarMateri();

        // Atur adapter ke ViewPager
        MateriAdapter adapter = new MateriAdapter(daftarMateri);
        binding.viewPagerMateri.setAdapter(adapter);
    }

    private List<MateriModel> getDaftarMateri() {
        List<MateriModel> daftarMateri = new ArrayList<>();

        daftarMateri.add(new MateriModel(
                "Greetings",
                "• Hello! – Halo!\n• Good morning – Selamat pagi\n• Good afternoon – Selamat siang\n• Good evening – Selamat sore/malam\n• How are you? – Apa kabar?\n• I’m fine, thank you – Saya baik, terima kasih.",
                R.drawable.ic_greetings,
                R.raw.greetings
        ));

        daftarMateri.add(new MateriModel(
                "Numbers",
                "• One (1)\n• Two (2)\n• Three (3)\n• Four (4)\n• Five (5)\n• Six (6)\n• Seven (7)\n• Eight (8)\n• Nine (9)\n• Ten (10)",
                R.drawable.ic_numbers,
                R.raw.numbers
        ));

        daftarMateri.add(new MateriModel(
                "Colors",
                "• Red – Merah\n• Blue – Biru\n• Green – Hijau\n• Yellow – Kuning\n• Black – Hitam\n• White – Putih\n• Orange – Jingga\n• Purple – Ungu\n• Brown – Cokelat\n• Pink – Merah muda",
                R.drawable.ic_colors,
                R.raw.colors
        ));

        daftarMateri.add(new MateriModel(
                "Days of the Week",
                "• Monday – Senin\n• Tuesday – Selasa\n• Wednesday – Rabu\n• Thursday – Kamis\n• Friday – Jumat\n• Saturday – Sabtu\n• Sunday – Minggu",
                R.drawable.ic_calendar,
                R.raw.days
        ));

        daftarMateri.add(new MateriModel(
                "Family Members",
                "• Father – Ayah\n• Mother – Ibu\n• Brother – Saudara laki-laki\n• Sister – Saudara perempuan\n• Grandfather – Kakek\n• Grandmother – Nenek\n• Uncle – Paman\n• Aunt – Bibi\n• Cousin – Sepupu",
                R.drawable.ic_family,
                R.raw.family
        ));

        return daftarMateri;
    }
}