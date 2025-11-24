![Android](https://img.shields.io/badge/Platform-Android-green)
![TensorFlow Lite](https://img.shields.io/badge/TensorFlow_Lite-2.14-orange)
![Firebase](https://img.shields.io/badge/Firebase-Enabled-yellow)

# FlowerLens

### Team Members - Carson Jones 801233808 and Zachary Gurley 801257112

FlowerLens is an Android application that utilizes a TensorFlow Lite model to identify flowers from images and Firebase for Google Gemini generated flower descriptions and fun facts. Users can capture a photo, upload one from their gallery, or browse a full list of the flowers that are included in the app. In addition to the app, we have notebook workflows for training / fine tuning the model, converting the .keras model file to .tflite for use inside of the app, and how to evaluate the model itself with different metrics

## Table of Contents
1. [Installation / Setup](#installation--setup)
2. [Project Folder Structure](#4-project-folder-structure)
3. [Deployment Details](#5-deployment-details)
4. [Model Fine Tuning and Conversion](#6-model-fine-tuning-and-conversion)
5. [Creating Model Metrics](#creating-model-metrics)

![alt text](ReadmeImages/image.png) ![alt text](ReadmeImages/image-1.png)![alt text](ReadmeImages/image-2.png)

# Installation / Setup

## 1. Requirements

- To run the application on an external Android device, you will need an Android 10.0 or higher installed. With this you will also need the APK file for installation on your device.
- To run the application via Android Studio, you will need Android studio version 2025.1.3+ (Narwhal+). The instructions to install the newest version of Android Studio can be found at this link - https://developer.android.com/studio/install
- Google Colab will be required to run the .ipynb files that were used to train the model and convert it to the correct file types

## 2. Required Libraries and Versions

**Required for the application (Handled by the application, no action required):**
- TensorFlow Lite 2.14.0
- TensorFlow Lite support 0.4.4
- Firebase 34.6.0
- Google Guava 31.0.1-Android
- Reactive streams 1.0.4

**Required for the application (User action required, ensure up to date version of Android Studio is installed):**
- Min SDK = 24
- Target SDK = 36

**Required to run the notebook files in Google Colab:**
- TensorFlow 2.19.0
- TensorFlow Datasets 4.9.9
- NumPy 2.0.2
- JSON 2.0.9
- Scikit-Learn 1.6.1
- MatPlotLib 3.10.0


Model IPYNB files and downloaded dataset can be found here: https://drive.google.com/drive/folders/1pRufLrVKZnj2h-obKCNwaASWn9vsK2bH?usp=sharing

## 3. System Run Instructions

**Setup on external Android device:**
1. Transfer the APK file to your device via email, cloud storage, or USB.
2. On your device, go to Settings -> Security -> Install unknown apps.
3. Choose the app (Gmail, Files, Chrome) that will open the APK and enable Allow from this source.
4. Locate the APK on your device and tap Install.
5. Once installed, tap Open to launch the app.

**Setup via web browser Emulator:**
1. Open the web browser.
2. Navigate to the emulator.
3. Sign in using a google account.
4. Select Upload an App
5. Navigate to the APK and select file to create online instance of application
6. Select Tap to Start on emulator to launch the application

**Setup via Android Studio:**
1. Download the project folder called FlowerProject
2. Open Android Studio
3. Select the 3 bars at the top -> Open -> select the FlowerProject folder
4. Once everything has loaded, select 'Device manager' on the right side of the screen
5. Click the + near the top of the window that opens, and select 'Create Virtual Device'
6. Select any of the devices that have the google play icon next to them
7. Select the play button (triangle) at the top of the screen

## 4. Project Folder Structure
```
FlowerLens/
├── .git/
├── .ipynb_checkpoints/
├── checkpoints/
├── FlowerProject/
├── logs/
├── ModelFiles/
├── ReadmeImages/
├── app-debug.apk
├── FlowerLens Final Report.pdf
├── FlowerLensPresentation.mp4
├── FlowerLensFinalPresentation.ppt
├── README.md
└── requirements.txt
```
**Key Directories:**
- `FlowerProject` - Contains the source code for the application, can be imported directly into Android Studio to run
- `ModelFiles` - Contains the .ipynb files from the training and two zip files, `FlowerLensMetrics.zip` contains the images of the metrics and a JSON file of the training history, and `FlowerLensModelSaveData.zip` which has the best models saved on it from the training process
- `ReadmeImages` - Contains the images used in this Readme file
- `app-debug.apk` - The APK file used to load the project inside of an emulator
- `FlowerLensPresentation.mp4` - Final recording required for submission
- `FlowerLensFinalPresentation.ppt` - Final presentation required for submission
- `FlowerLens Final Report.pdf` - Final report required for submission


```
FlowerProject/
├── .gradle/
├── .idea/
├── app/
│   ├── build/
│   │   └── sampledata/
│   └── src/
│       ├── androidTest/
│       ├── main/
│       │   ├── assets/
│       │   │   ├── English_Marigold.jpg
│       │   │   ├── Yellow_French_Marigold_Flower.jpg
│       │   │   ├── magnus-purple-coneflower.jpg
│       │   │   ├── redGinger.jpg
│       │   │   ├── PassionFlower.jpg
│       │   │   ├── Small_Red_Rose.jpg
│       │   │   ├── Sunflower.jpg
│       │   │   ├── water_lily.jpg
│       │   │   ├── labels.txt
│       │   │   ├── model_float32.tflite
│       │   ├── java/
│       │   │   └── com.example.flowerproject/
│       │   │       ├── fragments/
│       │   │       │   ├── FlowerDetailsFragment.java
│       │   │       │   ├── FlowerListFragment.java
│       │   │       │   ├── HomeFragment.java
│       │   │       │   └── ImageFragment.java
│       │   │       ├── models/
│       │   │       │   ├── Data.java
│       │   │       │   ├── Flower.java
│       │   │       │   └── FlowerClassifier.java
│       │   │       └── MainActivity.java
│       │   └── res/
│       │       ├── assets/
│       │       ├── drawable/
│       │       ├── layout/
│       │       ├── mipmap-anydpi-v26/
│       │       ├── mipmap-hdpi/
│       │       ├── mipmap-mdpi/
│       │       ├── mipmap-xhdpi/
│       │       ├── mipmap-xxhdpi/
│       │       └── values/
│       └── test/
└── gradle/
```

**Key Directories:**
- `main/assets` - Holds the classification model, the labels that the model uses to classify images, and a few test images for the user to use that are uploaded to the devices gallery upon opening the application
- `com.example.flowerproject/fragments` - Holds all of the fragments that are used within the app for its different functions
- `com.example.flowerproject/models` - Contains the different classes used throughout the project, along with the setup for the classifier itself and the data setup as well
- `res/drawable` - This holds all of the images that we are using throughout our project
- `res/layout` - This has all of the layout files for the different pages throughout our application

## 5. Deployment Details

- The FlowerLens application is deployed locally through an Android APK file. Users can install the APK directly onto their android device or run it via an Android emulator (Android Studio or Appetize.io).
- The project does not use backend hosting for the model as the TensorFlow Lite model runs on-device. Flower descriptions and facts are generated at runtime via Firebase + Google Gemini API calls.

**APK Location:**
- After building: `app/build/outputs/apk/debug/app-debug.apk`
- A copy of the APK file will also be included in the submission folder for ease of access: `FlowerLens/app-debug.apk`


## 6. Model Fine Tuning and Conversion

## Re-training/ fine-tuning the model

### Requirements

- Access to the model IPYNB file.
- Access to Google Colab.
- Labeled Dataset of flower images.

### Step 1: Upload Dataset to Google Drive

1. Upload the dataset for use to Google Drive into the "Fine_Tune_Data" folder.

### Step 2: Access Google Colab

1. Open the model IPYNB file in Google Colab.
2. Run the first block to mount the file to Google Drive.
3. Update model paths to match personal file directory:
   - `DATA_DIR`: Path to the fine-tune dataset
   - `MODEL_DIR`: Path to model save location
   - `HISTORY_PATH`: Path to save history for metrics
4. Update Dataset Name:
   - Note: The current code assumes the use of a TensorFlow Dataset which can be found at https://www.tensorflow.org/datasets/catalog/overview
   - `DATA_NAME`: The name of the tensorflow dataset to use

### Step 3: Switch Hardware and Run Model

1. Select the Runtime dropdown.
2. Select Change Runtime Type.
3. Under Hardware Accelerator select T4 GPU.
4. Select Save.
5. Run all cells to train and save the model.

## Uploading Trained Model

### Requirements

- Access to the model conversion IPYNB file.
- Access to Google Colab.
- Android Studio downloaded.
- Access to Android Studio Project.


### Step 1: Convert Saved Model to TFLite

1. Open the Convert Model IPYNB file in Google Colab.
2. Run the first cell to mount Google Drive.
3. Update model paths to match personal file directory:
   - `OUTPUT_DIR`: Path to the output save location
   - `MODEL_DIR`: Path to saved model location
4. Run all cells to convert the model.
5. Download the converted model from Google Drive.

### Step 2: Update Existing Model in Android Studio

1. Open the FlowerLens project in Android Studio.
2. Navigate to the assets folder:
   - The path for the assets folder is `src/main/assets`
3. Replace the `model_32.tflite` file with the updated version.

### Step 3: Generate APK file for distribution

1. Select Build -> Build App Bundle(s) / APK(s) -> Build APK(s)
2. Select Locate to locate the new APK file.

**Note:** If the user has access to the project within Android Studio the APK does not need to be generated to test the new model. The user can simply run the build through an emulator in Android Studio.

## Creating Model metrics

### Requirements

- Access to the Model Metrics IPYNB file.
- Access to Google Colab.

### Step 1: Access Google Colab

1. Open the Model Metrics IPYNB file in Google Colab.
2. Run the first block to mount the file to Google Drive.
3. Update model paths to match personal file directory:
   - `DATA_DIR`: Path to the fine-tune dataset
   - `MODEL_DIR`: Path to model save location
   - `HISTORY_PATH`: Path to save history for metrics
4. Run all cells to generate model metric graphs.
   - Note: Metrics should be generated after the model has been re-trained/fine-tuned.


