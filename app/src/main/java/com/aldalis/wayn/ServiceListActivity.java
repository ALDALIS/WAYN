
package com.aldalis.wayn;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ServiceListActivity extends AppCompatActivity {

    private AutoCompleteTextView etSearchArea;
    private LinearLayout locationsContainer;
    private FirebaseFirestore db;

    private String selectedRegion = "";
    private String serviceName = "";

    private ListenerRegistration currentRequest;
    private int requestNumber = 0;

    private final String[] regions = {
            "غزة", "الوسطى", "رفح",
            "النصيرات", "خان يونس", "المغازي"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_list);

        db = FirebaseFirestore.getInstance();

        etSearchArea = findViewById(R.id.etSearchArea);
        locationsContainer = findViewById(R.id.locationsContainer);

        serviceName = getIntent().getStringExtra("service_name");

        TextView title = findViewById(R.id.headerServiceTitle);
        TextView btnBack = findViewById(R.id.btnBack);

        if (serviceName == null || serviceName.trim().isEmpty()) {
            serviceName = "الخدمات";
        }

        title.setText(serviceName);
        btnBack.setOnClickListener(v -> finish());

        setupRegions();
        showMessage("اختر منطقتك لعرض المواقع المسجلة لهذه الخدمة");
    }

    private void setupRegions() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_region,
                R.id.tvRegionName,
                regions
        );

        etSearchArea.setAdapter(adapter);
        etSearchArea.setDropDownBackgroundDrawable(
                getDrawable(R.drawable.bg_region_dropdown)
        );

        etSearchArea.setOnClickListener(v -> etSearchArea.showDropDown());

        etSearchArea.setOnFocusChangeListener((v, focused) -> {
            if (focused) etSearchArea.showDropDown();
        });

        etSearchArea.setOnItemClickListener((parent, view, position, id) -> {
            selectedRegion = adapter.getItem(position);
            loadLocations();
        });
    }

    private void loadLocations() {
        if (selectedRegion.isEmpty()) return;

        int thisRequest = ++requestNumber;

        if (currentRequest != null) {
            currentRequest.remove();
            currentRequest = null;
        }

        showMessage("جاري تحميل المواقع...");

        db.collection("services")
                .whereEqualTo("serviceName", serviceName)
                .whereEqualTo("region", selectedRegion)
                .get()
                .addOnSuccessListener(snapshot -> {

                    if (isFinishing() || thisRequest != requestNumber) return;

                    locationsContainer.removeAllViews();

                    if (snapshot.isEmpty()) {
                        showMessage("لا توجد مواقع مسجلة لهذه الخدمة في " + selectedRegion);
                        return;
                    }

                    for (DocumentSnapshot document : snapshot.getDocuments()) {
                        addLocationCard(document);
                    }
                })
                .addOnFailureListener(error -> {

                    if (isFinishing() || thisRequest != requestNumber) return;

                    showMessage("تعذر تحميل المواقع. حاول مرة أخرى.");

                    Toast.makeText(
                            this,
                            "خطأ: " + error.getLocalizedMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
    }

    private void addLocationCard(DocumentSnapshot document) {

        String locationName = getValue(document, "locationName", "موقع بدون اسم");
        String address = getValue(document, "address", "العنوان غير متوفر");
        String availability = getValue(document, "availability", "غير مؤكد");
        String source = getValue(document, "source", "المصدر غير محدد");

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(16), dp(18), dp(16));
        card.setBackgroundResource(R.drawable.bg_wayn_surface);
        card.setElevation(dp(3));

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );

        cardParams.bottomMargin = dp(14);
        card.setLayoutParams(cardParams);

        card.addView(createText(locationName, 17, "#25364D", true));
        card.addView(createText("📍 " + address, 14, "#777777", false));
        card.addView(createText("حالة التوفر: " + availability, 14, "#25364D", true));
        card.addView(createText("المصدر: " + source, 12, "#897D76", false));
        card.addView(createText(
                "آخر تحديث: " + getLastUpdated(document),
                12, "#897D76", false
        ));

        locationsContainer.addView(card);
    }

    private String getValue(DocumentSnapshot document, String field, String fallback) {
        String value = document.getString(field);
        return value == null || value.trim().isEmpty() ? fallback : value;
    }

    private String getLastUpdated(DocumentSnapshot document) {
        Object value = document.get("lastUpdated");

        if (value instanceof com.google.firebase.Timestamp) {
            Date date = ((com.google.firebase.Timestamp) value).toDate();

            SimpleDateFormat format = new SimpleDateFormat(
                    "yyyy/MM/dd - hh:mm a",
                    Locale.getDefault()
            );

            return format.format(date);
        }

        return "غير محدد";
    }

    private TextView createText(
            String value,
            int size,
            String color,
            boolean bold
    ) {
        TextView textView = new TextView(this);

        textView.setText(value);
        textView.setTextSize(size);
        textView.setTextColor(android.graphics.Color.parseColor(color));
        textView.setGravity(Gravity.RIGHT);
        textView.setTextDirection(View.TEXT_DIRECTION_RTL);

        if (bold) {
            textView.setTypeface(null, android.graphics.Typeface.BOLD);
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );

        params.bottomMargin = dp(9);
        textView.setLayoutParams(params);

        return textView;
    }

    private void showMessage(String message) {
        locationsContainer.removeAllViews();

        TextView emptyView = createText(
                message, 15, "#897D76", false
        );

        emptyView.setGravity(Gravity.CENTER);
        emptyView.setPadding(dp(15), dp(35), dp(15), dp(35));

        locationsContainer.addView(emptyView);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onDestroy() {
        requestNumber++;

        if (currentRequest != null) {
            currentRequest.remove();
            currentRequest = null;
        }

        super.onDestroy();
    }
}
