package br.edu.ifba.simplicidade;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class App {

    private static Map<String, Integer> criarListaDeCompras() {
        Map<String, Integer> lista = new HashMap<>();
        lista.put("manga", 4);
        lista.put("banana", 12);
        lista.put("laranja", 12);
        lista.put("melancia", 1);

        return lista;
    }

    // private static void imprimirLista(Map<String, Integer> lista) {
    //     for (Entry<String, Integer> item: lista.entrySet()) {
    //         System.out.println("vou comprar " + item.getValue() + " unidade(s) de " + item.getKey());
    //     }
    // }

    private static void imprimirLista(Map<String, Integer> lista) {
        lista.entrySet().stream().forEach(item -> System.out.println("vou comprar " + item.getValue() + " unidade(s) de " + item.getKey()));
    }

    private static int somarQuantidade(Map<String, Integer> lista) {
        int quantidade = lista.values().stream().reduce(0, (acumulador, q) -> acumulador + q);

        return quantidade;
    }

    private static Map<String, Integer> filtrar(Map<String, Integer> lista, String filtro) {
        Map<String, Integer> filtrado = lista.entrySet().stream().filter(item -> item.getKey().contains(filtro)).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        return filtrado;
    }

    public static void main(String[] args) throws Exception {
        Map<String, Integer> lista = criarListaDeCompras();
        imprimirLista(lista);

        System.out.println("quantidade total de itens = " + somarQuantidade(lista));

        lista = filtrar(lista, "ana");
        imprimirLista(lista);
    }
}
