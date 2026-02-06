

public class servicoSMS implements comunicador{
    @Override
    public void enviar(String mensagem){
        System.out.println("Enviando SMS: " + mensagem);
    }
}
