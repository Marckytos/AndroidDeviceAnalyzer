package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.lang.reflect.Method;

import com.example.androiddeviceanalyzer.R;

public class SistemaFragment extends Fragment {
    public String obtenerCapaPersonalizacion() {

        String fabricante = Build.MANUFACTURER.toLowerCase();

        if(fabricante.contains("xiaomi")) {

            try {

                Class<?> systemProperties =
                        Class.forName("android.os.SystemProperties");

                Method get = systemProperties.getMethod(
                        "get",
                        String.class
                );

                String version = (String) get.invoke(
                        null,
                        "ro.mi.os.version.name"
                );

                if(version != null && !version.isEmpty()) {
                    return "HyperOS " + version;
                }

                return "MIUI";

            } catch (Exception e) {
                return "HyperOS / MIUI";
            }
        }

        if(fabricante.contains("samsung")) {
            return "One UI";
        }

        if(fabricante.contains("oneplus")) {
            return "OxygenOS";
        }

        if(fabricante.contains("oppo")) {
            return "ColorOS";
        }

        if(fabricante.contains("huawei")) {
            return "EMUI";
        }

        if(fabricante.contains("nothing")) {
            return "Nothing OS";
        }

        if(fabricante.contains("google")) {
            return "Pixel UI";
        }

        return "Android Stock";
    }

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_sistema,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        String info = "";

        info += "📱 FABRICANTE\n";
        info += Build.MANUFACTURER + "\n\n";

        info += "📱 MARCA\n";
        info += Build.BRAND + "\n\n";

        info += "📱 MODELO\n";
        info += Build.MODEL + "\n\n";

        info += "📱 DISPOSITIVO\n";
        info += Build.DEVICE + "\n\n";

        info += "🤖 ANDROID\n";
        info += Build.VERSION.RELEASE + "\n\n";

        info += "⚙️ API\n";
        info += Build.VERSION.SDK_INT + "\n\n";

        info += "🧠 HARDWARE\n";
        info += Build.HARDWARE + "\n\n";

        info += "🎨 CAPA PERSONALIZACIÓN\n";
        info += obtenerCapaPersonalizacion() + "\n\n";

        textoInfo.setText(info);

        return vista;
    }
}