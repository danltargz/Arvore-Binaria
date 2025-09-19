public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();

        arvore.inserir(14);
        arvore.inserir(15);
        arvore.inserir(4);
        arvore.inserir(9);
        arvore.inserir(7);
        arvore.inserir(18);
        arvore.inserir(3);
        arvore.inserir(5);
        arvore.inserir(16);
        arvore.inserir(20);
        arvore.inserir(17);
        arvore.inserir(9);
        arvore.inserir(5);


        System.out.print("Pre ordem: ");
        arvore.percorrerPreOrdem();
        System.out.print("In ordem: ");
        arvore.percorrerInOrdem();
        System.out.print("Pos ordem: ");
        arvore.percorrerPosOrdem();

        arvore.removerMaior();
        System.out.print("remover maior: ");
        arvore.percorrerInOrdem();

        arvore.removerMenor();
        System.out.print("remover menor: ");
        arvore.percorrerInOrdem();

        arvore.remover(4);
        System.out.print("remover elemento N: ");
        arvore.percorrerInOrdem();
    }
}