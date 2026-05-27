package com.example.androiddeviceanalyzer.fragments;

import android.app.ActivityManager;
import android.app.Fragment;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.os.Bundle;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class GpuFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_gpu,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        ActivityManager activityManager =
                (ActivityManager) getActivity()
                        .getSystemService(Context.ACTIVITY_SERVICE);

        ConfigurationInfo configurationInfo =
                activityManager.getDeviceConfigurationInfo();

        String info = "";

        info += "🎮 GPU INFO\n\n";

        info += "📱 DEVICE\n";
        info += Build.DEVICE + "\n\n";

        info += "🏭 HARDWARE\n";
        info += Build.HARDWARE + "\n\n";

        info += "⚡ OPENGL ES\n";
        info += configurationInfo.getGlEsVersion();

        textoInfo.setText(info);

        return vista;
    }
}