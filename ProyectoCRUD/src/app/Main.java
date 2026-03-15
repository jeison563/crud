package app;

import dao.UsuarioDAO;
import model.Usuario;

public class Main {

    public static void main(String[] args) {

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = new Usuario(0,"jeison","jeison@mail.com");

        dao.insertar(usuario);

        dao.listar().forEach(u ->
                System.out.println(u.getId()+" "+u.getNombre()+" "+u.getEmail())
        );

    }
}