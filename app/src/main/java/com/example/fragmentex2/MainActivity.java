package com.example.fragmentex2;

import android.os.Bundle;

import androidx.fragment.app.FragmentActivity;

public class MainActivity extends FragmentActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        MessageFragment fragment = (MessageFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_detail);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String value = extras.getString("value");
            if (value != null && fragment != null && fragment.isAdded()) {
                fragment.setMessage(value);
            }
        }
    }
}