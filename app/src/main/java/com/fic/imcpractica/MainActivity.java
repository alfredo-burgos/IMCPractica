package com.fic.imcpractica;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    public Button ObetnerIMC;
    public EditText peso, altura;
    public TextView MensajeIMC, CategoriaIMC;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
            ObetnerIMC=(Button) findViewById(R.id.bttn_resultado);
            peso=(EditText) findViewById(R.id.et_peso);
            altura=(EditText) findViewById(R.id.et_altura);
            MensajeIMC=(TextView) findViewById(R.id.tv_imc);
            CategoriaIMC=(TextView) findViewById(R.id.tv_categoria);

            ObetnerIMC.setOnClickListener(v -> imc());
        }
        public void imc(){
            String Kg = peso.getText().toString();
            String Altura = altura.getText().toString();

            double kilitos, centimetros;
            kilitos = Double.parseDouble(Kg);
            centimetros = Double.parseDouble(Altura);

            double IMC = IMCoptenido(kilitos, centimetros);
            String IMClasificacion = categorias(IMC);
            MensajeIMC.setText(String.format("Tu IMC es: %.2f", IMC));
            CategoriaIMC.setText(String.format("Tu categoria es: " + IMClasificacion));
        }

        public double IMCoptenido(double kilitos, double centimetros){
            return kilitos / (centimetros * centimetros);
        }

        public String categorias(double IMC){
            if (IMC < 18.5){
                return "Bajo peso";
            }
            else if (IMC >= 18.5 && IMC <= 24.9){
                return "Normal";
            }
            else if (IMC >= 25 && IMC <= 29.9){
                return "Sobrepeso";
            }
            else if (IMC >= 30 && IMC <= 34.9){
                return "Obesidad grado 1";
            }
            else if (IMC >= 35 && IMC <= 39.9){
                return "Obesidad grado 2";
            }
            else {
                return "Obesidad grado 3";
            }
        }
    }