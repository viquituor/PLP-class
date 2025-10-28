const criarListaDeCompras = () => {
    const lista = {
        "manga": 4,
        "banana": 12, 
        "laranja": 12,
        "melancia": 1
    };

    return lista;
}

const imprimirLista = (lista) => {
    Object.entries(lista).forEach(([fruta, quantidade]) => {
        console.log("vou comprar", quantidade, "unidade(s) de", fruta);
    })
}

const somarQuantidade = (lista) => {
    const quantidade = Object.values(lista).reduce((acumulador, q) => acumulador + q, 0);

    return quantidade;
}

const filtrar = (lista, filtro) => {
    const filtrada = Object.fromEntries(Object.entries(lista).filter(([fruta]) => fruta.includes(filtro)));

    return filtrada;
}

let lista = criarListaDeCompras();
imprimirLista(lista);

const quantidade = somarQuantidade(lista);
console.log("quantidade total de itens =", quantidade);

lista = filtrar(lista, "ana");
imprimirLista(lista);