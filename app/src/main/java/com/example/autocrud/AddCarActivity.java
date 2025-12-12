package com.example.autocrud;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.autocrud.model.Car;
import com.example.autocrud.utils.JsonUtils;
import java.util.List;
import java.util.Random;

public class AddCarActivity extends AppCompatActivity {
    private EditText manufacturerEditText;
    private EditText modelEditText;
    private EditText yearEditText;
    private EditText priceEditText;
    private EditText colorEditText;
    private EditText fuelTypeEditText;
    private EditText horsepowerEditText;
    private EditText imageUrlEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        initializeViews();
        setupButtons();
    }

    private void initializeViews() {
        manufacturerEditText = findViewById(R.id.manufacturerEditText);
        modelEditText = findViewById(R.id.modelEditText);
        yearEditText = findViewById(R.id.yearEditText);
        priceEditText = findViewById(R.id.priceEditText);
        colorEditText = findViewById(R.id.colorEditText);
        fuelTypeEditText = findViewById(R.id.fuelTypeEditText);
        horsepowerEditText = findViewById(R.id.horsepowerEditText);
        imageUrlEditText = findViewById(R.id.imageUrlEditText);
    }

    private void setupButtons() {
        Button saveButton = findViewById(R.id.saveButton);
        saveButton.setOnClickListener(v -> saveCar());

        Button cancelButton = findViewById(R.id.cancelButton);
        cancelButton.setOnClickListener(v -> finish());
    }

    private void saveCar() {
        if (validateInput()) {
            List<Car> existingCars = JsonUtils.loadCarsFromFile(this);

            String imageUrl = imageUrlEditText.getText().toString().trim();
            if (imageUrl.isEmpty()) {
                // Используем placeholder если URL не указан
                imageUrl = "https://images.unsplash.com/photo-1503376780353-7e6692767b70?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80";
            }

            Car newCar = new Car(
                    new Random().nextInt(100000),
                    manufacturerEditText.getText().toString().trim(),
                    modelEditText.getText().toString().trim(),
                    Integer.parseInt(yearEditText.getText().toString().trim()),
                    Double.parseDouble(priceEditText.getText().toString().trim()),
                    colorEditText.getText().toString().trim(),
                    fuelTypeEditText.getText().toString().trim(),
                    Integer.parseInt(horsepowerEditText.getText().toString().trim()),
                    imageUrl
            );

            existingCars.add(newCar);
            JsonUtils.saveCarsToFile(this, existingCars);

            Toast.makeText(this, "Car added successfully!", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        }
    }

    private boolean validateInput() {
        if (manufacturerEditText.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Enter manufacturer", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (modelEditText.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Enter model", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (yearEditText.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Enter year", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (priceEditText.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Enter price", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}