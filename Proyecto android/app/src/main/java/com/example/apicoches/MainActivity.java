package com.example.apicoches;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        CochesApi api = RetrofitClient.getClient().create(CochesApi.class);
        Log.v("prueba","Cliente creado correctamente");
        Call<List<Coche>> call = api.getAllCoches();
        Log.v("prueba","Llamada creada correctamente");

        call.enqueue(new Callback<List<Coche>>() {
            @Override
            public void onResponse(Call<List<Coche>> call, Response<List<Coche>> response) {

                if (response.isSuccessful()){
                    List<Coche> listaCoches = response.body();

                    for (Coche coche : listaCoches) {
                        Log.v("coches", "Coche recibido: " + coche.toString());
                    }

                }


            }

            @Override
            public void onFailure(Call<List<Coche>> call, Throwable t) {
                Log.e("API_FAILURE", "Error crítico: " + t.getMessage());
            }
        });
        Log.v("prueba","Callback ejecutado");


    }
}