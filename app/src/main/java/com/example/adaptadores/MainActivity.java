package com.example.adaptadores;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptadores.Adaptadores.PersonajeAdaptador;
import com.example.adaptadores.Clases.Personaje;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rcvPersonajes;
    List<Personaje> ListPersonaje =new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rcvPersonajes = findViewById(R.id.rcvPersonajes);
        Personaje per1 = new Personaje("https://i.pinimg.com/control1/1200x/34/21/23/342123eaa737cb792ce4ba32b3600156.jpg","Jonathan","19");
        Personaje per2 = new Personaje("https://i.pinimg.com/control1/1200x/d2/bd/66/d2bd66628efc3d528e5740adad937ada.jpg","Joseph","18");
        Personaje per3 = new Personaje("https://i.pinimg.com/control1/1200x/42/b4/8e/42b48eb18aff2b8d6fbfc0425f582681.jpg","Jotaro","17");
        Personaje per4 = new Personaje("https://i.pinimg.com/control1/1200x/5e/50/71/5e50713295f639d5023c42581ccc7c42.jpg","Josuke","16");
        Personaje per5 = new Personaje("https://i.pinimg.com/736x/81/82/5f/81825f3c33921f381374d4629fd3648b.jpg","Giorno","15");
        Personaje per6 = new Personaje("https://i.pinimg.com/736x/41/dc/db/41dcdbc9e6924953f28dd411a120fe7a.jpg","Jolyne","19");
        Personaje per7 = new Personaje("https://i.pinimg.com/control1/1200x/29/9a/31/299a31812924aa80828103f392ec93cc.jpg","Johnny","19");
        Personaje per8 = new Personaje("https://i.pinimg.com/control1/1200x/27/f8/14/27f8143b714eec3899ccfec46715ae18.jpg","Josuke","19");
        Personaje per9 = new Personaje("https://i.pinimg.com/736x/36/6f/4c/366f4cef44a2445f888611e048ac7c1e.jpg","Jodio","15");


        ListPersonaje.add(per1);
        ListPersonaje.add(per2);
        ListPersonaje.add(per3);
        ListPersonaje.add(per4);
        ListPersonaje.add(per5);
        ListPersonaje.add(per6);
        ListPersonaje.add(per7);
        ListPersonaje.add(per8);
        ListPersonaje.add(per9);


        rcvPersonajes.setLayoutManager(new LinearLayoutManager(this));
        rcvPersonajes.setAdapter(new PersonajeAdaptador(ListPersonaje));

    }
}