package com.example.androiddeviceanalyzer.fragments;

import android.app.ActivityManager;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class RamTiempoRealFragment extends Fragment {

    TextView textoInfo;

    Handler handler = new Handler();

    Runnable runnable;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_ram_tiempo_real,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        runnable = new Runnable() {
            @Override
            public void run() {

                actualizarRAM();

                handler.postDelayed(this, 1000);
            }
        };

        handler.post(runnable);

        return vista;
    }

    public void actualizarRAM(){

        ActivityManager activityManager =
                (ActivityManager) getActivity()
                        .getSystemService(Context.ACTIVITY_SERVICE);

        ActivityManager.MemoryInfo memoryInfo =
                new ActivityManager.MemoryInfo();

        activityManager.getMemoryInfo(memoryInfo);

        long total =
                memoryInfo.totalMem / (1024 * 1024);

        long libre =
                memoryInfo.availMem / (1024 * 1024);

        long usada =
                total - libre;

        String info = "";

        info += "🧠 RAM TOTAL\n";
        info += total + " MB\n\n";

        info += "⚡ RAM USADA\n";
        info += usada + " MB\n\n";

        info += "🆓 RAM LIBRE\n";
        info += libre + " MB\n\n";

        textoInfo.setText(info);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        handler.removeCallbacks(runnable);
    }
}