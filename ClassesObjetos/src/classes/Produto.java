package classes;

public class Produto {

    //Atributos

    public String nome;
    public double preco;
    public String descricao;
    public double desconto;

    // Métodos

   /*
   Existem 4 tipos de métodos a saber:

   SEM_SEM : Sem parâmetros de entrada e sem parâmetro de retorno.
   SEM_COM : Sem parâmetros de entrada e com parâmetro de retorno.
   COM_SEM : Com parâmetros de entrada e sem parâmetro de retorno.
   COM_COM : Com parâmetros de entrada e com parâmetro de retorno.
   
   Notação do método:

   public TIPO_RETORNO nomeDoMetodo (param1, param2, ...) { }
   private TIPO_RETORNO nomeDoMetodo (param1, param2, ...) { }
   protected TIPO_RETORNO nomeDoMetodo (param1, param2, ...) { }
  */

   // SEM_SEM
  // void: "Mudo" -> Não retorna valor algum

public void precoComDescontoSemSem() {
    double valorComDesconto = preco * (1 - desconto);
    System.out.println("Preço com desconto de " + desconto + "% é " + valorComDesconto);
}

// COM_COM

    public double precoComDescontoComCom(double desconto) {
    double valorComDesconto = preco * (1 - desconto);
    return valorComDesconto;

    }
       // COM_SEM

    public void precoComDescontoComSem(double desconto) {
    double valorComDesconto = preco * (1 - desconto);
    System.out.println("Preço com desconto de " + desconto + "% é " + valorComDesconto);
    }

      // SEM_COM

    public double precoComDescontoSemCom() {
    double valorComDesconto = preco * (1 - desconto);
    return valorComDesconto;
    }
}
