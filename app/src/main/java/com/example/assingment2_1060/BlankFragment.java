package com.example.sharedapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SettingsFragment extends Fragment {

    EditText nameBox, emailBox;
    Button saveBtn, showBtn, resetBtn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        nameBox = view.findViewById(R.id.nameBox);
        emailBox = view.findViewById(R.id.emailBox);
        saveBtn = view.findViewById(R.id.saveBtn);
        showBtn = view.findViewById(R.id.showBtn);
        resetBtn = view.findViewById(R.id.resetBtn);

        // save data
        saveBtn.setOnClickListener(v -> {
            String name = nameBox.getText().toString();
            String email = emailBox.getText().toString();

            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(getActivity(), "Please enter all data", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences sp = getActivity().getSharedPreferences("mydata", Context.MODE_PRIVATE);
            SharedPreferences.Editor ed = sp.edit();
            ed.putString("username", name);
            ed.putString("useremail", email);
            ed.apply();

            Toast.makeText(getActivity(), "Saved Successfully!", Toast.LENGTH_SHORT).show();
        });


        showBtn.setOnClickListener(v -> {
            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.mainContainer, new ProfileFragment());
            ft.commit();
        });


        resetBtn.setOnClickListener(v -> {
            SharedPreferences sp = getActivity().getSharedPreferences("mydata", Context.MODE_PRIVATE);
            sp.edit().clear().apply();
            Toast.makeText(getActivity(), "Preferences Cleared", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
