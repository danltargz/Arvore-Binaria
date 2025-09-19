public class ArvoreBinaria {
    private Node raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private Node inserirRecursivo(Node atual, int valor) {
        if (atual == null) {
            return new Node(valor);
        }
        if (valor < atual.getInfo()) {
            atual.setEsquerda(inserirRecursivo(atual.getEsquerda(), valor));
        } else if (valor > atual.getInfo()) {
            atual.setDireita(inserirRecursivo(atual.getDireita(), valor));
        }
        return atual;
    }

    public void percorrerPreOrdem() {
        percorrerPreOrdem(raiz);
        System.out.println();
    }

    private void percorrerPreOrdem(Node atual) {
        if (atual != null) {
            System.out.print(atual.getInfo() + " ");
            percorrerPreOrdem(atual.getEsquerda());
            percorrerPreOrdem(atual.getDireita());
        }
    }

    public void percorrerInOrdem() {
        percorrerInOrdem(raiz);
        System.out.println();
    }

    private void percorrerInOrdem(Node atual) {
        if (atual != null) {
            percorrerInOrdem(atual.getEsquerda());
            System.out.print(atual.getInfo() + " ");
            percorrerInOrdem(atual.getDireita());
        }
    }

    public void percorrerPosOrdem() {
        percorrerPosOrdem(raiz);
        System.out.println();
    }

    private void percorrerPosOrdem(Node atual) {
        if (atual != null) {
            percorrerPosOrdem(atual.getEsquerda());
            percorrerPosOrdem(atual.getDireita());
            System.out.print(atual.getInfo() + " ");
        }
    }

    public void removerMaior() {
        raiz = removerMaior(raiz);
    }

    private Node removerMaior(Node atual) {
        if (atual == null) return null;
        if (atual.getDireita() == null) {
            return atual.getEsquerda();
        }
        atual.setDireita(removerMaior(atual.getDireita()));
        return atual;
    }

    public void removerMenor() {
        raiz = removerMenor(raiz);
    }

    private Node removerMenor(Node atual) {
        if (atual == null) return null;
        if (atual.getEsquerda() == null) {
            return atual.getDireita();
        }
        atual.setEsquerda(removerMenor(atual.getEsquerda()));
        return atual;
    }

    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    private Node removerRecursivo(Node atual, int valor) {
        if (atual == null) return null;

        if (valor < atual.getInfo()) {
            atual.setEsquerda(removerRecursivo(atual.getEsquerda(), valor));
        } else if (valor > atual.getInfo()) {
            atual.setDireita(removerRecursivo(atual.getDireita(), valor));
        } else {
            if (atual.getEsquerda() == null && atual.getDireita() == null) {
                return null;
            } else if (atual.getEsquerda() == null) {
                return atual.getDireita();
            } else if (atual.getDireita() == null) {
                return atual.getEsquerda();
            } else {
                Node sucessor = encontrarMin(atual.getDireita());
                atual.setInfo(sucessor.getInfo());
                atual.setDireita(removerRecursivo(atual.getDireita(), sucessor.getInfo()));
            }
        }
        return atual;
    }

    private Node encontrarMin(Node atual) {
        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }
        return atual;
    }
}