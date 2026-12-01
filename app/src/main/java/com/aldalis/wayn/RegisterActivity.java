package com.aldalis.wayn;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etRegisterEmail;
    private EditText etRegisterPassword;
    private EditText etConfirmPassword;

    private AutoCompleteTextView etRegisterRegion;

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    private TextView btnCreateAccount;

    private final String[] regions = {
            "غزة",
            "الوسطى",
            "رفح",
            "النصيرات",
            "خان يونس",
            "المغازي"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        etFullName = findViewById(R.id.etFullName);
        etRegisterEmail = findViewById(R.id.etRegisterEmail);
        etRegisterPassword = findViewById(R.id.etRegisterPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etRegisterRegion = findViewById(R.id.etRegisterRegion);

        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        setupRegions();

        btnCreateAccount.setOnClickListener(v -> createAccount());

        TextView tvGoToLogin = findViewById(R.id.tvGoToLogin);

        tvGoToLogin.setOnClickListener(v -> finish());
    }

    private void setupRegions() {

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                regions
        );

        etRegisterRegion.setAdapter(adapter);

        etRegisterRegion.setOnClickListener(
                v -> etRegisterRegion.showDropDown()
        );

        etRegisterRegion.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                etRegisterRegion.showDropDown();
            }
        });
    }

    private void createAccount() {

        String name = etFullName.getText().toString().trim();
        String email = etRegisterEmail.getText().toString().trim();
        String password = etRegisterPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();
        String region = etRegisterRegion.getText().toString().trim();

        // التحقق من الاسم
        if (TextUtils.isEmpty(name)) {
            etFullName.setError("أدخل الاسم الكامل");
            etFullName.requestFocus();
            return;
        }

        // التحقق من البريد الإلكتروني
        if (TextUtils.isEmpty(email)
                || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            etRegisterEmail.setError("أدخل بريدًا إلكترونيًا صحيحًا");
            etRegisterEmail.requestFocus();
            return;
        }

        // التحقق من كلمة المرور
        if (password.length() < 6) {
            etRegisterPassword.setError(
                    "كلمة المرور يجب أن تكون 6 أحرف على الأقل"
            );
            etRegisterPassword.requestFocus();
            return;
        }

        // تأكيد كلمة المرور
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("كلمتا المرور غير متطابقتين");
            etConfirmPassword.requestFocus();
            return;
        }

        // التحقق من المنطقة
        boolean validRegion = false;

        for (String item : regions) {
            if (item.equals(region)) {
                validRegion = true;
                break;
            }
        }

        if (!validRegion) {
            etRegisterRegion.setError("اختر منطقتك من القائمة");
            etRegisterRegion.requestFocus();
            return;
        }

        btnCreateAccount.setEnabled(false);
        btnCreateAccount.setText("جاري إنشاء الحساب...");

        FirebaseUser currentUser = auth.getCurrentUser();

        // إذا كان الحساب السابق ما زال مسجل الدخول
        if (currentUser != null
                && email.equalsIgnoreCase(currentUser.getEmail())) {

            saveUserData(
                    currentUser.getUid(),
                    name,
                    email,
                    region
            );

            return;
        }

        // إنشاء حساب جديد
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        FirebaseUser newUser = auth.getCurrentUser();

                        if (newUser != null) {

                            saveUserData(
                                    newUser.getUid(),
                                    name,
                                    email,
                                    region
                            );

                        } else {
                            showError("تعذر الحصول على بيانات الحساب");
                        }

                    } else {

                        String message = task.getException() != null
                                ? task.getException().getLocalizedMessage()
                                : "تعذر إنشاء الحساب";

                        showError(message);
                    }
                });
    }

    private void saveUserData(
            String uid,
            String name,
            String email,
            String region
    ) {

        Map<String, Object> user = new HashMap<>();

        user.put("uid", uid);
        user.put("name", name);
        user.put("email", email);
        user.put("region", region);
        user.put("createdAt", FieldValue.serverTimestamp());

        db.collection("users")
                .document(uid)
                .set(user)
                .addOnSuccessListener(unused -> {

                    Toast.makeText(
                            this,
                            "تم حفظ بيانات حسابك بنجاح",
                            Toast.LENGTH_SHORT
                    ).show();

                    Intent intent = new Intent(
                            RegisterActivity.this,
                            MainActivity.class
                    );

                    intent.setFlags(
                            Intent.FLAG_ACTIVITY_NEW_TASK
                                    | Intent.FLAG_ACTIVITY_CLEAR_TASK
                    );

                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> {

                    showError(
                            "تعذر حفظ البيانات: "
                                    + e.getLocalizedMessage()
                    );
                });
    }

    private void showError(String message) {

        btnCreateAccount.setEnabled(true);
        btnCreateAccount.setText("إنشاء الحساب");

        Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
        ).show();
    }
}
