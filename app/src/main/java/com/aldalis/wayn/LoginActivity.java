package com.aldalis.wayn;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private TextView btnLogin, tvCreateAccount, tvForgotPassword;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        auth = FirebaseAuth.getInstance();

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        tvCreateAccount = findViewById(R.id.tvCreateAccount);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        // الانتقال إلى إنشاء حساب
        tvCreateAccount.setOnClickListener(v -> {
            startActivity(new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            ));
        });

        // تسجيل الدخول
        btnLogin.setOnClickListener(v -> loginUser());

        // استعادة كلمة المرور
        tvForgotPassword.setOnClickListener(v -> resetPassword());
    }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (TextUtils.isEmpty(email) ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("أدخل بريدًا إلكترونيًا صحيحًا");
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("أدخل كلمة المرور");
            etPassword.requestFocus();
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("جاري تسجيل الدخول...");

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        Toast.makeText(this,
                                "تم تسجيل الدخول بنجاح",
                                Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(
                                LoginActivity.this,
                                MainActivity.class
                        );

                        intent.setFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK |
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );

                        startActivity(intent);
                        finish();

                    } else {

                        btnLogin.setEnabled(true);
                        btnLogin.setText("تسجيل الدخول");

                        String error = task.getException() != null
                                ? task.getException().getLocalizedMessage()
                                : "تعذر تسجيل الدخول";

                        Toast.makeText(this,
                                error,
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void resetPassword() {

        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(email) ||
                !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("أدخل بريدك الإلكتروني أولاً");
            etEmail.requestFocus();
            return;
        }

        tvForgotPassword.setEnabled(false);

        auth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {

                    tvForgotPassword.setEnabled(true);

                    if (task.isSuccessful()) {
                        Toast.makeText(this,
                                "تم إرسال رابط استعادة كلمة المرور إلى بريدك",
                                Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this,
                                "تعذر إرسال رابط الاستعادة",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
