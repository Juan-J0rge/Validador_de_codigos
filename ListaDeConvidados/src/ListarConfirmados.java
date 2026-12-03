import Usuarios.UsuarioRepository;

import java.util.List;

public class ListarConfirmados {
    public static void main(String[] args) {

        UsuarioRepository usuarioRepository = new UsuarioRepository();
        List<String> confirmados = usuarioRepository.listarConfirmados();

        System.out.println("Convidados confirmados: " + confirmados.size() + " de 50");
        for (String linha : confirmados) {
            System.out.println(linha);
        }
    }



}
