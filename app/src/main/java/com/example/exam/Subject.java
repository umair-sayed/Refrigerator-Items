package com.example.exam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class Subject extends AppCompatActivity {

    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject);

        intent = new Intent(this, Test.class);
    }

    public void openPython(View view) {
        intent.putExtra("Subject", 1);
        startActivity(intent);
        finish();
    }
    public void openJAVA(View view) {
        intent.putExtra("Subject", 2);
        startActivity(intent);
        finish();
    }
    public void openAndroid(View view) {
        intent.putExtra("Subject", 3);
        startActivity(intent);
        finish();
    }
}