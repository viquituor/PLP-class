const DIVISOR = 20;

// TIPAGEM EM JAVASCRIPT É: FRACA e DINÂMICA
const somar = (a, b) => {
    const resultado = a + b;

    return resultado;
}

const dividir = (a) => {
    const resultado = a / DIVISOR;

    return resultado;
}

const somarDividir = (a, b) => {
    const soma = somar(a, b);
    const divisao = dividir(a);

    return {soma, divisao};
}

let resultado = somar(4, 5);
console.log("resultado da soma:", resultado);

resultado = dividir(23);
console.log("resultado da divisão:", resultado);

resultado = somarDividir(4, 5);
console.log("resultado (soma/divisão):", resultado.soma, ",", resultado.divisao);

