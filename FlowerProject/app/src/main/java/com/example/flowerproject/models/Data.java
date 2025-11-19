package com.example.flowerproject.models;

import com.example.flowerproject.R;
import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.java.GenerativeModelFutures;
import com.google.firebase.ai.type.GenerativeBackend;


import java.util.ArrayList;

public class Data {

    GenerativeModel firebaseAI = FirebaseAI.getInstance(GenerativeBackend.googleAI())
            .generativeModel("gemini-2.5-flash");

    GenerativeModelFutures model = GenerativeModelFutures.from(firebaseAI);



    private static ArrayList<Flower> flowerList = new ArrayList<>();

    public static ArrayList getFlowers() {
        return flowerList;
    }

    public static void setupFlowerList(ArrayList list) {
        list.add(new Flower("Pink primrose", R.drawable.f000_pink_primrose, ""));
        list.add(new Flower("Hard leaved pocket orchid", R.drawable.f001_hard_leaved_pocket_orchid, ""));
        list.add(new Flower("Canterbury bells", R.drawable.f002_canterbury_bells, ""));
        list.add(new Flower("Sweet pea", R.drawable.f003_sweet_pea, ""));
        list.add(new Flower("English marigold", R.drawable.f004_english_marigold, ""));
        list.add(new Flower("Tiger lily", R.drawable.f005_tiger_lily, ""));
        list.add(new Flower("Moon orchid", R.drawable.f006_moon_orchid, ""));
        list.add(new Flower("Bird of paradise", R.drawable.f007_bird_of_paradise, ""));
        list.add(new Flower("Monkshood", R.drawable.f008_monkshood, ""));
        list.add(new Flower("Globe thistle", R.drawable.f009_globe_thistle, ""));
        list.add(new Flower("Snapdragon", R.drawable.f010_snapdragon, ""));
        list.add(new Flower("Coltsfoot", R.drawable.f011_colt_s_foot, ""));
        list.add(new Flower("King protea", R.drawable.f012_king_protea, ""));
        list.add(new Flower("Spear thistle", R.drawable.f013_spear_thistle, ""));
        list.add(new Flower("Yellow iris", R.drawable.f014_yellow_iris, ""));
        list.add(new Flower("Globe flower", R.drawable.f015_globe_flower, ""));
        list.add(new Flower("Purple coneflower", R.drawable.f016_purple_coneflower, ""));
        list.add(new Flower("Peruvian lily", R.drawable.f017_peruvian_lily, ""));
        list.add(new Flower("Balloon flower", R.drawable.f018_balloon_flower, ""));
        list.add(new Flower("Giant white arum lily", R.drawable.f019_giant_white_arum_lily, ""));
        list.add(new Flower("Fire lily", R.drawable.f020_fire_lily, ""));


    }
}
