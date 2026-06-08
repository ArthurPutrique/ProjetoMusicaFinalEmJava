package br.com.alura.minhasmusicas.modelos;

public class MinhasPreferidas {
    public void inclui(Audio audio) {
        if (audio.getClassificacao() >= 9) {
            System.out.println(audio.getTitulo() + " É Classificado um sucesso no Mundo todo!");
        } else {
            System.out.println(audio.getTitulo() + " Todo mundo está Gostando também, Vale a pena dar Uma Olhada!");
        }
    }
}
