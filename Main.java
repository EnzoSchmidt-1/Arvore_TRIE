public class Main {
    public static void main(String[] args) {
        ArvoreTrie arvore = new ArvoreTrie();
        arvore.inserir("casas", "chave");
        arvore.inserir("casa", 23);
        arvore.inserir("casarao", arvore);
        arvore.inserir("cacar", arvore);
        arvore.inserir("parte", arvore);

        System.out.println(arvore.buscar("casas"));
        System.out.println(arvore.acharPrefixos("ca"));
    }
}
