package com.exemplo.pedrapapeltesoura;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    public final String[] opcao = {"Pedra", "Papel", "Tesoura"};
    public Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void userPedra(View view)
    {
        String user = opcao[0];
        String bot = opcao[random.nextInt(3)];

        TextView resultado = findViewById(R.id.resultadoId);
        ImageView botImage = findViewById(R.id.botImageId);

        if (bot.equals(user))
        {
            // Empate, ambos escolhem o mesmo
            resultado.setText("Empate");
            botImage.setImageResource(R.drawable.pedra);
        } else if (bot.equals(opcao[1]))
        {
            // o bot escolhe perder
            resultado.setText("Você Perdeu");
            botImage.setImageResource(R.drawable.papel);
        } else if (bot.equals(opcao[2]))
        {
            // O bot ganha
            resultado.setText("Você Ganhou");
            botImage.setImageResource(R.drawable.tesoura);
        }
    }

    public void userPapel(View view)
    {
        String user = opcao[1];
        String bot = opcao[random.nextInt(3)];

        TextView resultado = findViewById(R.id.resultadoId);
        ImageView botImage = findViewById(R.id.botImageId);

        if (bot.equals(user))
        {
            resultado.setText("Empate");
            botImage.setImageResource(R.drawable.papel);
        } else if (bot.equals(opcao[2]))
        {
            // O bot perde
            resultado.setText("Você Perdeu");
            botImage.setImageResource(R.drawable.tesoura);
        } else if (bot.equals(opcao[0]))
        {
            // O bot ganha
            resultado.setText("Você Ganhou");
            botImage.setImageResource(R.drawable.pedra);
        }
    }

    public void userTesoura(View view)
    {
        String user = opcao[2];
        String bot = opcao[random.nextInt(3)];

        TextView resultado = findViewById(R.id.resultadoId);
        ImageView botImage = findViewById(R.id.botImageId);

        if (bot.equals(user))
        {
            resultado.setText("Empate");
            botImage.setImageResource(R.drawable.tesoura);
        } else if (bot.equals(opcao[1]))
        {
            // O bot perde
            resultado.setText("Você Perdeu");
            botImage.setImageResource(R.drawable.pedra);
        } else if (bot.equals(opcao[1]))
        {
            // O bot ganha
            resultado.setText("Você Ganhou");
            botImage.setImageResource(R.drawable.papel);
        }
    }
}