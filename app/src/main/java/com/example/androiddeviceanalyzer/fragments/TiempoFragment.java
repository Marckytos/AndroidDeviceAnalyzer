package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class TiempoFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_tiempo,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        long tiempo =
                SystemClock.elapsedRealtime();

        long segundos =
                tiempo / 1000;

        long minutos =
                segundos / 60;

        long horas =
                minutos / 60;

        long dias =
                horas / 24;

        horas = horas % 24;
        minutos = minutos % 60;

        String info = "";

        info += "⏱️ UPTIME SISTEMA\n\n";

        info += dias + " días\n";
        info += horas + " horas\n";
        info += minutos + " minutos\n";

        textoInfo.setText(info);

        return vista;
    }
}