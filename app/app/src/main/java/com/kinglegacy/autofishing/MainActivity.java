
package com.kinglegacy.autofishing;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int fundo = Color.rgb(15, 16, 28);
    private int roxo = Color.rgb(145, 80, 255);
    private int azul = Color.rgb(55, 145, 255);

    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(28, 45, 28, 28);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(fundo);

        TextView titulo = new TextView(this);
        titulo.setText("KING LEGACY");
        titulo.setTextColor(Color.WHITE);
        titulo.setTextSize(27);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setGravity(Gravity.CENTER);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("AUTO FISHING");
        subtitulo.setTextColor(roxo);
        subtitulo.setTextSize(16);
        subtitulo.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("Sistema aguardando início");
        status.setTextColor(Color.LTGRAY);
        status.setTextSize(14);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 45, 0, 35);

        Button automatico = new Button(this);
        automatico.setText("MODO AUTOMÁTICO");
        automatico.setTextColor(Color.WHITE);
        automatico.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(roxo)
        );

        Button assistido = new Button(this);
        assistido.setText("MODO ASSISTIDO");
        assistido.setTextColor(Color.WHITE);
        assistido.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(azul)
        );

        Button parar = new Button(this);
        parar.setText("PARAR");
        parar.setTextColor(Color.WHITE);
        parar.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(90, 40, 55)
            )
        );

        automatico.setOnClickListener(v ->
            status.setText("Modo automático selecionado")
        );

        assistido.setOnClickListener(v ->
            status.setText("Modo assistido selecionado")
        );

        parar.setOnClickListener(v ->
            status.setText("Sistema parado")
        );

        layout.addView(titulo);
        layout.addView(subtitulo);
        layout.addView(status);

        layout.addView(automatico,
            new LinearLayout.LayoutParams(
                -1, 60
            )
        );

        layout.addView(assistido,
            new LinearLayout.LayoutParams(
                -1, 60
            )
        );

        layout.addView(parar,
            new LinearLayout.LayoutParams(
                -1, 60
            )
        );

        setContentView(layout);
    }
}
