package com.example.exam;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import com.example.exam.R;
import com.example.exam.Subject;


public class MainActivity extends AppCompatActivity {
    EditText Login;
    Button LoginButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Login=(EditText) findViewById(R.id.Login);

        LoginButton=(Button) findViewById(R.id.LoginButton);

        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSubjects();
                String username=Login.getText().toString();


                if(username.equals(""))
                {
                    Toast.makeText(MainActivity.this, "Plz Enter Your Name", Toast.LENGTH_SHORT).show();


                } else
                {
                    Toast.makeText(MainActivity.this, "Welcome "+username+"", Toast.LENGTH_SHORT).show();
                    Intent intent= new Intent(getApplicationContext(), Subject.class);
                    startActivity(intent);
                }

            }
        });
    }

    private void openSubjects() {
    }
}