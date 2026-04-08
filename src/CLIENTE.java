public class CLIENTE {
    private String nomeCompleto;
    private int mesa;

    //construtor

 public   CLIENTE(String nomeCompleto, int mesa){
     this.nomeCompleto = nomeCompleto;
     this.mesa = mesa;
 }
 public String getPrimeiroNme() {
     String[] partes = nomeCompleto.split(" ");
     return partes[0];
 }
 public String nomeMaiusculo() {
     return nomeCompleto.toUpperCase();
 }
 public int getMesa() {
     return mesa;
 }

}
