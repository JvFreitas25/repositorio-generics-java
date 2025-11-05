package repositorioDados;

import item.Item;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Repositorio<C, V> {

    private final Set<Item<C, V>> dados = new LinkedHashSet<>();

    public void adicionar(C chave, V valor) {
        if(chave == null) return;

        Item<C, V> novoItem = new Item<>(chave, valor);

        if(dados.contains(novoItem)) {
            throw new RuntimeException("ERRO: Id já existente!");
        } else {
            dados.add(novoItem);
        }

    }

    public V obterDado(C chave) {
        if(chave == null) return null;

        Optional<Item<C, V>> dadoObtido = dados.stream()
                .filter(i -> chave.equals(i.getChave()))
                .findFirst();

        return dadoObtido.isPresent() ? dadoObtido.get().getValor() : null;
    }

    public void listarTodos() {
        for(Item<?,?> item: dados) {
            System.out.println("#" + item.getChave() + "  " + item.getValor());
        }
    }

    public void removerDado(C chave) {
        if(chave == null) return;

        Optional<Item<C, V>> dadoRemovido = dados.stream()
                .filter(i -> chave.equals(i.getChave()))
                .findFirst();

        if(dadoRemovido.isPresent()) {
            dados.remove(dadoRemovido.get());
            System.out.println("Removido com sucesso!");
        } else {
            System.out.println("Id não encontrado.");
        }

    }
}

