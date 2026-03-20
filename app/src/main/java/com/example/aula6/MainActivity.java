package com.example.aula6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Scanner;
//O VALOR DA DIÁRIA É 180 REAIS POR HÓSPEDE
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText nomeHospede = findViewById(R.id.editTextText);
        EditText qtdHospedes = findViewById(R.id.editTextNumber);
        EditText qtdDiarias = findViewById(R.id.editTextNumber2);
        Button calcularReserva = findViewById(R.id.button);
        TextView resultado = findViewById(R.id.textView);
        double valorDiaria = 180;

        calcularReserva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               String nomeStr = nomeHospede.getText().toString();
               String qtdHospedesStr = qtdHospedes.getText().toString();
               String qtdDiariasStr = qtdDiarias.getText().toString();

               int qtdHospedesInt = Integer.parseInt(qtdHospedesStr);
               int qtdDiariasInt = Integer.parseInt(qtdDiariasStr);
               double valorEstadia;
               valorEstadia = qtdHospedesInt * valorDiaria * qtdDiariasInt;

               resultado.setText("Senhor " + nomeStr + " O valor da sua estadia é " + valorEstadia);
            }
        });
    }
}