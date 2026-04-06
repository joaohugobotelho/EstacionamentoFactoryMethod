package padroescriacao.factory;
public class VagaMoto implements Vaga {
    @Override
    public String getDescricao() {
        return "Vaga para Motocicleta (menor tarifa)";
    }

    @Override
    public double calcularTarifa(int minutos) {
        
        return Math.ceil(minutos / 60.0) * 5.0;
    }
}