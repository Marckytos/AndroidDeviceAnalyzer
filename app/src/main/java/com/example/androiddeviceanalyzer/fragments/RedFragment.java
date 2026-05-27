package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class RedFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_red,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        WifiManager wifiManager =
                (WifiManager) getActivity()
                        .getApplicationContext()
                        .getSystemService(Context.WIFI_SERVICE);

        WifiInfo wifiInfo = wifiManager.getConnectionInfo();

        String nombreWifi = wifiInfo.getSSID();

        String ip = Formatter.formatIpAddress(
                wifiInfo.getIpAddress()
        );

        String info = "";

        info += "📶 RED WIFI\n";
        info += nombreWifi + "\n\n";

        info += "🌐 DIRECCIÓN IP\n";
        info += ip + "\n\n";

        textoInfo.setText(info);

        return vista;
    }
}