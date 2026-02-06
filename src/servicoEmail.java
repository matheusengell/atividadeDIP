

public class servicoEmail implements comunicador{
@Override
    public void enviar(String mensagem){
    System.out.println("Enviando E-mail SMTP: " + mensagem);
}

}
