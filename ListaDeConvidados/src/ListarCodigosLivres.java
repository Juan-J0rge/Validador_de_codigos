import Codigos.CodigosRepository;

import java.util.List;

public class ListarCodigosLivres {
    public static void main(String[] args) {
        CodigosRepository codigosRepository = new CodigosRepository();
        List<String> livres = codigosRepository.listarLivres();
        System.out.println("Codigos livres: " + livres.size() + " de 50");
        for (String codigos : livres) {
            System.out.println(codigos);
        }
    }
}
