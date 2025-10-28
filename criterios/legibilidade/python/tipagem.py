import json

DADOS = "/misc/ifba/workspaces/paradigmas/criterios_/escrita/python/dados.json"

def carregar_pessoas():
    carregadas, pessoas = False, []

    try:
        with open(DADOS, "r", encoding="utf-8") as arquivo:
            conteudo = json.load(arquivo)
            pessoas = conteudo["pessoas"]

            arquivo.close()

        carregadas = True
    except Exception as e:
        print(f"ocorreu um erro lendo o arquivo: {str(e)}")

    return carregadas, pessoas

if __name__ == "__main__":
    carregadas, pessoas = carregar_pessoas()

    # if len(pessoas) > 0:
    if carregadas:
        print(f"pessoas no arquivo: {pessoas}")



