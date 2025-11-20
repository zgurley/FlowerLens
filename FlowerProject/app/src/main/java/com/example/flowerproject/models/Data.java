package com.example.flowerproject.models;

import android.util.Log;

import com.example.flowerproject.R;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.java.GenerativeModelFutures;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerativeBackend;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class Data {

    static GenerativeModel firebaseAI = FirebaseAI.getInstance(GenerativeBackend.googleAI())
            .generativeModel("gemini-2.5-flash");

    static GenerativeModelFutures model = GenerativeModelFutures.from(firebaseAI);

    private static final Executor executor = Executors.newSingleThreadExecutor();


    private static ArrayList<Flower> flowerList = new ArrayList<>();

    public static ArrayList getFlowers() {
        return flowerList;
    }

    public static Flower getFlowerByName(String name, ArrayList<Flower> searchList) {
        for (Flower f : searchList) {

            if (f.name.toLowerCase().equals(name)) {
                return f;
            }
        }
        return null;
    }

    public static void setupFlowerList(ArrayList<Flower> list) {
        list.add(new Flower("Pink primrose", R.drawable.f000_pink_primrose, "Generating description ... Please wait"));
        list.add(new Flower("Hard-leaved pocket orchid", R.drawable.f001_hard_leaved_pocket_orchid, "Generating description ... Please wait"));
        list.add(new Flower("Canterbury bells", R.drawable.f002_canterbury_bells, "Generating description ... Please wait"));
        list.add(new Flower("Sweet pea", R.drawable.f003_sweet_pea, "Generating description ... Please wait"));
        list.add(new Flower("English marigold", R.drawable.f004_english_marigold, "Generating description ... Please wait"));
        list.add(new Flower("Tiger lily", R.drawable.f005_tiger_lily, "Generating description ... Please wait"));
        list.add(new Flower("Moon orchid", R.drawable.f006_moon_orchid, "Generating description ... Please wait"));
        list.add(new Flower("Bird of paradise", R.drawable.f007_bird_of_paradise, "Generating description ... Please wait"));
        list.add(new Flower("Monkshood", R.drawable.f008_monkshood, "Generating description ... Please wait"));
        list.add(new Flower("Globe thistle", R.drawable.f009_globe_thistle, "Generating description ... Please wait"));
        list.add(new Flower("Snapdragon", R.drawable.f010_snapdragon, "Generating description ... Please wait"));
        list.add(new Flower("Coltsfoot", R.drawable.f011_colt_s_foot, "Generating description ... Please wait"));
        list.add(new Flower("King protea", R.drawable.f012_king_protea, "Generating description ... Please wait"));
        list.add(new Flower("Spear thistle", R.drawable.f013_spear_thistle, "Generating description ... Please wait"));
        list.add(new Flower("Yellow iris", R.drawable.f014_yellow_iris, "Generating description ... Please wait"));
        list.add(new Flower("Globe flower", R.drawable.f015_globe_flower, "Generating description ... Please wait"));
        list.add(new Flower("Purple coneflower", R.drawable.f016_purple_coneflower, "Generating description ... Please wait"));
        list.add(new Flower("Peruvian lily", R.drawable.f017_peruvian_lily, "Generating description ... Please wait"));
        list.add(new Flower("Balloon flower", R.drawable.f018_balloon_flower, "Generating description ... Please wait"));
        list.add(new Flower("Giant white arum lily", R.drawable.f019_giant_white_arum_lily, "Generating description ... Please wait"));
        list.add(new Flower("Fire lily", R.drawable.f020_fire_lily, "Generating description ... Please wait"));
        list.add(new Flower("Pincushion flower", R.drawable.f021_pincushion_flower, "Generating description ... Please wait"));
        list.add(new Flower("Fritillary", R.drawable.f022_fritillary, "Generating description ... Please wait"));
        list.add(new Flower("Red ginger", R.drawable.f023_red_ginger, "Generating description ... Please wait"));
        list.add(new Flower("Grape hyacinth", R.drawable.f024_grape_hyacinth, "Generating description ... Please wait"));
        list.add(new Flower("Corn poppy", R.drawable.f025_corn_poppy, "Generating description ... Please wait"));
        list.add(new Flower("Prince of wales feathers", R.drawable.f026_prince_of_wales_feathers, "Generating description ... Please wait"));
        list.add(new Flower("Stemless gentian", R.drawable.f027_stemless_gentian, "Generating description ... Please wait"));
        list.add(new Flower("Artichoke", R.drawable.f028_artichoke, "Generating description ... Please wait"));
        list.add(new Flower("Sweet william", R.drawable.f029_sweet_william, "Generating description ... Please wait"));
        list.add(new Flower("Carnation", R.drawable.f030_carnation, "Generating description ... Please wait"));
        list.add(new Flower("Garden phlox", R.drawable.f031_garden_phlox, "Generating description ... Please wait"));
        list.add(new Flower("Love in the mist", R.drawable.f032_love_in_the_mist, "Generating description ... Please wait"));
        list.add(new Flower("Mexican aster", R.drawable.f033_mexican_aster, "Generating description ... Please wait"));
        list.add(new Flower("Alpine sea holly", R.drawable.f034_alpine_sea_holly, "Generating description ... Please wait"));
        list.add(new Flower("Ruby-lipped cattleya", R.drawable.f035_ruby_lipped_cattleya, "Generating description ... Please wait"));
        list.add(new Flower("Cape flower", R.drawable.f036_cape_flower, "Generating description ... Please wait"));
        list.add(new Flower("Great masterwort", R.drawable.f037_great_masterwort, "Generating description ... Please wait"));
        list.add(new Flower("Siam tulip", R.drawable.f038_siam_tulip, "Generating description ... Please wait"));
        list.add(new Flower("Lenten rose", R.drawable.f039_lenten_rose, "Generating description ... Please wait"));
        list.add(new Flower("Barbeton daisy", R.drawable.f040_barbeton_daisy, "Generating description ... Please wait"));
        list.add(new Flower("Daffodil", R.drawable.f041_daffodil, "Generating description ... Please wait"));
        list.add(new Flower("Sword lily", R.drawable.f042_sword_lily, "Generating description ... Please wait"));
        list.add(new Flower("Poinsettia", R.drawable.f043_poinsettia, "Generating description ... Please wait"));
        list.add(new Flower("Bolero deep blue", R.drawable.f044_bolero_deep_blue, "Generating description ... Please wait"));
        list.add(new Flower("Wallflower", R.drawable.f045_wallflower, "Generating description ... Please wait"));
        list.add(new Flower("Marigold", R.drawable.f046_marigold, "Generating description ... Please wait"));
        list.add(new Flower("Buttercup", R.drawable.f047_buttercup, "Generating description ... Please wait"));
        list.add(new Flower("Oxeye daisy", R.drawable.f048_oxeye_daisy, "Generating description ... Please wait"));
        list.add(new Flower("Common dandelion", R.drawable.f049_common_dandelion, "Generating description ... Please wait"));
        list.add(new Flower("Petunia", R.drawable.f050_petunia, "Generating description ... Please wait"));
        list.add(new Flower("Wild pansy", R.drawable.f051_wild_pansy, "Generating description ... Please wait"));
        list.add(new Flower("Primula", R.drawable.f052_primula, "Generating description ... Please wait"));
        list.add(new Flower("Sunflower", R.drawable.f053_sunflower, "Generating description ... Please wait"));
        list.add(new Flower("Pelargonium", R.drawable.f054_pelargonium, "Generating description ... Please wait"));
        list.add(new Flower("Bishop of llandaff", R.drawable.f055_bishop_of_llandaff, "Generating description ... Please wait"));
        list.add(new Flower("Gaura", R.drawable.f056_gaura, "Generating description ... Please wait"));
        list.add(new Flower("Geranium", R.drawable.f057_geranium, "Generating description ... Please wait"));
        list.add(new Flower("Orange dahlia", R.drawable.f058_orange_dahlia, "Generating description ... Please wait"));
        list.add(new Flower("Pink-yellow dahlia", R.drawable.f059_pink_yellow_dahlia_, "Generating description ... Please wait"));
        list.add(new Flower("Cautleya spicata", R.drawable.f060_cautleya_spicata, "Generating description ... Please wait"));
        list.add(new Flower("Japanese anemone", R.drawable.f061_japanese_anemone, "Generating description ... Please wait"));
        list.add(new Flower("Black eyed susan", R.drawable.f062_black_eyed_susan, "Generating description ... Please wait"));
        list.add(new Flower("Silverbush", R.drawable.f063_silverbush, "Generating description ... Please wait"));
        list.add(new Flower("Californian poppy", R.drawable.f064_californian_poppy, "Generating description ... Please wait"));
        list.add(new Flower("Osteospermum", R.drawable.f065_osteospermum, "Generating description ... Please wait"));
        list.add(new Flower("Spring crocus", R.drawable.f066_spring_crocus, "Generating description ... Please wait"));
        list.add(new Flower("Bearded iris", R.drawable.f067_bearded_iris, "Generating description ... Please wait"));
        list.add(new Flower("Wildflower", R.drawable.f068_windflower, "Generating description ... Please wait"));
        list.add(new Flower("Tree poppy", R.drawable.f069_tree_poppy, "Generating description ... Please wait"));
        list.add(new Flower("Gazania", R.drawable.f070_gazania, "Generating description ... Please wait"));
        list.add(new Flower("Azalea", R.drawable.f071_azalea, "Generating description ... Please wait"));
        list.add(new Flower("Water lily", R.drawable.f072_water_lily, "Generating description ... Please wait"));
        list.add(new Flower("Rose", R.drawable.f073_rose, "Generating description ... Please wait"));
        list.add(new Flower("Thorn apple", R.drawable.f074_thorn_apple, "Generating description ... Please wait"));
        list.add(new Flower("Morning glory", R.drawable.f075_morning_glory, "Generating description ... Please wait"));
        list.add(new Flower("Passion flower", R.drawable.f076_passion_flower, "Generating description ... Please wait"));
        list.add(new Flower("Lotus", R.drawable.f077_lotus, "Generating description ... Please wait"));
        list.add(new Flower("Toad lily", R.drawable.f078_toad_lily, "Generating description ... Please wait"));
        list.add(new Flower("Anthurium", R.drawable.f079_anthurium, "Generating description ... Please wait"));
        list.add(new Flower("Frangipani", R.drawable.f080_frangipani, "Generating description ... Please wait"));
        list.add(new Flower("Clematis", R.drawable.f081_clematis, "Generating description ... Please wait"));
        list.add(new Flower("Hibiscus", R.drawable.f082_hibiscus, "Generating description ... Please wait"));
        list.add(new Flower("Columbine", R.drawable.f083_columbine, "Generating description ... Please wait"));
        list.add(new Flower("Desert rose", R.drawable.f084_desert_rose, "Generating description ... Please wait"));
        list.add(new Flower("Tree mallow", R.drawable.f085_tree_mallow, "Generating description ... Please wait"));
        list.add(new Flower("Magnolia", R.drawable.f086_magnolia, "Generating description ... Please wait"));
        list.add(new Flower("Cyclamen", R.drawable.f087_cyclamen, "Generating description ... Please wait"));
        list.add(new Flower("Watercress", R.drawable.f088_watercress, "Generating description ... Please wait"));
        list.add(new Flower("Canna lily", R.drawable.f089_canna_lily, "Generating description ... Please wait"));
        list.add(new Flower("Hippeastrum", R.drawable.f090_hippeastrum, "Generating description ... Please wait"));
        list.add(new Flower("Bee balm", R.drawable.f091_bee_balm, "Generating description ... Please wait"));
        list.add(new Flower("Ball moss", R.drawable.f092_ball_moss, "Generating description ... Please wait"));
        list.add(new Flower("Foxglove", R.drawable.f093_foxglove, "Generating description ... Please wait"));
        list.add(new Flower("Bougainvillea", R.drawable.f094_bougainvillea, "Generating description ... Please wait"));
        list.add(new Flower("Camellia", R.drawable.f095_camellia, "Generating description ... Please wait"));
        list.add(new Flower("Mallow", R.drawable.f096_mallow, "Generating description ... Please wait"));
        list.add(new Flower("Mexican petunia", R.drawable.f097_mexican_petunia, "Generating description ... Please wait"));
        list.add(new Flower("Bromelia", R.drawable.f098_bromelia, "Generating description ... Please wait"));
        list.add(new Flower("Blanket flower", R.drawable.f099_blanket_flower, "Generating description ... Please wait"));
        list.add(new Flower("Trumpet creeper", R.drawable.f100_trumpet_creeper, "Generating description ... Please wait"));
        list.add(new Flower("Blackberry lily", R.drawable.f101_blackberry_lily, "Generating description ... Please wait"));

        loadDescriptionsParallel(list);


    }

    private static void loadDescriptionsParallel(ArrayList<Flower> list) {
        int totalFlowers = list.size();
        int numBatches = 5; // 5 parallel calls
        int batchSize = (int) Math.ceil((double) totalFlowers / numBatches);

        // CountDownLatch to track when all batches complete
        CountDownLatch latch = new CountDownLatch(numBatches);

        // Create thread pool for parallel execution
        ExecutorService parallelExecutor = Executors.newFixedThreadPool(numBatches);

        for (int i = 0; i < numBatches; i++) {
            final int batchStart = i * batchSize;
            final int batchEnd = Math.min(batchStart + batchSize, totalFlowers);
            final int batchNumber = i + 1;

            parallelExecutor.submit(() -> {
                try {
                    List<Flower> batch = list.subList(batchStart, batchEnd);
                    fetchDescriptionsForBatch(batch, batchNumber);
                } finally {
                    latch.countDown(); // Mark this batch as complete
                }
            });
        }

        // Optional: Wait for all batches to complete
        new Thread(() -> {
            try {
                latch.await(60, TimeUnit.SECONDS); // Wait max 60 seconds
                Log.d("API", "All batches complete!");
            } catch (InterruptedException e) {
                Log.e("API", "Timeout waiting for batches", e);
            } finally {
                parallelExecutor.shutdown();
            }
        }).start();

        Log.d("API", "Started " + numBatches + " parallel API calls");
    }

    private static void fetchDescriptionsForBatch(List<Flower> batch, int batchNumber) {
        // Build prompt for this batch
        StringBuilder flowerNames = new StringBuilder();
        for (Flower f : batch) {
            flowerNames.append("- ").append(f.name).append("\n");
        }

        Content prompt = new Content.Builder()
                .addText("Provide a 75-word description with fun facts for each flower. " +
                        "Format EXACTLY as:\n" +
                        "FLOWER_NAME:\n" +
                        "• [Main description in 2-3 sentences]\n" +
                        "• [Interesting fact 1]\n" +
                        "• [Interesting fact 2]\n\n" +
                        "Use bullet points (•) for readability on mobile. " +
                        "Use the exact flower names provided. Flowers:\n\n" +
                        flowerNames.toString())
                .build();

        ListenableFuture<GenerateContentResponse> response = model.generateContent(prompt);

        Futures.addCallback(response, new FutureCallback<GenerateContentResponse>() {
            @Override
            public void onSuccess(GenerateContentResponse result) {
                String resultText = result.getText();
                Log.d("API", "Batch " + batchNumber + " received response");

                // Parse response - now looking for multi-line descriptions
                String[] sections = resultText.split("\n\n");

                for (String section : sections) {
                    if (section.contains(":")) {
                        String[] parts = section.split(":", 2);
                        if (parts.length == 2) {
                            String flowerName = parts[0].trim()
                                    .replaceAll("^[\\d\\-\\*\\.\\)]+\\s*", "")
                                    .replaceAll("^\\*\\*", "")
                                    .replaceAll("\\*\\*$", "");
                            String description = parts[1].trim();

                            // Clean up the description formatting
                            description = description
                                    .replaceAll("\\*\\*", "") // Remove markdown bold
                                    .replaceAll("^\\s*•\\s*", "• ") // Normalize bullets
                                    .replaceAll("\n\\s*•\\s*", "\n• "); // Normalize bullets

                            // Find matching flower in batch
                            for (Flower f : batch) {
                                if (f.name.equalsIgnoreCase(flowerName) ||
                                        f.name.toLowerCase().contains(flowerName.toLowerCase()) ||
                                        flowerName.toLowerCase().contains(f.name.toLowerCase())) {
                                    f.setDescription(description);
                                    Log.d("API", "✓ " + f.name);
                                    break;
                                }
                            }
                        }
                    }
                }

                Log.d("API", "Batch " + batchNumber + " complete (" + batch.size() + " flowers)");
            }

            @Override
            public void onFailure(Throwable t) {
                Log.e("API", "Batch " + batchNumber + " failed", t);

                // Set fallback descriptions for this batch
                for (Flower f : batch) {
                    if (f.getDescription() == null || f.getDescription().isEmpty()) {
                        f.setDescription("• Information currently unavailable\n• Please check back later");
                    }
                }
            }
        }, executor);
    }
}
