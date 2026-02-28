package fatec.sp.gov.br.buttontextjava;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    TextView[] campos = new TextView[6];
    Button jogar, limpar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        campos[0] = findViewById(R.id.n1);
        campos[1] = findViewById(R.id.n2);
        campos[2] = findViewById(R.id.n3);
        campos[3] = findViewById(R.id.n4);
        campos[4] = findViewById(R.id.n5);
        campos[5] = findViewById(R.id.n6);

        jogar = findViewById(R.id.btnJogar);
        limpar = findViewById(R.id.btnLimpar);

        jogar.setOnClickListener(v -> gerarMega());
        limpar.setOnClickListener(v -> limparCampos());
    }

    private void gerarMega() {
        ArrayList<Integer> numeros = new ArrayList<>();
        Random random = new Random();
        while (numeros.size() < 6) {
            int numero = random.nextInt(60) + 1;
            if (!numeros.contains(numero)) {
                numeros.add(numero);
            }
        }
        Collections.sort(numeros);

        for (int i = 0; i < 6; i++) {
            campos[i].setText(String.valueOf(numeros.get(i)));
        }
    }

    private void limparCampos() {
        for (TextView tv : campos) {
            tv.setText("");
        }
    }
}