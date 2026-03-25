import java.util.ArrayList;

public class cofrinho {
  private ArrayList<Moeda> todasMoedas = new ArrayList<>(); // array para guardar moedas

   protected void adicionarMoeda(double valor, int tipoMoeda) {

      switch (tipoMoeda) {
         case 1:
            todasMoedas.add(new Real(valor));
            break;

         case 2:
            todasMoedas.add(new Dolar(valor));
            break;

         case 3:
            todasMoedas.add(new Euro(valor));
            break;
      }
      System.out.println("\nValor adicionado com sucesso");
   }

   protected String removerMoeda(double valor, int tipoMoeda) {
      String tipo = "";
      switch (tipoMoeda) {
         case 1:
            tipo = "Real";
            break;

         case 2:
            tipo = "Dolar";
            break;

         case 3:
            tipo = "Euro";
            break;
      }
     //percorre todas as moedas
      for (int i = 0; i < todasMoedas.size(); i++) {
         Moeda m = todasMoedas.get(i);
            
         if (Math.abs(m.getValor() - valor) < 0.01 && m.getTipoMoeda().equals(tipo)) {
            todasMoedas.remove(i); // remove a moeda correspondente
            return ("\nMoeda removida com sucesso\n");
         }
      }
      return ("\nError: Moeda não encontrada\n"); 
   }

   protected void listarMoedas() {
      System.out.println("\ntodas as moedas:\n");
      for (Moeda m : todasMoedas) {
         System.out.println(m);
      }

      if (todasMoedas.isEmpty()) {
         System.out.println("Não há moedas no cofrinho.");
      }
   }

   protected String totalConvertido() {

      double totalReal = 0;
      for (Moeda m : todasMoedas) {
         totalReal += m.converter();
      }

      return "\ntotal convertido para real: " + String.format("%.2f", totalReal);
   }

}
