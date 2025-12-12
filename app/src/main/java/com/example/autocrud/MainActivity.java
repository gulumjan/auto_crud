package com.example.autocrud;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.autocrud.adapter.CarAdapter;
import com.example.autocrud.adapter.HorizontalCarAdapter;
import com.example.autocrud.model.Car;
import com.example.autocrud.utils.JsonUtils;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView horizontalRecyclerView;
    private RecyclerView verticalRecyclerView;
    private HorizontalCarAdapter horizontalAdapter;
    private CarAdapter verticalAdapter;
    private List<Car> allCars;
    private List<Car> displayedCars;
    private boolean sortAscending = true;
    private ChipGroup filterChipGroup;
    private TextInputEditText searchEditText;
    private MaterialButton sortButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        loadCars();
        setupAdapters();
        setupChipGroup();
        setupSearch();
        setupSortButton();
        setupFAB();
    }

    private void initializeViews() {
        horizontalRecyclerView = findViewById(R.id.horizontalRecyclerView);
        verticalRecyclerView = findViewById(R.id.verticalRecyclerView);
        filterChipGroup = findViewById(R.id.filterChipGroup);
        searchEditText = findViewById(R.id.searchEditText);
        sortButton = findViewById(R.id.sortButton);

        // Настройка горизонтального RecyclerView
        LinearLayoutManager horizontalLayoutManager = new LinearLayoutManager(
                this, LinearLayoutManager.HORIZONTAL, false);
        horizontalRecyclerView.setLayoutManager(horizontalLayoutManager);

        // Настройка вертикального RecyclerView
        LinearLayoutManager verticalLayoutManager = new LinearLayoutManager(this);
        verticalRecyclerView.setLayoutManager(verticalLayoutManager);
    }

    private void loadCars() {
        List<Car> savedCars = JsonUtils.loadCarsFromFile(this);
        if (savedCars != null && !savedCars.isEmpty()) {
            allCars = savedCars;
        } else {
            allCars = JsonUtils.loadCarsFromResources(this);
            if (allCars == null) {
                allCars = generateSampleCars();
            }
            JsonUtils.saveCarsToFile(this, allCars);
        }
        displayedCars = new ArrayList<>(allCars);
    }

    private List<Car> generateSampleCars() {
        List<Car> cars = new ArrayList<>();

        // Toyota
        cars.add(new Car(1, "Toyota", "Camry", 2023, 25000, "Black", "Gasoline", 203,
                "https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(2, "Toyota", "Corolla", 2023, 22000, "White", "Hybrid", 169,
                "https://images.unsplash.com/photo-1605559424843-9e4c228bf1c2?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(3, "Toyota", "RAV4", 2023, 28000, "Blue", "Hybrid", 219,
                "https://images.unsplash.com/photo-1568605117036-5fe5e7bab0b7?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));

        // Volkswagen
        cars.add(new Car(4, "Volkswagen", "Golf", 2023, 23000, "Red", "Gasoline", 147,
                "https://images.unsplash.com/photo-1580273916550-e323be2ae537?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(5, "Volkswagen", "Passat", 2023, 29000, "Gray", "Diesel", 190,
                "https://images.unsplash.com/photo-1563720223488-8f2f62a6e71a?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(6, "Volkswagen", "Tiguan", 2023, 32000, "Silver", "Gasoline", 184,
                "https://images.unsplash.com/photo-1563720223488-8f2f62a6e71a?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(7, "Volkswagen", "Polo", 2023, 19000, "Yellow", "Gasoline", 95,
                "https://images.unsplash.com/photo-1503376780353-7e6692767b70?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));

        // BMW
        cars.add(new Car(8, "BMW", "3 Series", 2023, 42000, "Black", "Gasoline", 255,
                "https://images.unsplash.com/photo-1555215695-3004980ad54e?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(9, "BMW", "X5", 2023, 65000, "White", "Diesel", 286,
                "https://images.unsplash.com/photo-1553440569-bcc63803a83d?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(10, "BMW", "5 Series", 2023, 55000, "Blue", "Hybrid", 288,
                "https://images.unsplash.com/photo-1556189250-72ba954cfc2b?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));
        cars.add(new Car(11, "BMW", "X3", 2023, 48000, "Gray", "Gasoline", 248,
                "https://images.unsplash.com/photo-1580273916550-e323be2ae537?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80"));

        return cars;
    }

    private void setupAdapters() {
        // Горизонтальный адаптер для карточек
        horizontalAdapter = new HorizontalCarAdapter(displayedCars, new HorizontalCarAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Car car) {
                openCarDetails(car);
            }

            @Override
            public void onViewDetailsClick(Car car) {
                openCarDetails(car);
            }
        });
        horizontalRecyclerView.setAdapter(horizontalAdapter);

        // Вертикальный адаптер для списка
        verticalAdapter = new CarAdapter(displayedCars, new CarAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Car car) {
                openCarDetails(car);
            }

            @Override
            public void onItemLongClick(Car car) {
                // Долгое нажатие - можно добавить контекстное меню
            }

            @Override
            public void onFavoriteClick(Car car) {
                toggleFavorite(car);
            }
        });
        verticalRecyclerView.setAdapter(verticalAdapter);
    }

    private void setupChipGroup() {
        filterChipGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.chipAll) {
                displayedCars = new ArrayList<>(allCars);
            } else if (checkedId == R.id.chipToyota) {
                filterByManufacturer("Toyota");
            } else if (checkedId == R.id.chipVolkswagen) {
                filterByManufacturer("Volkswagen");
            } else if (checkedId == R.id.chipBMW) {
                filterByManufacturer("BMW");
            }
            updateAdapters();
        });
    }

    private void setupSearch() {
        searchEditText.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus && searchEditText.getText().toString().isEmpty()) {
                displayedCars = new ArrayList<>(allCars);
                updateAdapters();
            }
        });

        // Можно добавить поиск по тексту с задержкой
        searchEditText.setOnEditorActionListener((v, actionId, event) -> {
            filterCars(searchEditText.getText().toString());
            return false;
        });
    }

    private void setupSortButton() {
        sortButton.setOnClickListener(v -> {
            sortByPrice();
            updateSortButtonText();
        });
    }

    private void setupFAB() {
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddCarActivity.class);
            startActivityForResult(intent, 1);
        });
    }

    private void filterByManufacturer(String manufacturer) {
        List<Car> filtered = new ArrayList<>();
        for (Car car : allCars) {
            if (car.getManufacturer().equals(manufacturer)) {
                filtered.add(car);
            }
        }
        displayedCars = filtered;
    }

    private void filterCars(String query) {
        List<Car> filtered = new ArrayList<>();
        for (Car car : allCars) {
            if (car.getManufacturer().toLowerCase().contains(query.toLowerCase()) ||
                    car.getModel().toLowerCase().contains(query.toLowerCase()) ||
                    car.getColor().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(car);
            }
        }
        displayedCars = filtered;
        updateAdapters();
    }

    private void sortByPrice() {
        if (sortAscending) {
            Collections.sort(displayedCars, Comparator.comparingDouble(Car::getPrice));
        } else {
            Collections.sort(displayedCars, (c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()));
        }
        sortAscending = !sortAscending;
        updateAdapters();
    }

    private void updateSortButtonText() {
        String text = sortAscending ? "Sort: High to Low" : "Sort: Low to High";
        sortButton.setText(text);
    }

    private void updateAdapters() {
        horizontalAdapter.updateData(displayedCars);
        verticalAdapter.updateData(displayedCars);
    }

    private void openCarDetails(Car car) {
        Intent intent = new Intent(MainActivity.this, EditCarActivity.class);
        intent.putExtra("car", car);
        startActivityForResult(intent, 2);
    }

    private void toggleFavorite(Car car) {
        car.setFavorite(!car.isFavorite());
        // Сохраняем изменения
        JsonUtils.saveCarsToFile(this, allCars);
        // Обновляем адаптер
        verticalAdapter.updateData(displayedCars);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_reset) {
            displayedCars = new ArrayList<>(allCars);
            filterChipGroup.clearCheck();
            filterChipGroup.check(R.id.chipAll);
            searchEditText.setText("");
            updateAdapters();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            loadCars();
            displayedCars = new ArrayList<>(allCars);
            updateAdapters();
        }
    }
}