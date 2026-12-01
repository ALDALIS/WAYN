
package com.aldalis.wayn;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView btnAccount = findViewById(R.id.btnAccount);

        btnAccount.setOnClickListener(v -> {
            if (com.google.firebase.auth.FirebaseAuth
                    .getInstance().getCurrentUser() != null) {

                startActivity(new Intent(
                        MainActivity.this,
                        ProfileActivity.class
                ));

            } else {
                startActivity(new Intent(
                        MainActivity.this,
                        LoginActivity.class
                ));
            }
        });

        LinearLayout btnPackages = findViewById(R.id.btnPackages);
        btnPackages.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PackagesActivity.class);
            startActivity(intent);
        });

        LinearLayout btnWater = findViewById(R.id.btnWater);
        btnWater.setOnClickListener(v -> showWaterOptions());

        setupService(R.id.btnGas, "الغاز");
        setupService(R.id.btnTakiya, "التكايا");
        setupService(R.id.btnCharging, "نقاط الشحن");
    }

    private void showWaterOptions() {
        android.view.View dialogView = getLayoutInflater()
                .inflate(R.layout.dialog_water_options, null);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .create();

        TextView btnDrinkingWater =
                dialogView.findViewById(R.id.btnDrinkingWater);

        TextView btnSaltyWater =
                dialogView.findViewById(R.id.btnSaltyWater);

        TextView btnCancelWater =
                dialogView.findViewById(R.id.btnCancelWater);

        btnDrinkingWater.setOnClickListener(v -> {
            dialog.dismiss();
            openService("مياه شرب");
        });

        btnSaltyWater.setOnClickListener(v -> {
            dialog.dismiss();
            openService("مياه مالحة");
        });

        btnCancelWater.setOnClickListener(v -> dialog.dismiss());

        dialog.show();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(
                    android.R.color.transparent
            );
        }
    }

    private void setupService(int viewId, String serviceName) {
        LinearLayout button = findViewById(viewId);
        button.setOnClickListener(v -> openService(serviceName));
    }

    private void openService(String serviceName) {
        Intent intent = new Intent(MainActivity.this, ServiceListActivity.class);
        intent.putExtra("service_name", serviceName);
        startActivity(intent);
    }
}
