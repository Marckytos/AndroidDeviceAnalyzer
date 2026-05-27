package com.example.androiddeviceanalyzer.fragments;

import android.app.Fragment;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.androiddeviceanalyzer.R;

import java.util.concurrent.CountDownLatch;

public class BenchmarkFragment extends Fragment {

    TextView textoResultado;
    Button btnBenchmark;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(
                R.layout.fragment_benchmark,
                container,
                false
        );

        textoResultado =
                vista.findViewById(R.id.textoResultado);

        btnBenchmark =
                vista.findViewById(R.id.btnBenchmark);

        btnBenchmark.setOnClickListener(v -> {

            ejecutarBenchmark();

        });

        return vista;
    }

    public void ejecutarBenchmark() {

        textoResultado.setText(
                "⏳ Ejecutando benchmark multicore..."
        );

        btnBenchmark.setEnabled(false);

        new Thread(() -> {

            // Detectar núcleos del dispositivo
            int nucleos =
                    Runtime.getRuntime().availableProcessors();

            // Operaciones por hilo
            int operacionesPorHilo = 5000000;

            // Total de operaciones
            long operacionesTotales =
                    (long) operacionesPorHilo * nucleos;

            CountDownLatch latch =
                    new CountDownLatch(nucleos);

            long inicio =
                    SystemClock.elapsedRealtime();

            // Crear un hilo por núcleo
            for (int h = 0; h < nucleos; h++) {

                new Thread(() -> {

                    double resultado = 0;

                    for (int i = 0;
                         i < operacionesPorHilo;
                         i++) {

                        resultado +=
                                Math.sqrt(i)
                                        * Math.sin(i)
                                        * Math.cos(i);

                    }

                    latch.countDown();

                }).start();
            }

            // Esperar a que todos los hilos terminen
            try {

                latch.await();

            } catch (InterruptedException e) {

                e.printStackTrace();

            }

            long fin =
                    SystemClock.elapsedRealtime();

            long tiempoTotal =
                    fin - inicio;

            // Sistema de score mejor ajustado
            int score;

            if (tiempoTotal < 1500) {
                score = 1200;
            } else if (tiempoTotal < 3000) {
                score = 1000;
            } else if (tiempoTotal < 5000) {
                score = 850;
            } else if (tiempoTotal < 7000) {
                score = 700;
            } else if (tiempoTotal < 10000) {
                score = 550;
            } else if (tiempoTotal < 14000) {
                score = 400;
            } else {
                score = 250;
            }

            // Clasificación de rendimiento
            String rendimiento;

            if (score >= 1000) {

                rendimiento =
                        "🔥 Rendimiento Excelente";

            } else if (score >= 800) {

                rendimiento =
                        "🚀 Rendimiento Alto";

            } else if (score >= 500) {

                rendimiento =
                        "⚡ Rendimiento Medio";

            } else {

                rendimiento =
                        "📱 Rendimiento Básico";
            }

            // Texto final
            String textoFinal =

                    "⚡ BENCHMARK MULTICORE\n\n" +

                            "🧠 Núcleos usados: "
                            + nucleos +

                            "\n\n📊 Operaciones: "
                            + operacionesTotales +

                            "\n\n⏱ Tiempo: "
                            + tiempoTotal +
                            " ms" +

                            "\n\n🏆 Score: "
                            + score +

                            "\n\n" +
                            rendimiento;

            // Mostrar resultado en UI
            getActivity().runOnUiThread(() -> {

                textoResultado.setText(
                        textoFinal
                );

                btnBenchmark.setEnabled(true);

            });

        }).start();
    }
}