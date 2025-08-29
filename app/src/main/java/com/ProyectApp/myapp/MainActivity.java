package com.ProyectApp.myapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText et1;
    private EditText et2;
    private TextView tv1;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = (EditText) findViewById(R.id.txt_num1);
        et2 = (EditText) findViewById(R.id.txt_num2);
        tv1 = (TextView) findViewById(R.id.txt_resultado);


    }

    // este metodo realiza la suma

    public void Sumar(View view){
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        int num1 = Integer.parseInt(valor1);
        int num2 = Integer.parseInt(valor2);

        int suma = num1 + num2;

        String result = String.valueOf(suma);

        tv1.setText(result);

    }
}


// Explicacion del codigo
/*
// Declaración de la clase principal que extiende de AppCompatActivity

public class MainActivity extends AppCompatActivity {

    // Declaración de variables para los componentes de la interfaz

    private EditText et1;  // Campo de texto para el primer número
    private EditText et2;  // Campo de texto para el segundo número
    private TextView tv1;  // TextView para mostrar el resultado

    // Metodo onCreate: se ejecuta cuando la actividad es creada

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);  // Llama al metodo de la clase padre

        // Establece el diseño de la interfaz desde el archivo XML

        setContentView(R.layout.activity_main);

        // Asocia las variables con los elementos de la interfaz mediante sus IDs

        et1 = (EditText) findViewById(R.id.txt_num1);      // Referencia al primer EditText
        et2 = (EditText) findViewById(R.id.txt_num2);      // Referencia al segundo EditText
        tv1 = (TextView) findViewById(R.id.txt_resultado); // Referencia al TextView de resultado
    }

    // Metodo que se ejecuta al hacer clic en el botón de sumar

    public void Sumar(View view){
        // Obtiene el texto ingresado en el primer campo y lo convierte a String

        String valor1 = et1.getText().toString();

        // Obtiene el texto ingresado en el segundo campo y lo convierte a String

        String valor2 = et2.getText().toString();

        // Convierte el primer String a un valor entero (int)

        int num1 = Integer.parseInt(valor1);

        // Convierte el segundo String a un valor entero (int)

        int num2 = Integer.parseInt(valor2);

        // Realiza la suma de los dos números

        int suma = num1 + num2;

        // Convierte el resultado de la suma de vuelta a String

        String result = String.valueOf(suma);

        // Establece el texto del TextView con el resultado de la suma

        tv1.setText(result);
    }
}
 */