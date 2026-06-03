public class Main {
    public static void main(String[] args) {
        ArvoreTrie arvore = new ArvoreTrie();
        arvore.inserir("casas", 12);
        arvore.inserir("casa", 7);
        arvore.buscar("casas");
    }
}
