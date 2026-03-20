// versão melhorada com animação simples
package com.example.jokenpo;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView resultado, placar;
    ImageView pc;
    int user = 0, bot = 0;
    String[] op = {"Pedra","Papel","Tesoura"};

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        resultado = findViewById(R.id.resultado);
        placar = findViewById(R.id.placar);
        pc = findViewById(R.id.pc);

        findViewById(R.id.pedra).setOnClickListener(v->jogar("Pedra"));
        findViewById(R.id.papel).setOnClickListener(v->jogar("Papel"));
        findViewById(R.id.tesoura).setOnClickListener(v->jogar("Tesoura"));
    }

    void jogar(String escolha){
        if(user==2||bot==2)return;

        String cpu = op[new Random().nextInt(3)];

        if(escolha.equals(cpu)){
            resultado.setText("Empate!");
        }else if(
            (escolha.equals("Pedra")&&cpu.equals("Tesoura"))||
            (escolha.equals("Papel")&&cpu.equals("Pedra"))||
            (escolha.equals("Tesoura")&&cpu.equals("Papel"))
        ){
            user++;
            resultado.setText("Você venceu!");
        }else{
            bot++;
            resultado.setText("PC venceu!");
        }

        placar.setText("PC "+bot+" x "+user+" YOU");

        if(user==2) resultado.setText("🏆 VOCÊ GANHOU!");
        if(bot==2) resultado.setText("🏆 PC GANHOU!");
    }

    public void reset(View v){
        user=0;bot=0;
        resultado.setText("");
        placar.setText("PC -- x -- YOU");
    }
}
