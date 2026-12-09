package com.example.datahelper;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Useraccount extends AppCompatActivity {

    TextView txtUserId;
    TextView txtFirstName;
    TextView txtLastName;
    TextView txtUsername;
    TextView txtPhone;

    Button btnLogout ;
    Button btnback;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_useraccount);

        txtUserId = findViewById(R.id.txtUserid);
        txtFirstName = findViewById(R.id.txtFristName);
        txtLastName = findViewById(R.id.txtLasttName);
        txtUsername = findViewById(R.id.txtUsername);
        txtPhone = findViewById(R.id.txtPhone);

        btnLogout = findViewById(R.id.btnLogout);
        btnback = findViewById(R.id.btnback);

        // Receive information from LoginActivity
        Intent intent = getIntent();

        int userid = intent.getIntExtra("userid", -1);

        String firstname =
                intent.getStringExtra("firstname");

        String lastname =
                intent.getStringExtra("lastname");

        String username =
                intent.getStringExtra("username");

        String phone =
                intent.getStringExtra("phone");

        // Display user information
        txtUserId.setText("User ID: " + userid);

        txtFirstName.setText("First Name: " + firstname);

        txtLastName.setText("Last Name: " + lastname);

        txtUsername.setText("Username: " + username);

        txtPhone.setText("Phone Number: " + phone);
        //back
        btnback.setOnClickListener(v -> {
            Intent intent1 = new Intent(Useraccount.this, loginactivity.class);
            startActivity(intent1);
            finish();
        });

        // Logout
        btnLogout.setOnClickListener(v -> {

            Intent logoutIntent = new Intent(
                    Useraccount .this,
                    MainActivity.class
            );

            logoutIntent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );


            startActivity(logoutIntent);

            finish();
        });
    }
}