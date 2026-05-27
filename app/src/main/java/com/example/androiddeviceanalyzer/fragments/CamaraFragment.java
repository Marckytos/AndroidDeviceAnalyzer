package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

public class CamaraFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_camara,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        String info = "";

        try {

            CameraManager cameraManager =
                    (CameraManager) getActivity()
                            .getSystemService(Context.CAMERA_SERVICE);

            String[] cameraIds =
                    cameraManager.getCameraIdList();

            info += "📷 TOTAL CÁMARAS\n";
            info += cameraIds.length + "\n\n";

            for(String id : cameraIds){

                CameraCharacteristics characteristics =
                        cameraManager.getCameraCharacteristics(id);

                Integer lensFacing =
                        characteristics.get(
                                CameraCharacteristics.LENS_FACING
                        );

                String tipo = "";

                if(lensFacing != null){

                    if(lensFacing ==
                            CameraCharacteristics.LENS_FACING_FRONT){

                        tipo = "Frontal";

                    } else if(lensFacing ==
                            CameraCharacteristics.LENS_FACING_BACK){

                        tipo = "Trasera";

                    } else {

                        tipo = "Externa";
                    }
                }

                info += "📸 Cámara ID: " + id + "\n";
                info += "Tipo: " + tipo + "\n\n";
            }

        } catch (Exception e){
            info = "Error obteniendo cámaras";
        }

        textoInfo.setText(info);

        return vista;
    }
}