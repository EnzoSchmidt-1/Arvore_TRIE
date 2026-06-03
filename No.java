public class No {
    private No[] filhos;
    private boolean fim;
    private Object valor;

    public No() {
        this.filhos = new No[26];
        this.fim = false;
        this.valor = null;
    }

    public No[] getFilhos() {
        return filhos;
    }

    public void setFilhos(No[] filhos) {
        this.filhos = filhos;
    }

    public Object getValor() {
        return valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public boolean getFim(){
        return fim;
    }

    public void setFim(boolean fim) {
        this.fim = fim;
    }
    
}
