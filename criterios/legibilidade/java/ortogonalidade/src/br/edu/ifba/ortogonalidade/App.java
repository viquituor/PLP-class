package br.edu.ifba.ortogonalidade;

import java.util.HashMap;
import java.util.Map;

public class App {

    private static Usuario criarUsuario(String nome, int idade) {
        return new Usuario(nome, idade);
    }

    private static Integer criarId(Usuario usuario) {
        return (usuario.getNome() + "." + usuario.getIdade()).hashCode();
    }

    public static void main(String[] args) throws Exception {
        // Map -> Dicionario
        // TAD -> TIPO ABSTRATO DE DADOS
        Map<Integer, Usuario> usuarios = new HashMap<>();

        Usuario mario = criarUsuario("mario da silva", 28);
        Integer id1 = criarId(mario);
        usuarios.put(id1, mario);

        Usuario maria = criarUsuario("maria da silva", 32);
        Integer id2 = criarId(maria);
        usuarios.put(id2, maria);

        Usuario jose = criarUsuario("josé da silva", 26);
        Integer id3 = criarId(jose);
        usuarios.put(id3, jose);

        System.out.println(usuarios);

        Usuario usuario = usuarios.get(id2);
        System.out.println(usuario);

        usuarios.remove(id1);
        System.out.println(usuarios);
    }
}
