package com.example.autocrud.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.autocrud.R;
import com.example.autocrud.model.Car;
import com.example.autocrud.utils.ImageLoader;
import java.util.List;
import java.util.Locale;

public class HorizontalCarAdapter extends RecyclerView.Adapter<HorizontalCarAdapter.CarCardViewHolder> {
    private List<Car> cars;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Car car);
        void onViewDetailsClick(Car car);
    }

    public HorizontalCarAdapter(List<Car> cars, OnItemClickListener listener) {
        this.cars = cars;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarCardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.car_card_horizontal, parent, false);
        return new CarCardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarCardViewHolder holder, int position) {
        Car car = cars.get(position);
        holder.bind(car, listener);
    }

    @Override
    public int getItemCount() {
        return cars != null ? cars.size() : 0;
    }

    public void updateData(List<Car> newCars) {
        this.cars = newCars;
        notifyDataSetChanged();
    }

    static class CarCardViewHolder extends RecyclerView.ViewHolder {
        private ImageView carImageView;
        private TextView manufacturerTextView;
        private TextView modelTextView;
        private TextView priceTextView;
        private TextView horsepowerTextView;
        private TextView fuelTypeTextView;
        private Button viewDetailsButton;

        public CarCardViewHolder(@NonNull View itemView) {
            super(itemView);
            carImageView = itemView.findViewById(R.id.carImageView);
            manufacturerTextView = itemView.findViewById(R.id.manufacturerTextView);
            modelTextView = itemView.findViewById(R.id.modelTextView);
            priceTextView = itemView.findViewById(R.id.priceTextView);
            horsepowerTextView = itemView.findViewById(R.id.horsepowerTextView);
            fuelTypeTextView = itemView.findViewById(R.id.fuelTypeTextView);
            viewDetailsButton = itemView.findViewById(R.id.viewDetailsButton);
        }

        public void bind(final Car car, final OnItemClickListener listener) {
            // Загрузка изображения с анимацией
            ImageLoader.loadImageWithTransition(itemView.getContext(), car.getImageUrl(), carImageView);

            manufacturerTextView.setText(car.getManufacturer());
            modelTextView.setText(String.format("%s %d", car.getModel(), car.getYear()));
            priceTextView.setText(String.format(Locale.getDefault(), "$%.0f", car.getPrice()));
            horsepowerTextView.setText(String.format(Locale.getDefault(), "%d HP", car.getHorsepower()));
            fuelTypeTextView.setText(car.getFuelType());

            // Установка цвета кнопки в зависимости от производителя
            setButtonColor(car.getManufacturer());

            itemView.setOnClickListener(v -> listener.onItemClick(car));
            viewDetailsButton.setOnClickListener(v -> listener.onViewDetailsClick(car));
        }

        private void setButtonColor(String manufacturer) {
            int colorRes;
            switch (manufacturer) {
                case "Toyota":
                    colorRes = R.color.toyota_red;
                    break;
                case "Volkswagen":
                    colorRes = R.color.volkswagen_blue;
                    break;
                case "BMW":
                    colorRes = R.color.bmw_blue;
                    break;
                default:
                    colorRes = R.color.dark_accent;
                    break;
            }
            viewDetailsButton.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            itemView.getContext().getColor(colorRes)
                    )
            );
        }
    }
}