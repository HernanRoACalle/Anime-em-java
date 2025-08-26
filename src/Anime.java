public class Anime {
    //Hernan Rodrigo Ajacopa Calle RM: 251169
    //Daniel Alves dos Santos Batista RM:251376

    // Atributos
    String nome;
    int classificacaoIndicativa;
    String genero;
    String autor;
    int qtdEpisodios;
    int numeroTemporadas;
    String mensagem;

    //metodos
    int mediaEpisodiosPorTemporada(){
        int media = qtdEpisodios / numeroTemporadas;
        return media;
    }
    String exibirClassificacao(){
        if (classificacaoIndicativa == 0)
            return "Livre para todos os publicos";
        else if (classificacaoIndicativa == 10)
            return "Não recomendado para menores de 10 anos";
        else if (classificacaoIndicativa == 12)
            return "Não recomendado para menores de 12 anos";
        else if (classificacaoIndicativa == 14)
            return "Não recomendado para menores de 14 anos";
        else if (classificacaoIndicativa == 16)
            return "Não recomendado para menores de 16 anos";
        else
            return" Não recomendado para menores de 18 anos";
    }
    void exibirDadosAnime(){
        this.mensagem = "Nome do anime: " + this.nome + "\n"
                + "De acordo com o Ministério da Justiça esse anime é " + exibirClassificacao() + "\n"
                + "A média de episódios por temporada é " + mediaEpisodiosPorTemporada() + ".";
    }


}
