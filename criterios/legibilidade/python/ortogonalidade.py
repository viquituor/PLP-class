class Usuario:

    def __init__(self, nome, idade):
        self.nome = nome
        self.idade = idade

    def set_nome(self, nome):
        self.nome = nome

    def get_nome(self):
        return self.nome

    def set_idade(self, idade):
        self.idade = idade

    def get_idade(self):
        return self.idade
    
    def comemorar_aniversario(self):
        self.idade+= 1

    def __str__(self):
        return f"nome: {self.nome}, idade: {self.idade}"
    
def criarUsuario(nome, idade):
    return Usuario(nome, idade)

def criarId(usuario):
    return (usuario.get_nome() + "." + str(usuario.get_idade())).__hash__()

def imprimir(usuarios):
    for usuario in usuarios.values():
        print(usuario)

if __name__ == "__main__":
    usuarios = {}

    mario = criarUsuario("mario da silva", 28)
    id1 = criarId(mario)
    usuarios[id1] = mario

    maria = criarUsuario("maria da silva", 32)
    id2 = criarId(maria)
    usuarios[id2] = maria

    jose = criarUsuario("jose da silva", 26)
    id3 = criarId(jose)
    usuarios[id3] = jose

    # imprimir(usuarios)

    usuario = usuarios[id2]
    print(usuario)

    usuarios.pop(id1)
    imprimir(usuarios)
