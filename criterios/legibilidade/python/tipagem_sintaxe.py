DIVISOR = 20.0

# TIPAGEM EM PYTHON: FORTE, DINÂMICA e IMPLÍCITA
def somar(a, b):
    resultado = a + b

    return resultado

def dividir(a):
    resultado = a / DIVISOR

    return resultado

def somar_dividir(a, b):
    soma = somar(a, b)
    divisao = dividir(a)

    return soma, divisao

if __name__ == "__main__":
    resultado = somar(4, 5)
    print(f"resultado da soma: {resultado}")

    resultado = dividir(23)
    print(f"resultado da divisão: {resultado}")

    soma, divisao = somar_dividir(4, 10)
    print(f"resultado (soma/divisão): {soma}, {divisao}")