package padroescriacao.factory;



public class VagaCarro implements Vaga {
    @Override
    public String getDescricao() {
        return "Vaga Padrão para Carro Comum";
    }

    @Override
    public double calcularTarifa(int minutos) {
        return Math.ceil(minutos / 60.0) * 10.0;
    }
}
