from functools import reduce

def criar_lista_de_compras():
    lista = {
        "manga": 4,
        "banana": 12,
        "laranja": 12,
        "melancia": 1
    }

    return lista

def imprimir_lista(lista):
    for fruta, quantidade in lista.items():
        print(f"vou comprar {quantidade} unidade(s) de {fruta}")


def somar_quantidade(lista):
    quantidade = reduce(lambda acumulador, q: acumulador + q, lista.values())

    return quantidade

def filtrar(lista, filtro):
    filtrada = dict(filter(lambda item: filtro in item[0], lista.items()))

    return filtrada

if __name__ == "__main__":
    lista = criar_lista_de_compras()
    imprimir_lista(lista)

    quantidade = somar_quantidade(lista)
    print(f"quantidade total de itens = {quantidade}")

    lista = filtrar(lista, "ana")
    imprimir_lista(lista)