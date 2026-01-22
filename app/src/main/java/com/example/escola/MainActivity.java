package com.example.escola;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText nota1, nota2;
    TextView txtMed, txtSit;
    LinearLayout layResult;
    ImageView imgSit;
    InputMethodManager imm;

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

        nota1 = findViewById(R.id.editNota1);
        nota2 = findViewById(R.id.editNota2);
        txtMed = findViewById(R.id.txtMedia);
        txtSit = findViewById(R.id.txtSit);
        imgSit = findViewById(R.id.imgSit);
        layResult = findViewById(R.id.layResult);
        imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);

        layResult.setVisibility(View.INVISIBLE);
    }

    public void calcular(View view) {
        // Verificando dados
        boolean ok = true;

        if (nota1.getText().toString().trim().isEmpty()) {
            ok = false;
            nota1.setError(getString(R.string.msgErro));

        }
        if (nota2.getText().toString().trim().isEmpty()) {
            ok = false;
            nota2.setError(getString(R.string.msgErro));
        }

        if (ok) {
            // Deixando o teclado invisível
            imm.hideSoftInputFromWindow(nota1.getWindowToken(), 0);

            // Fazendo a conta
            float n1 = Float.parseFloat(nota1.getText().toString());
            float n2 = Float.parseFloat(nota2.getText().toString());
            float m = (n1 + n2) / 2;

            // Mostrando o resultado média
            txtMed.setText(String.format("%.1f", m));

            // Resultado Situação
            if (m < 5) {
                // Reprovado
                txtSit.setText(R.string.strSitRep);
                txtSit.setTextColor(Color.RED); // METODO PADRÃO
                imgSit.setImageResource(R.drawable.emojireprovado);
                Toast.makeText(getApplicationContext(), getString(R.string.strMsgRep), Toast.LENGTH_LONG).show();
            } else if (m < 7) {
                // Recuperação
                txtSit.setText(R.string.strSitRec);
                txtSit.setTextColor(Color.parseColor("#1010c9")); // METODO PARSE COLOR
                imgSit.setImageResource(R.drawable.emojirecuperacao);
                Toast.makeText(getApplicationContext(), getString(R.string.strMsgRec), Toast.LENGTH_SHORT).show();
            } else {
                // Aprovado
                txtSit.setText(R.string.strSitAp);
                txtSit.setTextColor(getResources().getColor(R.color.corAprovado)); // METODO PARA USAR REPETIÇOES DE CORES
                imgSit.setImageResource(R.drawable.emojiaprovado);
                Toast.makeText(getApplicationContext(), getString(R.string.strMsgAp), Toast.LENGTH_SHORT).show();
            }
            layResult.setVisibility(View.VISIBLE);
        }
    }
}