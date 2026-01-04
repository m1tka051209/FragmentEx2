package com.example.fragmentex2;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;


public class InputFragment extends Fragment implements View.OnClickListener {

    private EditText nameEditText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_input, container, false);

        nameEditText = view.findViewById(R.id.name);

        Button button1 = view.findViewById(R.id.button1);
        button1.setOnClickListener(this);

        Button button2 = view.findViewById(R.id.button2);
        button2.setOnClickListener(this);

        Button button3 = view.findViewById(R.id.button3);
        button3.setOnClickListener(this);

        Button button4 = view.findViewById(R.id.button4);
        button4.setOnClickListener(this);

        Button button5 = view.findViewById(R.id.button5);
        button5.setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View v) {
        String nameValue = nameEditText.getText().toString();
        String buttonNum = "";

        int id = v.getId();
        if (id == R.id.button1) {
            buttonNum = "1";
        } else if (id == R.id.button2) {
            buttonNum = "2";
        } else if (id == R.id.button3) {
            buttonNum = "3";
        } else if (id == R.id.button4) {
            buttonNum = "4";
        } else if (id == R.id.button5) {
            buttonNum = "5";
        }

        String message = "Hello, " + nameValue + "! Your taped button №" + buttonNum;

        MessageFragment fragment = (MessageFragment) getParentFragmentManager().findFragmentById(R.id.fragment_detail);
        if (fragment != null && fragment.isAdded()) {
            fragment.setMessage(message);
        } else {
            Intent intent = new Intent(requireActivity(), MessageActivity.class);
            intent.putExtra("value", message);
            startActivity(intent);
        }
    }
}