
package com.aldalis.wayn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PackagesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_packages);

        // زر الرجوع
        TextView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // أنواع المساعدات
        setupCategory(R.id.categoryFood, "طرود غذائية");
        setupCategory(R.id.categoryClothes, "ملابس");
        setupCategory(R.id.categoryMattresses, "فرشات ومخدات");
        setupCategory(R.id.categoryBlankets, "حرامات وبطانيات");
        setupCategory(R.id.categoryTents, "شوادر");
        setupCategory(R.id.categoryHealth, "طرود صحية");
        setupCategory(R.id.categoryWomen, "مستلزمات نسائية");
        setupCategory(R.id.categoryChildren, "مستلزمات أطفال");
    }

    private void setupCategory(int viewId, String serviceName) {
        View category = findViewById(viewId);

        category.setOnClickListener(v -> {
            Intent intent = new Intent(
                    PackagesActivity.this,
                    ServiceListActivity.class
            );

            intent.putExtra("service_name", serviceName);
            startActivity(intent);
        });
    }
}
