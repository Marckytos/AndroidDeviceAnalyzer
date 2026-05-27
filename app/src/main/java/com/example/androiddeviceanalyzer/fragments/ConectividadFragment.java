package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class ConectividadFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_conectividad,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        String info = "";

        BluetoothAdapter bluetoothAdapter =
                BluetoothAdapter.getDefaultAdapter();

        if(bluetoothAdapter != null){

            info += "🔵 BLUETOOTH\n";

            if(bluetoothAdapter.isEnabled()){

                info += "Activado\n\n";

            } else {

                info += "Desactivado\n\n";
            }

        } else {

            info += "❌ Bluetooth no disponible\n\n";
        }

        NfcAdapter nfcAdapter =
                NfcAdapter.getDefaultAdapter(getActivity());

        if(nfcAdapter != null){

            info += "📡 NFC\n";
            info += "Disponible\n\n";

        } else {

            info += "❌ NFC no disponible\n\n";
        }

        textoInfo.setText(info);

        return vista;
    }
}