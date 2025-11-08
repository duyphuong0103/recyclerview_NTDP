package com.example.recyclerview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView_2331;
    private FoodAdapter foodAdapter_2331;
    private List<Food> foodList_2331;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
    }

    private void initViews() {
        recyclerView_2331 = findViewById(R.id.recyclerViewFood);
    }

    private void setupRecyclerView() {
        foodList_2331 = getFoodList();
        foodAdapter_2331 = new FoodAdapter(this, foodList_2331);

        recyclerView_2331.setLayoutManager(new LinearLayoutManager(this));
        recyclerView_2331.setAdapter(foodAdapter_2331);
        recyclerView_2331.setHasFixedSize(true);
    }

    private List<Food> getFoodList() {
        List<Food> list = new ArrayList<>();

        list.add(new Food("Phở Bò", "Món phở truyền thống Việt Nam với nước dùng đậm đà, thịt bò mềm", "50.000 đ", "🍜", "#FFE5E5"));
        list.add(new Food("Bánh Mì", "Bánh mì giòn tan với nhân thịt, pate và rau củ tươi ngon", "25.000 đ", "🥖", "#FFF8DC"));
        list.add(new Food("Cơm Tấm", "Cơm tấm sườn nướng, bì, chả với trứng ốp la", "40.000 đ", "🍚", "#FFF3E0"));
        list.add(new Food("Bò Kho", "Bò kho nước dừa thơm phức, ăn kèm bánh mì hoặc phở", "55.000 đ", "🍲", "#FCE4EC"));
        list.add(new Food("Cà Phê Sữa", "Cà phê phin truyền thống với sữa đặc ngọt ngào", "20.000 đ", "☕", "#D7CCC8"));
        list.add(new Food("Mì Quảng", "Mì Quảng đặc sản với tôm, thịt, trứng và rau thơm", "45.000 đ", "🍜", "#FFCCBC"));
        return list;
    }
}