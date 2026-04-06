package test.padroescriacao.factory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import padroescriacao.factory.Vaga;
import padroescriacao.factory.VagaFactory;
import padroescriacao.factory.VagaCarro;
import padroescriacao.factory.VagaMoto;


class VagaFactoryTest {

    @Test
    public void deveCriarVagaDeCarro() {
        // criar uma vaga de carro
        Vaga vaga = VagaFactory.criarVaga("CARRO");
        
        System.out.println("Solicitado: CARRO. Recebido: " + vaga.getDescricao());

        
        assertNotNull(vaga);
        assertTrue(vaga instanceof VagaCarro); 
        assertEquals("Vaga Padrão para Carro Comum", vaga.getDescricao());
    }

    @Test
    public void deveCriarVagaDeMoto() {
        Vaga vaga = VagaFactory.criarVaga("MOTO");
        
        System.out.println("Solicitado: MOTO. Recebido: " + vaga.getDescricao());

        assertNotNull(vaga);
        assertTrue(vaga instanceof VagaMoto);
        assertEquals("Vaga para Motocicleta (menor tarifa)", vaga.getDescricao());
    }

    @Test
    public void deveLancarExcecaoParaTipoInvalido() {
        
        try {
            VagaFactory.criarVaga("CAMINHÃO");
            fail("Deveria ter lançado uma exceção para tipo inválido");
        } catch (IllegalArgumentException e) {
            
            System.out.println("Erro capturado como esperado: " + e.getMessage());
        }
    }
}