package com.example.androiddeviceanalyzer;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.example.androiddeviceanalyzer.fragments.BateriaFragment;
import com.example.androiddeviceanalyzer.fragments.HardwareFragment;
import com.example.androiddeviceanalyzer.fragments.PantallaFragment;
import com.example.androiddeviceanalyzer.fragments.SistemaFragment;
import com.example.androiddeviceanalyzer.fragments.AlmacenamientoFragment;
import com.example.androiddeviceanalyzer.fragments.SensoresFragment;
import com.example.androiddeviceanalyzer.fragments.RedFragment;
import com.example.androiddeviceanalyzer.fragments.CamaraFragment;
import com.example.androiddeviceanalyzer.fragments.BiometriaFragment;
import com.example.androiddeviceanalyzer.fragments.ConectividadFragment;
import com.example.androiddeviceanalyzer.fragments.TiempoFragment;
import com.example.androiddeviceanalyzer.fragments.RamTiempoRealFragment;
import com.example.androiddeviceanalyzer.fragments.GpuFragment;
import com.example.androiddeviceanalyzer.fragments.BenchmarkFragment;

public class MainActivity extends Activity {

    ListView lista;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        setContentView(R.layout.activity_main);

        lista = findViewById(R.id.listaOpciones);

        String[] opciones = {
                "📱 Sistema",
                "⚙️ Hardware",
                "📺 Pantalla",
                "🔋 Batería",
                "💾 Almacenamiento",
                "🧭 Sensores",
                "\uD83C\uDF10 Red",
                "\uD83D\uDCF7 Cámaras",
                "\uD83D\uDD10 Biometría",
                "\uD83D\uDCE1 Conectividad",
                "⏱\uFE0F Tiempo",
                "\uD83E\uDDE0 RAM Tiempo Real",
                "\uD83C\uDFAE GPU",
                "⚡ Benchmark"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_menu,
                opciones
        );

        lista.setAdapter(adapter);

        reemplazarFragment(new SistemaFragment());

        lista.setOnItemClickListener((parent, view, position, id) -> {

            switch(position){

                case 0:
                    reemplazarFragment(new SistemaFragment());
                    break;

                case 1:
                    reemplazarFragment(new HardwareFragment());
                    break;

                case 2:
                    reemplazarFragment(new PantallaFragment());
                    break;

                case 3:
                    reemplazarFragment(new BateriaFragment());
                    break;

                case 4:
                    reemplazarFragment(new AlmacenamientoFragment());
                    break;

                case 5:
                    reemplazarFragment(new SensoresFragment());
                    break;

                case 6:
                    reemplazarFragment(new RedFragment());
                    break;

                case 7:
                    reemplazarFragment(new CamaraFragment());
                    break;

                case 8:
                    reemplazarFragment(new BiometriaFragment());
                    break;

                case 9:
                    reemplazarFragment(new ConectividadFragment());
                    break;

                case 10:
                    reemplazarFragment(new TiempoFragment());
                    break;

                case 11:
                    reemplazarFragment(new RamTiempoRealFragment());
                    break;

                case 12:
                    reemplazarFragment(new GpuFragment());
                    break;

                case 13:
                    reemplazarFragment(new BenchmarkFragment());
                    break;
            }
        });
    }

    public void reemplazarFragment(Fragment fragment){

        FragmentManager manager = getFragmentManager();

        manager.beginTransaction()
                .replace(R.id.contenedorFragments, fragment)
                .commit();
    }
}