package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class PantallaFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_pantalla,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        Display display = getActivity()
                .getWindowManager()
                .getDefaultDisplay();

        DisplayMetrics metrics = new DisplayMetrics();

        display.getMetrics(metrics);

        int ancho = metrics.widthPixels;
        int alto = metrics.heightPixels;

        float densidad = metrics.density;

        int dpi = metrics.densityDpi;

        float refreshRate = display.getRefreshRate();

        String info = "";

        info += "📺 RESOLUCIÓN\n";
        info += ancho + " x " + alto + "\n\n";

        info += "📏 DENSIDAD\n";
        info += densidad + "\n\n";

        info += "🎯 DPI\n";
        info += dpi + "\n\n";

        info += "⚡ REFRESH RATE\n";
        info += refreshRate + " Hz\n\n";

        textoInfo.setText(info);

        return vista;
    }
}