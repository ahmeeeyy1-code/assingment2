package com.example.sharedapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ProfileFragment extends Fragment {

    TextView nameTxt, emailTxt;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        nameTxt = view.findViewById(R.id.nameTxt);
        emailTxt = view.findViewById(R.id.emailTxt);

        SharedPreferences sp = getActivity().getSharedPreferences("mydata", Context.MODE_PRIVATE);

        String n = sp.getString("username", "No Name Saved");
        String e = sp.getString("useremail", "No Email Saved");

        nameTxt.setText("Name: " + n);
        emailTxt.setText("Email: " + e);

        return view;
    }
}
