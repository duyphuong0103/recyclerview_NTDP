package com.example.recyclerview;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {

    private Context context_2331;
    private List<Food> foodList_2331;

    public FoodAdapter(Context context, List<Food> foodList) {
        this.context_2331 = context;
        this.foodList_2331 = foodList;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context_2331).inflate(R.layout.item_food, parent, false);
        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {
        Food food = foodList_2331.get(position);

        holder.tvEmoji.setText(food.getEmoji());
        holder.tvName.setText(food.getName());
        holder.tvDescription.setText(food.getDescription());
        holder.tvPrice.setText(food.getPrice());

        // Set màu nền cho emoji
        holder.tvEmoji.setBackgroundColor(Color.parseColor(food.getBackgroundColor()));

        // Click listener
        holder.cardView.setOnClickListener(v -> {
            Toast.makeText(context_2331, "Đã chọn: " + food.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return foodList_2331.size();
    }

    public static class FoodViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvEmoji, tvName, tvDescription, tvPrice;

        public FoodViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            tvEmoji = itemView.findViewById(R.id.tvEmoji);
            tvName = itemView.findViewById(R.id.tvName);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvPrice = itemView.findViewById(R.id.tvPrice);
        }
    }
}
