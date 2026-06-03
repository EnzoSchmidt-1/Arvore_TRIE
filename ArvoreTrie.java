public class ArvoreTrie {
    private No raiz;

    public ArvoreTrie(){
        this.raiz = new No();
    }

    /**
     * Inseri uma chave com um valor na arvore trie
     * @param chave letra à ser inserida na arvore
     * @param valor valor associado a chave inserida
     */
    public void inserir(String chave, Object valor){
        chave = chave.toLowerCase().trim();
        char[] letras = chave.toCharArray();
        regra(letras);
        No atual = this.raiz;
        inserirChave(letras, atual, valor);

    }

    /**
     * corpo privado do metodo que insere a chave
     * @param letras array das letras da chave
     * @param atual No atual da arvore
     * @param valor valor associado a chave inserida
     */
    private void inserirChave(char[] letras, No atual,Object valor){
        for(char letra : letras){
            if(letraExiste(atual, letra)){
                int num = letra - 'a';
                atual = atual.getFilhos()[num];
            }
            else{
                int num = letra - 'a';
                No novo = new No();
                atual.getFilhos()[num] = novo;
                atual = novo;
            }
        }
        if(atual.getFim()){
            throw new IllegalArgumentException("A palavra já existe");
        }
        atual.setFim(true);
        atual.setValor(valor);
    }

    /**
     * busca uma chave na arvore e retorna seu valor
     * @param buscado chave a ser buscada
     */
    public void buscar(String buscado){
        buscado = buscado.toLowerCase().trim();
        char[] letras = buscado.toCharArray();
        regra(letras);
        No atual = this.raiz; 
        System.out.println(buscarChave(letras, atual));      
    }

    /**
     * 
     * @param letras
     * @param atual
     * @return
     */
    private Object buscarChave(char[] letras, No atual){
        for(char letra : letras){
            if(letraExiste(atual, letra)) {
                int num = letra - 'a';
                atual = atual.getFilhos()[num];
                if(atual.getFim() && letra == letras[letras.length - 1]){
                    return atual.getValor();
                }
            }else {
                throw new IllegalArgumentException("Chave não encontrada");
            }
        }
        return null;
    }

    /**
     * remove uma chave da árvore trie 
     * @param chave chave a ser removida
     */
    public void remover(String chave){
        chave = chave.toLowerCase().trim();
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
     * aplica uma ou mais regras para a chave
     * @param letras array das letras da chave
     */
    private void regra(char[] letras){
        if(letras.length <= 3){
            throw new IllegalArgumentException("A palavra não pode ter menor de 3 caracteres");
        }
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
}



