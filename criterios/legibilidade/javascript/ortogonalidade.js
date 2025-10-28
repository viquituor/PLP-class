class Usuario {

    constructor(nome, idade) {
        this.nome = nome;
        this.idade = idade;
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

const criarUsuario = (nome, idade) => {
    const usuario = new Usuario(nome, idade);

    return usuario;
}

const criarId = (usuario) => {
    string = usuario.nome + usuario.idade;

    let id = 0;
    if (string.length === 0) return h;

    for (let i = 0; i < string.length; i++) {
        const char = string.charCodeAt(i);
        id = ((id << 5) - id) + char; // h * 31 + char
        id = id & id; // converte para inteiro
    }

    return id;   
}

const usuarios = {};

const mario = criarUsuario("mario da silva", 28);
const id1 = criarId(mario);
usuarios[id1] = mario;

const maria = criarUsuario("maria da silva", 32);
const id2 = criarId(maria);
usuarios[id2] = maria;

const jose = criarUsuario("josé da silva", 26);
const id3 = criarId(jose);
usuarios[id3] = jose;

console.log(usuarios);

const usuario = usuarios[id2];
console.log(usuario);

delete usuarios[id1];
console.log(usuarios);