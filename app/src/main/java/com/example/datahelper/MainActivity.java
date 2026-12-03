package com.example.datahelper;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends Activity {

    Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    loginactivity.class
            );

            startActivity(intent);
        });

        btnRegister.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    register.class
            );

            startActivity(intent);
        });
    }
}