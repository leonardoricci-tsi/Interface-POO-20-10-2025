package application;

public class Main {
    public static void main(String[] args) {
       NotificacaoSms notifSMS = new NotificacaoSms("Marco","146757657", "Mensagem de teste",1);

       notifSMS.exibirInformacoesRemetente();
       notifSMS.enviar();
       notifSMS.registrarLog();

       notifSMS.definirPrioridade(8);
       System.out.println(notifSMS.obterNivelPrioridade());
       notifSMS.definirPrioridade(0);
    }
}

