package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class BiometriaFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_biometria,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        String info = "";

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){

            FingerprintManager fingerprintManager =
                    (FingerprintManager) getActivity()
                            .getSystemService(Context.FINGERPRINT_SERVICE);

            if(fingerprintManager != null){

                if(fingerprintManager.isHardwareDetected()){

                    info += "🔐 SENSOR HUELLA\n";
                    info += "Disponible\n\n";

                    if(fingerprintManager.hasEnrolledFingerprints()){

                        info += "👆 HUELLAS REGISTRADAS\n";
                        info += "Sí\n\n";

                    } else {

                        info += "👆 HUELLAS REGISTRADAS\n";
                        info += "No\n\n";
                    }

                } else {

                    info += "❌ NO TIENE SENSOR HUELLA";
                }

            }

        } else {

            info += "Android no compatible";
        }

        textoInfo.setText(info);

        return vista;
    }
}