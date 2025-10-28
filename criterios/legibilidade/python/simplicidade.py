class Usuario:

    def __init__(self):
        self.nome = None
        self.idade = None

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
    
usuario = Usuario()
usuario.set_nome("mario da silva")
usuario.set_idade(28)
print(usuario)

usuario.comemorar_aniversario()
print(usuario)

print("é mario" if "mario" in usuario.get_nome() else "não é mario")