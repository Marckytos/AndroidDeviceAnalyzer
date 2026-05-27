package com.example.androiddeviceanalyzer.fragments;

import android.app.ActivityManager;
import android.app.Fragment;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class HardwareFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_hardware,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        ActivityManager activityManager =
                (ActivityManager) getActivity()
                        .getSystemService(Context.ACTIVITY_SERVICE);

        ActivityManager.MemoryInfo memoryInfo =
                new ActivityManager.MemoryInfo();

        activityManager.getMemoryInfo(memoryInfo);

        long ramTotal = memoryInfo.totalMem / (1024 * 1024);
        long ramLibre = memoryInfo.availMem / (1024 * 1024);

        int nucleos = Runtime.getRuntime().availableProcessors();

        String info = "";

        info += "🧠 RAM TOTAL\n";
        info += ramTotal + " MB\n\n";

        info += "⚡ RAM LIBRE\n";
        info += ramLibre + " MB\n\n";

        info += "⚙️ NÚCLEOS CPU\n";
        info += nucleos + "\n\n";

        info += "📦 ARQUITECTURA\n";

        if (Build.SUPPORTED_ABIS.length > 0) {
            info += Build.SUPPORTED_ABIS[0];
        }

        textoInfo.setText(info);

        return vista;
    }
}