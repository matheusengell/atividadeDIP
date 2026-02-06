

public class Main {
    public static void main(String[] args) {


        comunicador email = new servicoEmail();
        RecuperadorDeSenha recViaEmail = new RecuperadorDeSenha(email);
        recViaEmail.recuperar("matheus@gmail.com");

        comunicador sms = new servicoSMS();
        RecuperadorDeSenha recViaSMS = new RecuperadorDeSenha(sms);
        recViaSMS.recuperar("129292391");
    }
}