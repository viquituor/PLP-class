class Usuario {

    constructor() {
        this.nome = null;
        this.idade = null;
    }

    setNome(nome) {
        this.nome = nome;
    }

    getNome() {
        return this.nome;
    }

    setIdade(idade) {
        this.idade = idade;
    }

    getIdade() {
        return this.idade;
    }

    comemorarAniversario() {
        this.idade++;
    }

    toString() {
        return `nome: ${this.nome}, idade: ${this.idade}`;
    }
}

const usuario = new Usuario();

usuario.setNome("mario da silva");
usuario.setIdade(28);
console.log(usuario);

usuario.comemorarAniversario();
console.log(usuario);

console.log(usuario.getNome().startsWith("mario")? "é mario": "não é mario");