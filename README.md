![Android](https://img.shields.io/badge/Platform-Android-green)
![TensorFlow Lite](https://img.shields.io/badge/TensorFlow_Lite-2.14-orange)
![Firebase](https://img.shields.io/badge/Firebase-Enabled-yellow)

# FlowerLens

### Team Members - Carson Jones 801233808 and Zachary Gurley 801257112

FlowerLens is an Android application that utilizes a TensorFlow Lite model to identify flowers from images and Firebase for Google Gemini generated flower descriptions and fun facts. Users can capture a photo, upload one from their gallery, or browse a full list of the flowers that are included in the app. In addition to the app, we have notebook workflows for training / fine tuning the model, converting the .keras model file to .tflite for use inside of the app, and how to evaluate the model itself with different metrics

![alt text](ReadmeImages/image.png) ![alt text](ReadmeImages/image-1.png)![alt text](ReadmeImages/image-2.png)

# Installation / Setup

1. Requirements

   - To run the application on an external Android device, you will need an Android 10.0 or higher installed. With this you will also need the APK file for installation on your device.
   - To run the application via Android Studio, you will need Android studio version 2025.1.3+ (Narwhal+). The instructions to install the newest version of Android Studio can be found at this link - https://developer.android.com/studio/install
   - Google Colab will be required to run the .ipynb files that were used to train the model and convert it to the correct file types

2. Required Libraries and Versions

   - Required for the application (Handled by the application, no action required)
     - TensorFlow Lite 2.14.0
     - TensorFlow Lite support 0.4.4
     - Firebase 34.6.0
     - Google Guava 31.0.1-Android
     - Reactive streams 1.0.4
   - Required for the application (User action required, ensure up to date version of Android Studio is installed)
     - Min SDK = 24
     - Target SDK = 36
   - Required to run the notebook files in Google Colab
     - TensorFlow 2.19.0
     - TensorFlow Datasets 4.9.9
     - NumPy 2.0.2
     - JSON 2.0.9
     - Scikit-Learn 1.6.1
     - MatPlotLib 3.10.0

3. System Run Instructions

   - Setup on external Android device
     - Transfer the APK file to your device via email, cloud storage, or USB.
     - On your device, go to Settings -> Security -> Install unknown apps.
     - Choose the app (Gmail, Files, Chrome) that will open the APK and enable Allow from this source.
     - Locate the APK on your device and tap Install.
     - Once installed, tap Open to launch the app.
   - Setup via web browser Emulator
     - Open the web browser.
     - Navigate to the emulator.
     - Sign in using a google account.
     - Select Upload an App
     - Navigate to the APK and select file to create online instance of application
     - Select Tap to Start on emulator to launch the application
   - Setup via Android Studio
     - Download the project folder called FlowerProject
     - Open Android Studio
     - Select the 3 bars at the top -> Open -> select the FlowerProject folder
     - Once everything has loaded, select 'Device manager' on the right side of the screen
     - Click the + near the top of the window that opens, and select 'Create Virtual Device'
     - Select any of the devices that have the google play icon next to them
     - Select the play button (triangle) at the top of the screen

4. Project Folder Structure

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

- main/assets - Holds the classification model, the labels that the model uses to classify images, and a few test images for the user to use that are uploaded to the devices gallery upon opening the application
- com.example.flowerproject/fragments - Holds all of the fragments that are used within the app for its different functions
- com.example.flowerproject/models - Contains the different classes used throughout the project, along with the setup for the classifier itself and the data setup as well.
- res/drawable - This holds all of the images that we are using throughout our project
- res/layout - This has all of the layout files for the different pages throughout our application

5. Deployment Details

- The FlowerLens application is deployed locally through an Android APK file. Users can install the APK directly onto their android device or run it via an Android emulator (Android Studio or Appetize.io).
- The project does not use backend hosting for the model as the TensorFlow Lite model runs on-device. Flower descriptions and facts are generated at runtime via Firebase + Google Gemini APi calls
