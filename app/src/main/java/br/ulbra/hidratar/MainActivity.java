package br.ulbra.hidratar;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText edtpeso, edtidade, edtagua;
    TextView txthidratacao, txtkg, txtanos, txtatifisi, txtawa, txtresultado;
    RadioButton rb1, rb2, rb3;
    Button btncalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtagua = findViewById(R.id.edtagua);
        edtidade = findViewById(R.id.edtidade);
        edtpeso = findViewById(R.id.edtpeso);

        txtatifisi = findViewById(R.id.txtatifisi);
        txthidratacao = findViewById(R.id.txthidratacao);
        txtresultado = findViewById(R.id.txtresultado);
        txtkg = findViewById(R.id.txtkg);
        txtanos = findViewById(R.id.txtanos);
        txtawa = findViewById(R.id.txtawa);

        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);

        btncalcular = findViewById(R.id.btncalcular);

        btncalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edtpeso.getText().toString().isEmpty() ||
                        edtidade.getText().toString().isEmpty() ||
                        edtagua.getText().toString().isEmpty()) {

                    txtresultado.setText("Preencha todos os campos!");
                    return;
                }

                double peso = Double.parseDouble(edtpeso.getText().toString());

                int idade = Integer.parseInt(edtidade.getText().toString());

                double aguaAtual = Double.parseDouble(edtagua.getText().toString());

                if (peso <= 0 || idade <= 0) {

                    txtresultado.setText("Digite valores válidos!");
                    return;
                }

                int extra = 0;

                if (rb1.isChecked()) {
                    extra = 0;
                }

                if (rb2.isChecked()) {
                    extra = 300;
                }

                if (rb3.isChecked()) {
                    extra = 600;
                }

                double consumoBase = peso * 35;

                double consumoTotal = consumoBase + extra;

                double restante = consumoTotal - aguaAtual;

                if (restante < 0) {
                    restante = 0;
                }

                txtresultado.setText(

                        "Meta diária: " +
                                String.format("%.0f", consumoTotal) +
                                " ml\n\n" +

                                "Consumido hoje: " +
                                String.format("%.0f", aguaAtual) +
                                " ml\n\n" +

                                "Faltam: " +
                                String.format("%.0f", restante) +
                                " ml para atingir a meta."

                );

            }
        });

    }
}