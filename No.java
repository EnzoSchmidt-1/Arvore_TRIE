public class No {
    private No[] filhos;
    //O booleano fim e inutil no exemplo atual de arvore
    //Pois a arvore nesse caso esta funcionado como um hash map
    //mas se removeria o atual e usaria o fim caso o objetivo da arvore for um autocomplete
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
