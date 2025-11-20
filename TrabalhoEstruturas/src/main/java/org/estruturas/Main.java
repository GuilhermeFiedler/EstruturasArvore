package org.estruturas;

class No {

    public Integer valor;
    public No filhoEsquerdo;
    public No filhoDireito;
    public No pai;

    public No(Integer valor, No pai) {
        this.valor = valor;
        this.pai = pai;
    }
}

class Arvore {

    No raiz;

    public Arvore(No raiz) {
        this.raiz = raiz;
    }

    public void adicionarNo(Integer valor) {
        No no = this.adicionar(this.raiz, null, valor);
        this.raiz = no;
    }

    public No adicionar(No noAtual, No noPai, Integer valor) {
        if (noAtual == null) {
            return new No(valor, noPai);
        }

        if (valor > noAtual.valor) {
            No no = adicionar(noAtual.filhoDireito, noAtual, valor);
            noAtual.filhoDireito = no;
        }

        if (valor < noAtual.valor) {
            No no = adicionar(noAtual.filhoEsquerdo, noAtual, valor);
            noAtual.filhoEsquerdo = no;
        }

        return noAtual;
    }

    public void remover(Integer chave) {

        No alvo = raiz;

        while (alvo != null && !alvo.valor.equals(chave)) {
            if (chave < alvo.valor) alvo = alvo.filhoEsquerdo;
            else alvo = alvo.filhoDireito;
        }

        if (alvo == null) {
            System.out.println("Valor falhou");
            return;
        }

        boolean temEsq = alvo.filhoEsquerdo != null;
        boolean temDir = alvo.filhoDireito != null;


        if (!temEsq && !temDir) {
            if (alvo.pai == null) {
                raiz = null;
            } else if (alvo.pai.filhoEsquerdo == alvo) {
                alvo.pai.filhoEsquerdo = null;
            } else {
                alvo.pai.filhoDireito = null;
            }
        }


        else if (temEsq ^ temDir) {
            No unicoFilho = (alvo.filhoEsquerdo != null)
                    ? alvo.filhoEsquerdo
                    : alvo.filhoDireito;

            if (alvo.pai == null) {
                raiz = unicoFilho;
                unicoFilho.pai = null;
            } else if (alvo.pai.filhoEsquerdo == alvo) {
                alvo.pai.filhoEsquerdo = unicoFilho;
                unicoFilho.pai = alvo.pai;
            } else {
                alvo.pai.filhoDireito = unicoFilho;
                unicoFilho.pai = alvo.pai;
            }
        }


        else {

            No sucessor = alvo.filhoDireito;
            while (sucessor.filhoEsquerdo != null) {
                sucessor = sucessor.filhoEsquerdo;
            }


            alvo.valor = sucessor.valor;


            No paiSuc = sucessor.pai;
            No filhoSuc = sucessor.filhoDireito;

            if (paiSuc.filhoEsquerdo == sucessor) {
                paiSuc.filhoEsquerdo = filhoSuc;
            } else {
                paiSuc.filhoDireito = filhoSuc;
            }

            if (filhoSuc != null) {
                filhoSuc.pai = paiSuc;
            }
        }
    }

    public void percorrer(No n, String tipo) {
        if (n == null) return;

        if (tipo.equalsIgnoreCase("pre")) {
            System.out.print(n.valor + " ");
        }

        percorrer(n.filhoEsquerdo, tipo);

        if (tipo.equalsIgnoreCase("em")) {
            System.out.print(n.valor + " ");
        }

        percorrer(n.filhoDireito, tipo);

        if (tipo.equalsIgnoreCase("pos")) {
            System.out.print(n.valor + " ");
        }
    }
}
    public class Main {
        public static void main(String[] args) {

            No raiz = new No(42, null);
            Arvore arvore = new Arvore(raiz);

            arvore.adicionarNo(30);
            arvore.adicionarNo(54);
            arvore.adicionarNo(21);
            arvore.adicionarNo(45);

            System.out.print("Pré-ordem: ");
            arvore.percorrer(arvore.raiz, "pre");

            System.out.print("------------ ");
            System.out.print("Em-ordem: ");
            arvore.percorrer(arvore.raiz, "em");

            System.out.print("------------ ");
            System.out.print("Pós-ordem: ");
            arvore.percorrer(arvore.raiz, "pos");

            arvore.remover(42);

            System.out.print("------------ ");
            System.out.print("Após remover 42 (Em-ordem): ");
            arvore.percorrer(arvore.raiz, "em");
        }
    }

