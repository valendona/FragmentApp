package com.example.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_first, container, false);

        int idBtnToFirst = getResources().getIdentifier("btnToFirstFirst", "id", getActivity().getPackageName());
        int idBtnToSecond = getResources().getIdentifier("btnToSecondFirst", "id", getActivity().getPackageName());

        Button btnToFirst = idBtnToFirst != 0 ? view.findViewById(idBtnToFirst) : null;
        Button btnToSecond = idBtnToSecond != 0 ? view.findViewById(idBtnToSecond) : null;

        if (btnToFirst != null) btnToFirst.setOnClickListener(v -> Toast.makeText(getActivity(), "Ya estás en el Primer Fragmento", Toast.LENGTH_SHORT).show());

        if (btnToSecond != null) btnToSecond.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).loadFragment(new SecondFragment());
            }
        });

        return view;
    }
}
