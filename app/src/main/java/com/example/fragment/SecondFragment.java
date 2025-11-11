package com.example.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_second, container, false);

        Button btnToFirst = view.findViewById(R.id.btnToFirst);
        Button btnToSecond = view.findViewById(R.id.btnToSecond);

        btnToSecond.setOnClickListener(v ->
                Toast.makeText(getActivity(), "Ya estás en el Segundo Fragmento", Toast.LENGTH_SHORT).show()
        );

        btnToFirst.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).loadFragment(new FirstFragment());
            }
        });

        return view;
    }
}
