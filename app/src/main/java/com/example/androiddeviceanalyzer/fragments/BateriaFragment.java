package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class BateriaFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_bateria,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        IntentFilter filtro =
                new IntentFilter(Intent.ACTION_BATTERY_CHANGED);

        Intent bateriaStatus =
                getActivity().registerReceiver(null, filtro);

        int nivel = bateriaStatus.getIntExtra(
                BatteryManager.EXTRA_LEVEL,
                -1
        );

        int temperatura = bateriaStatus.getIntExtra(
                BatteryManager.EXTRA_TEMPERATURE,
                0
        );

        String tecnologia = bateriaStatus.getStringExtra(
                BatteryManager.EXTRA_TECHNOLOGY
        );

        int estado = bateriaStatus.getIntExtra(
                BatteryManager.EXTRA_STATUS,
                -1
        );

        String estadoTexto = "";

        switch(estado){

            case BatteryManager.BATTERY_STATUS_CHARGING:
                estadoTexto = "Cargando";
                break;

            case BatteryManager.BATTERY_STATUS_FULL:
                estadoTexto = "Completa";
                break;

            case BatteryManager.BATTERY_STATUS_DISCHARGING:
                estadoTexto = "Descargando";
                break;

            default:
                estadoTexto = "Desconocido";
        }

        String info = "";

        info += "🔋 PORCENTAJE\n";
        info += nivel + "%\n\n";

        info += "🌡️ TEMPERATURA\n";
        info += (temperatura / 10.0) + " °C\n\n";

        info += "⚡ ESTADO\n";
        info += estadoTexto + "\n\n";

        info += "🧪 TECNOLOGÍA\n";
        info += tecnologia + "\n\n";

        textoInfo.setText(info);

        return vista;
    }
}