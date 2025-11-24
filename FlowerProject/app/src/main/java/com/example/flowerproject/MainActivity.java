// Carson Jones 801233808 and Zachary Gurley 801233808

package com.example.flowerproject;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.flowerproject.fragments.FlowerDetailsFragment;
import com.example.flowerproject.fragments.FlowerListFragment;
import com.example.flowerproject.fragments.HomeFragment;
import com.example.flowerproject.fragments.ImageFragment;
import com.example.flowerproject.models.Data;
import com.example.flowerproject.models.Flower;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements HomeFragment.HomeListener, FlowerDetailsFragment.FlowerDetailsListener, FlowerListFragment.FlowerListListener, ImageFragment.FlowerImageListener {

    ArrayList<Flower> flowerList = new ArrayList<>();

    private ActivityResultLauncher<String> permissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new HomeFragment())
                .commit();

        Data.setupFlowerList(flowerList);

        permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        saveImagesToGallery();
                    }
                }
        );

        checkPermissionAndSave();
    }

    private void checkPermissionAndSave() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES);
        } else {
            permissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }
    }

    private void saveImagesToGallery() {
        String[] assetImages = {"English_Marigold.jpg", "PassionFlower.jpg", "Small_Red_Rose.jpg", "Sunflower.jpg", "water_lily.jpg", "Yellow_French_Marigold_Flower.jpg", "Pelargonium.jpg", "magnus-purple-coneflower.jpg", "redGinger.jpg"};

        for (String fileName : assetImages) {
            saveAssetImageToGallery(fileName);
        }
    }

    private void saveAssetImageToGallery(String fileName) {
        ContentResolver resolver = getContentResolver();

        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
        values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/FlowerLens");
        values.put(MediaStore.Images.Media.IS_PENDING, 1);

        Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        if (uri != null) {
            try {
                InputStream inputStream = getAssets().open(fileName);
                OutputStream outputStream = resolver.openOutputStream(uri);

                if (outputStream != null) {
                    byte[] buffer = new byte[1024];
                    int length;

                    while ((length = inputStream.read(buffer)) > 0) {
                        outputStream.write(buffer, 0, length);
                    }

                    outputStream.close();
                }

                inputStream.close();

                values.clear();
                values.put(MediaStore.Images.Media.IS_PENDING, 0);
                resolver.update(uri, values, null, null);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }




    @Override
    public void goToFlowerList() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new FlowerListFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToSubmitImage() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new ImageFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public ArrayList getFlowerList() {
        return flowerList;
    }

    @Override
    public void goToFlowerDetails(Flower flower) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, FlowerDetailsFragment.newInstance(flower))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goBackToHome() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void returnToList() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void returnToHome() {
        getSupportFragmentManager().popBackStack();
    }
}