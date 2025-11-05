import repositorioDados.Repositorio;

public class Main {

    public static void main(String[] args) {

        Repositorio<Integer, String> repositorioClientes = new Repositorio<>();
        Repositorio<Integer, String> repositorioProdutos = new Repositorio<>();
        Repositorio<Integer, String> repositorioFiliais = new Repositorio<>();

        try {
            repositorioClientes.adicionar(421428, "Lucas");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        try {
            repositorioClientes.adicionar(345217, "Pedro");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        try {
            repositorioClientes.adicionar(709524, "Gabriel");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Lista Clientes:");
        repositorioClientes.listarTodos();

        System.out.println("\nBusca ao cliente:");
        System.out.println(repositorioClientes.obterDado(421428));

        System.out.println("\nTentando Remover Cliente:");
        repositorioClientes.removerDado(421428);

        System.out.println("\nLista Clientes Atualizada:");
        repositorioClientes.listarTodos();

        try {
            repositorioProdutos.adicionar(78821, "Dorflex");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        try {
            repositorioProdutos.adicionar(59214, "Ibuprofeno");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        try {
            repositorioProdutos.adicionar(94632, "Alcool 70%");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nLista Produtos:");
        repositorioProdutos.listarTodos();

        System.out.println("\nBusca ao Produto:");
        System.out.println(repositorioProdutos.obterDado(59214));

        System.out.println("\nTentando Remover Produto:");
        repositorioProdutos.removerDado(59214);

        System.out.println("\nLista Produtos Atualizada:");
        repositorioProdutos.listarTodos();

        try {
            repositorioFiliais.adicionar(1717, "Taquara");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        try {
            repositorioFiliais.adicionar(3214, "Tanque");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        try {
            repositorioFiliais.adicionar(9348, "Freguesia");
        } catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nLista Produtos:");
        repositorioFiliais.listarTodos();

        System.out.println("\nBusca ao Produto:");
        System.out.println(repositorioFiliais.obterDado(9348));

        System.out.println("\nTentando Remover Produto:");
        repositorioFiliais.removerDado(9348);

        System.out.println("\nLista Produtos Atualizada:");
        repositorioFiliais.listarTodos();

    }
}