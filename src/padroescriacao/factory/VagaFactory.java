package padroescriacao.factory;

public class VagaFactory {

    
    public static Vaga criarVaga(String tipo) {
        if (tipo == null) {
            return null;
        }
        
        
        if (tipo.equalsIgnoreCase("CARRO")) {
            return new VagaCarro();
        } else if (tipo.equalsIgnoreCase("MOTO")) {
            return new VagaMoto();
        }
        
        throw new IllegalArgumentException("Tipo de vaga desconhecido: " + tipo);
    }
}