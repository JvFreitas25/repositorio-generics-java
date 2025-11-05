package item;

import java.util.Objects;

public class Item<C, V> {

    private C chave;
    private V valor;

    public Item() {

    }

    public Item(C chave, V valor) {
        this.chave = chave;
        this.valor = valor;
    }

    public C getChave() {
        return chave;
    }

    public V getValor() {
        return valor;
    }

    public void setChave(C chave) {
        this.chave = chave;
    }

    public void setValor(V valor) {
        this.valor = valor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(chave);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Item<?, ?> other = (Item<?, ?>) obj;
        return Objects.equals(chave, other.chave);
    }


}
