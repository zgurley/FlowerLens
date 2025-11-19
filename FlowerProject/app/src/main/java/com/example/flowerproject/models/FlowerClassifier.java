package com.example.flowerproject.models;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;

import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.support.common.FileUtil;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class FlowerClassifier {

    private static final String TAG = "FlowerClassifier";
    private Interpreter interpreter;
    private List<String> labels;
    private int inputSize = 224;
    private final int NUM_CLASSES = 102;

    public FlowerClassifier(Context context) throws IOException {
        interpreter = new Interpreter(FileUtil.loadMappedFile(context, "model_float32.tflite"));
        labels = FileUtil.loadLabels(context, "labels.txt");

        Log.d(TAG, "Model loaded successfully");
    }

    public static class Prediction {
        public String label;
        public float confidence;

        public Prediction(String label, float confidence) {
            this.label = label;
            this.confidence = confidence;
        }
    }

    public List<Prediction> classifyTop5(Bitmap bitmap) {
        if (bitmap == null) return Collections.emptyList();

        ByteBuffer inputBuffer = convertBitmapToByteBuffer(bitmap);
        float[][] output = new float[1][NUM_CLASSES];

        interpreter.run(inputBuffer, output);

        // Build list of predictions
        List<Prediction> predictions = new ArrayList<>();
        for (int i = 0; i < NUM_CLASSES; i++) {
            predictions.add(new Prediction(labels.get(i), output[0][i]));
        }

        Collections.sort(predictions, new Comparator<Prediction>() {
            @Override
            public int compare(Prediction o1, Prediction o2) {
                return Float.compare(o2.confidence, o1.confidence);
            }
        });

        return predictions.subList(0, Math.min(5, predictions.size()));
    }

    private ByteBuffer convertBitmapToByteBuffer(Bitmap bitmap) {
        ByteBuffer buffer = ByteBuffer.allocateDirect(1 * inputSize * inputSize * 3 * 4);
        buffer.order(ByteOrder.nativeOrder());

        Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, inputSize, inputSize, true);

        int[] intValues = new int[inputSize * inputSize];
        scaledBitmap.getPixels(intValues, 0, inputSize, 0, 0, inputSize, inputSize);

        for (int px : intValues) {
            float r = ((px >> 16) & 0xFF);
            float g = ((px >> 8) & 0xFF);
            float b = (px & 0xFF);

            buffer.putFloat(r);
            buffer.putFloat(g);
            buffer.putFloat(b);
        }

        buffer.rewind();
        return buffer;
    }

    public void close() {
        if (interpreter != null) {
            interpreter.close();
            interpreter = null;
        }
    }
}