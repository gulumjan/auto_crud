package com.example.autocrud.utils;

import android.content.Context;
import android.content.res.Resources;

import com.example.autocrud.R;
import com.google.gson.Gson;
import com.example.autocrud.model.CarData;
import com.example.autocrud.model.Car;
import java.io.InputStream;
import java.util.List;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.File;

public class JsonUtils {
    private static final String FILE_NAME = "cars.json";
    private static Gson gson = new Gson();

    public static List<Car> loadCarsFromResources(Context context) {
        try {
            Resources resources = context.getResources();
            InputStream inputStream = resources.openRawResource(R.raw.cars);
            byte[] buffer = new byte[inputStream.available()];
            inputStream.read(buffer);
            inputStream.close();
            String json = new String(buffer, "UTF-8");

            CarData carData = gson.fromJson(json, CarData.class);
            return carData.getCars();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void saveCarsToFile(Context context, List<Car> cars) {
        try {
            CarData carData = new CarData();
            carData.setCars(cars);
            String json = gson.toJson(carData);

            FileOutputStream outputStream = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            outputStream.write(json.getBytes());
            outputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Car> loadCarsFromFile(Context context) {
        try {
            File file = new File(context.getFilesDir(), FILE_NAME);
            if (!file.exists()) {
                return null;
            }

            FileInputStream inputStream = new FileInputStream(file);
            byte[] buffer = new byte[inputStream.available()];
            inputStream.read(buffer);
            inputStream.close();
            String json = new String(buffer, "UTF-8");

            CarData carData = gson.fromJson(json, CarData.class);
            return carData.getCars();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}