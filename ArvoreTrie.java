import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ArvoreTrie{
    private No raiz;

    public ArvoreTrie(){
        this.raiz = new No();
    }

    /**
     * Insere uma chave com um valor na arvore trie
     * @param chave letra à ser inserida na arvore
     * @param valor valor associado a chave inserida
     */
    public void inserir(String chave, Object valor){
        chave = chave.toLowerCase();
        No atual = this.raiz;
        this.raiz =inserirChave(atual, chave, valor, 0);

    }

    /**
     * corpo privado do metodo que insere a chave
     * @param letras array das letras da chave
     * @param atual No atual da arvore
     * @param valor valor associado a chave inserida
     */
    private No inserirChave(No atual, String chave,Object valor, int index){
        if(atual == null) {
            atual = new No();
        }
        if (index == chave.length()) {
            atual.setValor(valor);
            atual.setFim(true);
            return atual;
        }
        char letra = chave.charAt(index);
        atual.getFilhos()[letra - 'a'] = inserirChave(atual.getFilhos()[letra - 'a'], chave, valor,index + 1);
        return atual;
    }


    /**
     * busca uma chave na arvore e retorna seu valor
     * @param buscado chave a ser buscada
     */
    public Object buscar(String buscado){
        buscado = buscado.toLowerCase();
        No busca = buscarChave(this.raiz, buscado, 0);
        if (busca == null) {
            return null;
        }
        return busca.getValor();   
    }

    /**
     * 
     * @param letras
     * @param atual
     * @return
     */
    private No buscarChave(No atual, String chave,int index){
        if (atual == null) {
            return null;
        }
        if (index == chave.length()) {
            return atual;
        }
        char letra = chave.charAt(index);
        return buscarChave(atual.getFilhos()[letra-'a'], chave, index + 1);
        
    }

    /**
     * remove uma chave da árvore trie 
     * @param chave chave a ser removida
     */
    public void remover(String chave){
        chave = chave.toLowerCase();
        No atual = this.raiz;
        this.raiz = removerChave(atual, chave, 0);
    }

    /**
     * corpo privado do metodo que remove a chave
     * @param atual No atual da arvore
     * @param letra letra a ser removida
     * @param index index da letra a ser removida
     * @return retorna o No atual da arvore apos a remoção
     */
    private No removerChave(No atual, String chave,int index){
        if(atual == null){
            return null;
        }
        if(index == chave.length()){
            atual.setValor(null);
        } else {
            char letra = chave.charAt(index);
            atual.getFilhos()[letra - 'a'] = removerChave(atual.getFilhos()[letra - 'a'], chave, index + 1);
        }
        if(atual.getValor() != null){
            return atual;
        }
        if(possuiFilhos(atual)){
            return atual;
        }
        return null;
    }

    /**
     * verifica se a letra existe no No atual
     * @param atual No atual da arvore
     * @param letra letra a ser verificada
     * @return retorna true se a letra existir no No atual, caso contrario retorna false
     */
    private boolean letraExiste(No atual, char letra){
        //O valor de 'a' é 97 e 'b' é 98, assim em diante então se pode achar o num da letra subtraindo o valor da letra por 'a'
        int num = letra - 'a'; 

        if(atual.getFilhos()[num] == null){
            return false;
        }else return true;

    }

    /**
     * verifica se o No atual possui filhos
     * @param atual No atual da arvore
     * @return retorna true se o No atual possuir filhos, caso contrario retorna false
     */
    private boolean possuiFilhos(No atual){
        for(No filho : atual.getFilhos()){
            if(filho != null){
                return true;
            }
        }
        return false;
    }

    /**
     * 
     * @param prefixo
     * @return
     */
    public Iterable<String> acharPrefixos(String prefixo){
        List<String> lista  = new LinkedList<String>();
        buscarPrefixos(buscarChave(raiz, prefixo, 0),prefixo, lista);
        return lista;
    }

    private void buscarPrefixos(No atual, String prefixo, List<String> lista){
        if (atual == null) {
            return;
        }
        if (atual.getValor() != null) {
            lista.add(prefixo);
        }
        for(char letra = 'a'; letra <= 'z'; letra++){
            if (letraExiste(atual, letra)) {
                buscarPrefixos(atual.getFilhos()[letra -'a'], prefixo + letra, lista);
            }      
        }
    }


}



