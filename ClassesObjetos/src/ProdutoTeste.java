import classes.Produto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter

public class ProdutoTeste {

    public static void main(String[] args) {

        //classe -> Produto, objeto-> produto

        Produto p1 = new Produto();
        Produto p2 = new Produto();
        Produto p3 = new Produto();

        // Criando objetos
        Produto P1 = new Produto();

        // Carregando os atributos

        p1.nome = "Televisor Samsung 70'";
        p1.descricao = "Televisor Samsung 70' UHDTV Tela Cristal";
        p1.preco = 4652.99;
        p1.desconto = 10.0;

        // Mostrando na tela do terminal

        System.out.println("Produto 1 Nome : " + p1.nome);
        System.out.println("Produto 1 Descrição : " + p1.descricao);
        System.out.format("\nProduto 1 Preco : R$ %.2f ", p1.preco);

        // Exercício - Criar mais 1 objeto


        Produto P2 = new Produto();

        p2.nome = "Impressora'";
        p2.descricao = "Impressora preta HP";
        p2.preco = 800.00;
        p2.desconto = 100.0;

        // Mostrando na tela do terminal

        System.out.println("Produto 2 Nome : " + p2.nome);
        System.out.println("Produto 2 Descrição : " + p2.descricao);
        System.out.format("\nProduto 2 Preco : R$ %.2f ", p2.preco);
        System.out.println("p2 desconto: "+p2.desconto);

        System.out.println("Produto 1 Nome : " + p2.nome);
        System.out.println("Produto 2 Nome : " + p2.descricao);
        System.out.println("Produto 1 Nome : " + p2.preco);


       //Exercício

        //1-) Criar mais 1 objeto, carregar as informações e calcular o valor com desconto utilizando o método SEM_SEM

        // void: "Mudo" -> Não retorna valor algum

        Produto P3 = new Produto();
        p3.nome = "Televisor Samsung 70'";
        p3.descricao = "Televisor Samsung 70'";
        p3.preco = 4652.99;
        p3.precoComDescontoSemSem();

        System.out.println("Produto 3 Nome : " + p3.nome);
        System.out.println("Produto 3 Descrição : " + p3.descricao);
        System.out.format("\nProduto 3 Preço : R$ %.2f " , p3.preco);
        System.out.println("\nProduto: "+p3.desconto);
        p3.precoComDescontoSemSem();


        //2-)  Utilizando o mesmo objeto anterior, carregar as informações e calcular o valor com desconto utilizando o método COM-COM

        double valorComDesconto = p3.precoComDescontoComCom(0.08);
        System.out.println("Produto 3 Nome : " + p3.nome);
        System.out.println("Produto 3 Preço Normal : " + p3.preco);
        System.out.println("Produto 3 Preço COM DESCONTO: " + valorComDesconto);

        System.out.println("_________________________________________________");

        //3-) Utilizando o mesmo objeto anterior, carregar as informações e calcular o valor com desconto utilizando o método COM_SEM
        System.out.println("Produto 3 Nome : " + p3.nome);
        System.out.println("Produto 3 Preço Normal : " + p3.preco);
        P3.precoComDescontoComSem;

        System.out.println("________________________________________________");

        //4-)  Utilizando o mesmo objeto anterior, carregar as informações e calcular o valor com desconto utilizando o método SEM_COM

        valorComdesconto = p3.precoComDescontoSemCom()
        System.out.println("Produto 3 Nome : " + p3.nome);
        System.out.println("Produto 3 preço normal")





















    }
}