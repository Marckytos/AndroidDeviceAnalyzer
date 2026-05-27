package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

import java.util.List;

public class SensoresFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_sensores,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        SensorManager sensorManager =
                (SensorManager) getActivity()
                        .getSystemService(Context.SENSOR_SERVICE);

        List<Sensor> sensores =
                sensorManager.getSensorList(Sensor.TYPE_ALL);

        String info = "";

        for(Sensor sensor : sensores){

            info += "📌 " + sensor.getName() + "\n";

            info += "Tipo: " +
                    sensor.getStringType() + "\n\n";
        }

        textoInfo.setText(info);

        return vista;
    }
}