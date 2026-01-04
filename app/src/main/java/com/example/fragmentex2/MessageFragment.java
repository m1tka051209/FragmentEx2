package com.example.fragmentex2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class MessageFragment extends Fragment {
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_message, container, false);
        return view;
    }

    public void setMessage(String item) {
        View view = getView();
        if (view != null) {
            TextView message = view.findViewById(R.id.message);
            if (message != null) {
                message.setText(item);
            }
        }
    }
}
