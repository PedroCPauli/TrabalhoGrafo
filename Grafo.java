import java.util.*;

public class Grafo {

    // Método 1: Identificar o tipo do grafo
    public static String tipoDoGrafo(int[][] matriz) {
        int n = matriz.length;
        boolean direcionado = false;
        boolean multigrafo = false;
        boolean completo = true;
        boolean nulo = true;

        // Verifica simetria (para saber se é direcionado)
        for (int i = 0; i < n; i++) {
            if (matriz[i][i] > 0) {
                multigrafo = true; // laço na diagonal
            }
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    direcionado = true;
                }
                if (matriz[i][j] > 1) {
                    multigrafo = true; // mais de uma aresta entre dois vértices
                }
                if (i != j && matriz[i][j] == 0) {
                    completo = false;
                }
                if (matriz[i][j] != 0) {
                    nulo = false;
                }
            }
        }

        // Verificar se é simples (sem laço e sem aresta múltipla)
        boolean simples = !multigrafo;

        // Regular: todos os vértices têm o mesmo grau
        boolean regular = true;
        int[] graus = new int[n];
        for (int i = 0; i < n; i++) {
            int grau = 0;
            for (int j = 0; j < n; j++) {
                grau += matriz[i][j];
            }
            graus[i] = grau;
        }
        for (int i = 1; i < n; i++) {
            if (graus[i] != graus[0]) {
                regular = false;
                break;
            }
        }

        return "Tipo do grafo: " +
                (direcionado ? "Dirigido, " : "Não-Dirigido, ") +
                (simples ? "Simples, " : "Multigrafo, ") +
                (regular ? "Regular, " : "") +
                (completo ? "Completo, " : "") +
                (nulo ? "Nulo" : "").replaceAll(", $", "");
    }

    // Método 2: Listar arestas e quantidade
    public static String arestasDoGrafo(int[][] matriz) {
        int n = matriz.length;
        List<String> arestas = new ArrayList<>();
        int qtd = 0;

        boolean direcionado = false;
        for (int i = 0; i < n && !direcionado; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    direcionado = true;
                    break;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = (direcionado ? 0 : i); j < n; j++) {
                for (int k = 0; k < matriz[i][j]; k++) {
                    if (matriz[i][j] > 0) {
                        arestas.add("(" + i + "," + j + ")");
                        qtd++;
                    }
                }
            }
        }

        return "Quantidade de arestas: " + qtd + "\nArestas: " + arestas;
    }

    // Método 3: Grau do grafo e de cada vértice
    public static String grausDoVertice(int[][] matriz) {
        int n = matriz.length;
        int[] graus = new int[n];
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int grau = 0;
            for (int j = 0; j < n; j++) {
                grau += matriz[i][j];
                // se não direcionado, conta as duas direções
                if (i == j) grau += matriz[i][j]; // laço conta 2
            }
            graus[i] = grau;
            sb.append("Vértice " + i + " -> Grau: " + grau + "\n");
        }

        sb.append("Sequência de graus: ");
        for (int g : graus) {
            sb.append(g + " ");
        }

        return sb.toString();
    }

    // Método 4: Busca em profundidade (DFS)
    public static String buscaEmProfundidade(int[][] matriz) {
        int n = matriz.length;
        boolean[] visitado = new boolean[n];
        List<Integer> ordem = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visitado[i]) {
                dfs(i, matriz, visitado, ordem);
            }
        }

        return "Ordem de visita (DFS): " + ordem;
    }

    private static void dfs(int v, int[][] matriz, boolean[] visitado, List<Integer> ordem) {
        visitado[v] = true;
        ordem.add(v);
        for (int j = 0; j < matriz.length; j++) {
            if (matriz[v][j] > 0 && !visitado[j]) {
                dfs(j, matriz, visitado, ordem);
            }
        }
    }

    // Exemplo de uso
    public static void main(String[] args) {
        /*int[][] matriz = {
                {0, 1, 1, 0},
                {1, 0, 1, 1},
                {1, 1, 0, 1},
                {0, 1, 1, 0}
        };*/


        int[][] matriz = {
                {0, 1, 1, 0},
                {1, 1, 0, 1},
                {1, 0, 0, 1},
                {0, 1, 1, 0}
        }; 
        

        System.out.println(tipoDoGrafo(matriz));
        System.out.println(arestasDoGrafo(matriz));
        System.out.println(grausDoVertice(matriz));
        System.out.println(buscaEmProfundidade(matriz));
    }
}
