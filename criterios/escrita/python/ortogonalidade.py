if __name__ == "__main__":
    numeros = [1, 2, 3, 4, 5, 6]

    resultado = [n * 2 for n in numeros if n % 2 == 0]
    print(resultado)