

public class RecuperadorDeSenha {
    private comunicador comunicador;

    public RecuperadorDeSenha(comunicador email) {
        this.comunicador = email;
    }

    public void recuperar(String email) {
        String link = "http: /techstore.com/reset?token=123";
        comunicador.enviar("Clique no link para resetar sua senha: " + link);
    }
}

