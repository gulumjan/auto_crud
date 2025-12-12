package com.example.autocrud.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.autocrud.R;
import com.example.autocrud.model.Car;
import com.example.autocrud.utils.ImageLoader;
import java.util.List;
import java.util.Locale;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {
    private List<Car> cars;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Car car);
        void onItemLongClick(Car car);
        void onFavoriteClick(Car car);
    }

    public CarAdapter(List<Car> cars, OnItemClickListener listener) {
        this.cars = cars;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.car_item, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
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

    static class CarViewHolder extends RecyclerView.ViewHolder {
        private ImageView carImageSmall;
        private TextView manufacturerTextView;
        private TextView modelTextView;
        private TextView yearTextView;
        private TextView colorTextView;
        private TextView priceTextView;
        private ImageView favoriteIcon;

        public CarViewHolder(@NonNull View itemView) {
            super(itemView);
            carImageSmall = itemView.findViewById(R.id.carImageSmall);
            manufacturerTextView = itemView.findViewById(R.id.manufacturerTextView);
            modelTextView = itemView.findViewById(R.id.modelTextView);
            yearTextView = itemView.findViewById(R.id.yearTextView);
            colorTextView = itemView.findViewById(R.id.colorTextView);
            priceTextView = itemView.findViewById(R.id.priceTextView);
            favoriteIcon = itemView.findViewById(R.id.favoriteIcon);
        }

        public void bind(final Car car, final OnItemClickListener listener) {
            // Загрузка изображения
            ImageLoader.loadImage(itemView.getContext(), car.getImageUrl(), carImageSmall);

            manufacturerTextView.setText(car.getManufacturer());
            modelTextView.setText(String.format("%s %d", car.getModel(), car.getYear()));
            yearTextView.setText(String.valueOf(car.getYear()));
            colorTextView.setText(car.getColor());
            priceTextView.setText(String.format(Locale.getDefault(), "$%.0f", car.getPrice()));

            // Установка иконки избранного
            updateFavoriteIcon(car);

            itemView.setOnClickListener(v -> listener.onItemClick(car));
            itemView.setOnLongClickListener(v -> {
                listener.onItemLongClick(car);
                return true;
            });

            favoriteIcon.setOnClickListener(v -> {
                car.setFavorite(!car.isFavorite());
                updateFavoriteIcon(car);
                listener.onFavoriteClick(car);
            });
        }

        private void updateFavoriteIcon(Car car) {
            if (car.isFavorite()) {
                favoriteIcon.setImageResource(R.drawable.ic_favorite);
                favoriteIcon.setColorFilter(itemView.getContext().getColor(R.color.error_red));
            } else {
                favoriteIcon.setImageResource(R.drawable.ic_favorite_border);
                favoriteIcon.setColorFilter(itemView.getContext().getColor(R.color.dark_text_secondary));
            }
        }
    }
}