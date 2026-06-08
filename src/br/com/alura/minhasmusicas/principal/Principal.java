package br.com.alura.minhasmusicas.principal;
import br.com.alura.minhasmusicas.modelos.MinhasPreferidas;
import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo("The Box Medley 3");
        minhaMusica.setArtista("Mc Brinquedo");

        for (int i = 0; i < 1000; i++) {
            minhaMusica.reproducao();
        }
        for (int i = 0; i < 500; i++) {
            minhaMusica.curtidas();
        }

        Podcast meuPodcast = new Podcast();
        meuPodcast.setDescricao("Descrição de exemplo!");
        meuPodcast.setHost("Igão e Mitico Jovem");
        meuPodcast.setTitulo("Neymar Jr no PodPah");

        for (int i = 0; i < 1000; i++) {
            meuPodcast.reproducao();
        }

        for (int i = 0; i < 530; i++) {
            meuPodcast.curtidas();
        }

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(minhaMusica);
    }
}
