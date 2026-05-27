package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

import java.io.File;

public class AlmacenamientoFragment extends Fragment {

    TextView textoInfo;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_almacenamiento,
                container,
                false
        );

        textoInfo = vista.findViewById(R.id.textoInfo);

        File path = Environment.getDataDirectory();

        StatFs stat = new StatFs(path.getPath());

        long blockSize = stat.getBlockSizeLong();

        long totalBlocks = stat.getBlockCountLong();

        long availableBlocks = stat.getAvailableBlocksLong();

        long totalStorage =
                (totalBlocks * blockSize) / (1024 * 1024 * 1024);

        long freeStorage =
                (availableBlocks * blockSize) / (1024 * 1024 * 1024);

        long usedStorage =
                totalStorage - freeStorage;

        String info = "";

        info += "💾 ALMACENAMIENTO TOTAL\n";
        info += totalStorage + " GB\n\n";

        info += "📂 ALMACENAMIENTO USADO\n";
        info += usedStorage + " GB\n\n";

        info += "🆓 ALMACENAMIENTO LIBRE\n";
        info += freeStorage + " GB\n\n";

        textoInfo.setText(info);

        return vista;
    }
}