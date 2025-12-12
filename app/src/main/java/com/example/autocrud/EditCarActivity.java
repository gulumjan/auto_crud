package com.example.autocrud;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.autocrud.model.Car;
import com.example.autocrud.utils.JsonUtils;
import java.util.List;

public class EditCarActivity extends AppCompatActivity {
    private Car car;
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
        setContentView(R.layout.activity_edit_car);

        car = (Car) getIntent().getSerializableExtra("car");

        if (car == null) {
            finish();
            return;
        }

        initializeViews();
        populateFields();
        setupButtons();
    }

    private void initializeViews() {
        manufacturerEditText = findViewById(R.id.editManufacturerEditText);
        modelEditText = findViewById(R.id.editModelEditText);
        yearEditText = findViewById(R.id.editYearEditText);
        priceEditText = findViewById(R.id.editPriceEditText);
        colorEditText = findViewById(R.id.editColorEditText);
        fuelTypeEditText = findViewById(R.id.editFuelTypeEditText);
        horsepowerEditText = findViewById(R.id.editHorsepowerEditText);
        imageUrlEditText = findViewById(R.id.editImageUrlEditText);
    }

    private void populateFields() {
        manufacturerEditText.setText(car.getManufacturer());
        modelEditText.setText(car.getModel());
        yearEditText.setText(String.valueOf(car.getYear()));
        priceEditText.setText(String.valueOf(car.getPrice()));
        colorEditText.setText(car.getColor());
        fuelTypeEditText.setText(car.getFuelType());
        horsepowerEditText.setText(String.valueOf(car.getHorsepower()));
        imageUrlEditText.setText(car.getImageUrl());
    }

    private void setupButtons() {
        Button updateButton = findViewById(R.id.editUpdateButton);
        updateButton.setOnClickListener(v -> updateCar());

        Button deleteButton = findViewById(R.id.editDeleteButton);
        deleteButton.setOnClickListener(v -> deleteCar());

        Button cancelButton = findViewById(R.id.editCancelButton);
        cancelButton.setOnClickListener(v -> finish());
    }

    private void updateCar() {
        if (validateInput()) {
            List<Car> cars = JsonUtils.loadCarsFromFile(this);

            for (int i = 0; i < cars.size(); i++) {
                if (cars.get(i).getId() == car.getId()) {
                    String imageUrl = imageUrlEditText.getText().toString().trim();
                    if (imageUrl.isEmpty()) {
                        imageUrl = car.getImageUrl(); // Сохраняем старый URL если новый пустой
                    }

                    Car updatedCar = new Car(
                            car.getId(),
                            manufacturerEditText.getText().toString().trim(),
                            modelEditText.getText().toString().trim(),
                            Integer.parseInt(yearEditText.getText().toString().trim()),
                            Double.parseDouble(priceEditText.getText().toString().trim()),
                            colorEditText.getText().toString().trim(),
                            fuelTypeEditText.getText().toString().trim(),
                            Integer.parseInt(horsepowerEditText.getText().toString().trim()),
                            imageUrl
                    );
                    updatedCar.setFavorite(car.isFavorite()); // Сохраняем статус избранного

                    cars.set(i, updatedCar);
                    break;
                }
            }

            JsonUtils.saveCarsToFile(this, cars);
            Toast.makeText(this, "Car updated successfully!", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        }
    }

    private void deleteCar() {
        List<Car> cars = JsonUtils.loadCarsFromFile(this);

        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getId() == car.getId()) {
                cars.remove(i);
                break;
            }
        }

        JsonUtils.saveCarsToFile(this, cars);
        Toast.makeText(this, "Car deleted successfully!", Toast.LENGTH_SHORT).show();
        setResult(RESULT_OK);
        finish();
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