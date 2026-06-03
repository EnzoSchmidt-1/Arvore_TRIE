public class ArvoreTrie {
    private No raiz;

    public ArvoreTrie(){
        this.raiz = new No();
    }

    /**
     * 
     * @param chave
     * @param valor
     */
    public void inserir(String chave, Object valor){
        chave = chave.toLowerCase().trim();
        char[] letras = chave.toCharArray();
        regra(letras);
        No atual = this.raiz;
        inserirChave(letras, atual, valor);

    }

    /**
     * 
     * @param letras
     * @param atual
     * @param valor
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
     * 
     * @param buscado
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
     * @param chave
     */
    public void remover(String chave){
        chave = chave.toLowerCase().trim();
        No atual = this.raiz;
        this.raiz = removerChave(atual, chave, 0);
    }

    /**
     * 
     * @param atual
     * @param letra
     * @param index
     * @return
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
     * 
     * @param letras
     */
    private void regra(char[] letras){
        if(letras.length <= 3){
            throw new IllegalArgumentException("A palavra não pode ter menor de 3 caracteres");
        }
    }


    /**
     * 
     * @param atual
     * @param letra
     * @return
     */
    private boolean letraExiste(No atual, char letra){
        //O valor de 'a' é 97 e 'b' é 98, assim em diante então se pode achar o num da letra subtraindo o valor da letra por 'a'
        int num = letra - 'a'; 

        if(atual.getFilhos()[num] == null){
            return false;
        }else return true;

    }

    private boolean possuiFilhos(No atual){
        for(No filho : atual.getFilhos()){
            if(filho != null){
                return true;
            }
        }
        return false;
    }
}



