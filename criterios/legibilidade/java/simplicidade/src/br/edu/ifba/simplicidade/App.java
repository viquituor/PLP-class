package br.edu.ifba.simplicidade;

public class App {
    public static void main(String[] args) throws Exception {
        Usuario usuario = new Usuario();

        usuario.setNome("mario da silva");
        usuario.setIdade(28);
        System.out.println(usuario);

        usuario.comemorarAniversario();
        System.out.println(usuario);

        System.out.println(usuario.getNome().startsWith("mario")? "é mario" : "não é mario");
    }
}
