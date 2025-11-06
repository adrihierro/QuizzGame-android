package com.example.geoquizz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int Index = 0;
    Boolean[] answers = new Boolean[]{false, true, false, true, false};
    int contadorCorrectas = 0;
    int contadorIncorrectas = 0;

    TextView Correctas;
    TextView Incorrectas;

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


        Correctas = findViewById(R.id.tvCorrectasNum);
        Incorrectas = findViewById(R.id.tvIncorrectasNum);

        // Restaurar dades
        if (savedInstanceState != null) {
            Index = savedInstanceState.getInt("Index");
            contadorCorrectas = savedInstanceState.getInt("contadorCorrectas");
            contadorIncorrectas = savedInstanceState.getInt("contadorIncorrectas");

            Correctas.setText(String.valueOf(contadorCorrectas));
            Incorrectas.setText(String.valueOf(contadorIncorrectas));

            //restaurar estado botones
            Button trueButton = findViewById(R.id.TrueButton);
            Button falseButton = findViewById(R.id.FalseButton);

            trueButton.setEnabled(savedInstanceState.getBoolean("trueButtonEnabled", true));
            falseButton.setEnabled(savedInstanceState.getBoolean("falseButtonEnabled", true));
        }

        Quizz();
    }

    public void Quizz() {
        TextView QuestTextView = findViewById(R.id.textViewQuestion);
        String[] Questions = getResources().getStringArray(R.array.question_array);
        Button nextButton = findViewById(R.id.nextButtonQuestion);
        Button prevButton = findViewById(R.id.prevButtonQuestion);
        Button trueButton = findViewById(R.id.TrueButton);
        Button falseButton = findViewById(R.id.FalseButton);
        ImageView imageView = findViewById(R.id.imageview);

        boolean[] arrayDePreguntasRespondidas = new boolean[Questions.length];
        int[] imagesArray = {R.drawable.sol, R.drawable.quijote, R.drawable.luzelectricidad, R.drawable.reloj, R.drawable.dosmilveinticinco
        };

        imageView.setImageResource(imagesArray[Index]);
        QuestTextView.setText(Questions[Index]);

        nextButton.setOnClickListener(v -> {
            Index++;
            if (Index == Questions.length) Index = 0;

            QuestTextView.setText(Questions[Index]);
            imageView.setImageResource(imagesArray[Index]);

            trueButton.setEnabled(!arrayDePreguntasRespondidas[Index]);
            falseButton.setEnabled(!arrayDePreguntasRespondidas[Index]);
        });

        prevButton.setOnClickListener(v -> {
            Index--;
            if (Index < 0) Index = Questions.length - 1;

            QuestTextView.setText(Questions[Index]);
            imageView.setImageResource(imagesArray[Index]);

            trueButton.setEnabled(!arrayDePreguntasRespondidas[Index]);
            falseButton.setEnabled(!arrayDePreguntasRespondidas[Index]);
        });

        trueButton.setOnClickListener(v -> {
            CheckAnswer(true);
            arrayDePreguntasRespondidas[Index] = true;
            trueButton.setEnabled(false);
            falseButton.setEnabled(false);
        });

        falseButton.setOnClickListener(v -> {
            CheckAnswer(false);
            arrayDePreguntasRespondidas[Index] = true;
            trueButton.setEnabled(false);
            falseButton.setEnabled(false);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("Index", Index);
        outState.putInt("contadorCorrectas", contadorCorrectas);
        outState.putInt("contadorIncorrectas", contadorIncorrectas);

        // Guardar el estado de los botones
        Button trueButton = findViewById(R.id.TrueButton);
        Button falseButton = findViewById(R.id.FalseButton);

        outState.putBoolean("trueButtonEnabled", trueButton.isEnabled());
        outState.putBoolean("falseButtonEnabled", falseButton.isEnabled());
    }

    public void CheckAnswer(boolean userAnswer) {
        if (userAnswer == answers[Index]) {
            Toast.makeText(this, "Correcto", Toast.LENGTH_SHORT).show();
            contadorCorrectas++;
            Correctas.setText(String.valueOf(contadorCorrectas));
        } else {
            Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show();
            contadorIncorrectas++;
            Incorrectas.setText(String.valueOf(contadorIncorrectas));
        }
    }
}
