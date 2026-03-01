import midia.Movie;
import midia.Series;

public class Main {
    public static void main(String[] args) {

        /*
        Sistema de Streaming

        O que ele precisa:

            Filme (x)
            Série (x)
            Usuário
            Catálogo
            Avaliação
            Reprodução

        O que Filme e Série têm em comum:

            Têm título? (x)
            Têm duração? (x)
            Têm gênero? (x)
            Podem ser reproduzidos?
            Podem ser avaliados?



         */

        /*
            Informações para começar:

            Liste objetos do domínio:
                - Filme, Série, Usuário, Catálogo, Avaliação
            Liste atributos principais de cada objeto
                - título, gênero, duração, ano, avaliação
            Liste comportamentos principais
                - reproduzir, avaliar, buscar, adicionar ao catálogo


         */

        Movie tolkien1 = new Movie("Senhor dos Anéis: A Sociedade do Anel", "Fantasia", "Peter Jackson", 178, 2001, 86);
        Series pluribus = new Series("Pluribus", "Ficção", "Jonny Gomez", 1, 2001, 86);


        IO.println(tolkien1.getAuthor());
    }
}











