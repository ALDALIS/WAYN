package com.aldalis.wayn;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName;
    private TextView tvProfileEmail;
    private TextView tvProfileRegion;

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvProfileRegion = findViewById(R.id.tvProfileRegion);

        TextView btnLogout = findViewById(R.id.btnLogout);
        TextView btnBackHome = findViewById(R.id.btnBackHome);

        loadUserData();

        btnLogout.setOnClickListener(v -> logout());

        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );
            startActivity(intent);
            finish();
        });
    }

    private void loadUserData() {

        FirebaseUser currentUser = auth.getCurrentUser();

        if (currentUser == null) {
            openLogin();
            return;
        }

        tvProfileEmail.setText(currentUser.getEmail());
        tvProfileName.setText("جاري تحميل الاسم...");
        tvProfileRegion.setText("جاري تحميل المنطقة...");

        db.collection("users")
                .document(currentUser.getUid())
                .get()
                .addOnSuccessListener(document -> {

                    if (document.exists()) {
                        String name = document.getString("name");
                        String region = document.getString("region");

                        tvProfileName.setText(
                                name != null ? name : "غير متوفر"
                        );

                        tvProfileRegion.setText(
                                region != null ? region : "غير محددة"
                        );

                    } else {
                        tvProfileName.setText("غير متوفر");
                        tvProfileRegion.setText("غير محددة");
                    }
                })
                .addOnFailureListener(e -> {
                    tvProfileName.setText("تعذر تحميل البيانات");
                    tvProfileRegion.setText("تعذر تحميل البيانات");

                    Toast.makeText(this,
                            "تعذر الاتصال بقاعدة البيانات",
                            Toast.LENGTH_SHORT).show();
                });
    }

    private void logout() {

        auth.signOut();

        Toast.makeText(this,
                "تم تسجيل الخروج",
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }

    private void openLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );
        startActivity(intent);
        finish();
    }
}
