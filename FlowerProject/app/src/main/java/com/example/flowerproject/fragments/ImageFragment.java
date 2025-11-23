package com.example.flowerproject.fragments;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.flowerproject.databinding.ListItemFlowerBinding;
import com.example.flowerproject.databinding.ListItemFlowerPredictionBinding;
import com.example.flowerproject.models.Data;
import com.example.flowerproject.models.Flower;
import com.example.flowerproject.models.FlowerClassifier;
import com.example.flowerproject.databinding.FragmentImageBinding;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ImageFragment extends Fragment {

    FragmentImageBinding binding;
    Uri photoUri;

    FlowerClassifier flowerClassifier;

    List<FlowerClassifier.Prediction> top5 = new ArrayList<>();

    RecyclerView recyclerView;
    PredictionAdapter predictionAdapter;


    ActivityResultLauncher<Intent> galleryLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult result) {
                            if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                                Uri uri = result.getData().getData();
                                binding.imageViewSearch.setImageURI(uri);
                                photoUri = uri;
                            }
                        }
                    });

    // Launch camera
    ActivityResultLauncher<Uri> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.TakePicture(),
                    new ActivityResultCallback<Boolean>() {
                        @Override
                        public void onActivityResult(Boolean success) {
                            if (success) {
                                binding.imageViewSearch.setImageURI(photoUri);
                            }
                        }
                    });

    ActivityResultLauncher<String> cameraPermissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    new ActivityResultCallback<Boolean>() {
                        @Override
                        public void onActivityResult(Boolean isGranted) {
                            if (isGranted) {
                                takePhoto();
                            }
                        }
                    });

    public ImageFragment() {
        // Required empty public constructor
    }

    public static ImageFragment newInstance() {
        ImageFragment fragment = new ImageFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentImageBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (photoUri != null) {
            binding.imageViewSearch.setImageURI(photoUri);
        }

        ArrayList flowerList = mListener.getFlowerList();
        Log.d("TAG", "onViewCreated: " + flowerList.size());

        binding.buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.returnToHome();
            }
        });

        binding.buttonGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();
            }
        });

        binding.buttonPicture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (requireContext().checkSelfPermission(android.Manifest.permission.CAMERA)
                        == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    takePhoto();
                } else {
                    cameraPermissionLauncher.launch(android.Manifest.permission.CAMERA);
                }
            }
        });

        binding.buttonContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    flowerClassifier = new FlowerClassifier(requireContext());

                    runClassification();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false ));

        predictionAdapter = new PredictionAdapter();
        recyclerView.setAdapter(predictionAdapter);

    }

    FlowerImageListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (FlowerImageListener) context;
    }

    public interface FlowerImageListener {
        void returnToHome();

        void goToFlowerDetails(Flower flower);

        ArrayList getFlowerList();

    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(intent);
    }

    private void takePhoto() {
        photoUri = createImageUri();
        cameraLauncher.launch(photoUri);
    }

    private Uri createImageUri() {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.TITLE, "Flower Image");
        return requireContext().getContentResolver()
                .insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
    }

    private void runClassification() {
        if (photoUri == null) return;

        try {
            // Convert URI to Bitmap
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(requireContext().getContentResolver(), photoUri);

            // Run classifier
            top5.clear();
            top5.addAll(flowerClassifier.classifyTop5(bitmap));

            StringBuilder resultText = new StringBuilder();
            for (FlowerClassifier.Prediction p : top5) {
                resultText.append(p.label)
                        .append(" : ")
                        .append(String.format("%.2f", p.confidence * 100))
                        .append("%\n");
            }

            // Display result
//            binding.textViewResult.setText(resultText);
            predictionAdapter.notifyDataSetChanged();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (flowerClassifier != null) {
            flowerClassifier.close();
        }
    }

    class PredictionAdapter extends RecyclerView.Adapter<PredictionAdapter.PredictionViewHolder> {

        @NonNull
        @Override
        public PredictionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemFlowerPredictionBinding binding = ListItemFlowerPredictionBinding.inflate(getLayoutInflater(), parent, false);
            return new PredictionViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull PredictionViewHolder holder, int position) {
            FlowerClassifier.Prediction prediction;
            prediction = top5.get(position);
            holder.SetupUI(prediction);
        }

        @Override
        public int getItemCount() {

            return top5.size();
        }

        class PredictionViewHolder extends RecyclerView.ViewHolder {
            ListItemFlowerPredictionBinding mBinding;

            public PredictionViewHolder(ListItemFlowerPredictionBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void SetupUI(FlowerClassifier.Prediction prediction) {
                ArrayList<Flower> searchList = mListener.getFlowerList();
                Flower currentFlower = Data.getFlowerByName(prediction.label, searchList);
                String label = prediction.label;

                if (label != null && label.length() > 1) {
                    label = label.substring(0,1).toUpperCase() + label.substring(1).toLowerCase();
                } else if (label != null) {
                    label = label.toUpperCase();
                }
                mBinding.textViewPredictionName.setText(label);
                mBinding.textViewConfidence.setText(String.format("Confidence: " + "%.2f", prediction.confidence * 100) + "%");
                Log.d("TAG", "SetupUI: " + currentFlower.toString());
                mBinding.imageViewPrediction.setImageResource(currentFlower.getImageResourceId());
                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        mListener.goToFlowerDetails(currentFlower);
                    }
                });
            }
        }


    }




}