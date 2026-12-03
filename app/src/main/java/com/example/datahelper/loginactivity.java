package com.example.datahelper;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.database.Cursor;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class loginactivity extends Activity {

    EditText edtUsername, edtPassword;
    Button btnLogin;

    databasehelper databasehelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_loginactivity);

        databasehelper = new databasehelper(this);

        edtUsername =
                findViewById(R.id.edtUsername);

        edtPassword =
                findViewById(R.id.edtPassword);

        btnLogin =
                findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username =
                    edtUsername.getText().toString().trim();

            String password =
                    edtPassword.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(this,
                        "Please enter username and password",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            Cursor cursor =
                    databasehelper.loginUser(username, password);

            if (cursor != null) {

                // Get information of the logged-in user
                int userid = cursor.getInt(
                        cursor.getColumnIndexOrThrow("userid"));

                String firstname = cursor.getString(
                        cursor.getColumnIndexOrThrow("firstname"));

                String lastname = cursor.getString(
                        cursor.getColumnIndexOrThrow("lastname"));

                String phone = cursor.getString(
                        cursor.getColumnIndexOrThrow("phone"));

                cursor.close();

                Toast.makeText(this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT).show();

                // Open user account page
                Intent intent = new Intent(
                        loginactivity.this,
                        Useraccount.class);

                intent.putExtra("userid", userid);
                intent.putExtra("firstname", firstname);
                intent.putExtra("lastname", lastname);
                intent.putExtra("username", username);
                intent.putExtra("phone", phone);

                startActivity(intent);

                finish();

            } else {

                Toast.makeText(this,
                        "Invalid username or password!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}