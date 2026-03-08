package br.edu.infnet.TP2Java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculadoraReembolsoTest {
	
	// Etapa 3
	private CalculadoraReembolso calculadora;
	
	@BeforeEach
	void setUp() {
		calculadora = new CalculadoraReembolso();
	}
	
	// Etapa 1
	@Test
    @DisplayName("Deve calcular reembolso de 70% sobre R$ 200 resultando em R$ 140")
    void deveCalcularReembolsoBasicoCorretamente() {
		
		Paciente pacienteDummy = new Paciente("Andre");
        // Setup
        double valorConsulta = 200.0;
        double percentualCobertura = 0.70; // 70% representado como decimal
        
        // Execution
        double valorReembolso = calculadora.calcularReembolsoBasico(pacienteDummy, valorConsulta, percentualCobertura);
        
        // Assertion - usando o helper
        assertValoresIguais(140.0, valorReembolso);
    }
	
	// Etapa 2
	@Test
    @DisplayName("Caso de Borda: Cobertura de 0% deve retornar R$ 0.0")
    void deveRetornarZeroQuandoCoberturaForZero() {
		
		Paciente pacienteDummy = new Paciente("Andre");
        
        // 0% de cobertura = 0.0
        double reembolso = calculadora.calcularReembolsoBasico(pacienteDummy, 200.0, 0.0);
        
        assertValoresIguais(0.0, reembolso); // usando o helper
    }

    @Test
    @DisplayName("Caso de Borda: Cobertura de 100% deve retornar o valor integral")
    void deveRetornarValorIntegralQuandoCoberturaForCemPorcento() {
    	
    	Paciente pacienteDummy = new Paciente("Andre");
        
        double reembolso = calculadora.calcularReembolsoBasico(pacienteDummy, 200.0, 1.0);
        
        assertValoresIguais(200.0, reembolso); // usando o helper
    }

    @Test
    @DisplayName("Caso de Borda: Consulta Gratuita (R$ 0.0) deve retornar reembolso zero")
    void deveRetornarZeroQuandoValorConsultaForZero() {

    	Paciente pacienteDummy = new Paciente("Andre");
        
        // Valor da consulta = 0.0 com 70% de cobertura
        double reembolso = calculadora.calcularReembolsoBasico(pacienteDummy, 0.0, 0.70);
        
        //assertEquals(0.0, reembolso, 0.0001, "Se a consulta foi de graça, não há o que reembolsar");
        assertValoresIguais(0.0, reembolso); // usando o helper
    }
    
    // Etapa 5 - agora com o helper
    @Test
    @DisplayName("Fake: Deve armazenar e recuperar consultas em memória")
    void deveArmazenarERecuperarConsultasNoFake() {
        HistoricoConsultas historicoFake = new HistoricoConsultasFake();
        
        Consulta novaConsulta = criarConsultaPadrao(300.0);
        
        historicoFake.adicionarConsulta(novaConsulta);
        
        List<Consulta> consultas = historicoFake.buscarConsultasDoPaciente(novaConsulta.getPaciente());
        assertEquals(1, consultas.size(), "Deve haver 1 consulta salva");
        
        //assertEquals(300.0, consultas.get(0).getValor(), 0.0001);
        assertValoresIguais(300.0, consultas.get(0).getValor()); // usando o helper
    }
    
    // Etapa 6
    @Test
    @DisplayName("Stub: Deve calcular reembolso usando Plano de Saúde de 50%")
    void deveCalcularReembolsoComPlanoCinquentaPorcento() {
    	
        PlanoSaude planoBasicoStub = new PlanoSaude() {
            @Override
            public double getPercentualCobertura() {
                return 0.50; 
            }
        };
        Paciente paciente = new Paciente("Andre Stub");

        double reembolso = calculadora.calcularReembolsoComPlano(paciente, planoBasicoStub, 200.0);

        //assertEquals(100.0, reembolso, 0.0001);
        assertValoresIguais(100.0, reembolso); // usando o helper
    }

    @Test
    @DisplayName("Stub: Deve calcular reembolso usando Plano de Saúde de 80%")
    void deveCalcularReembolsoComPlanoOitentaPorcento() {
     
        PlanoSaude planoPremiumStub = new PlanoSaude() {
            @Override
            public double getPercentualCobertura() {
                return 0.80;
            }
        };
        Paciente paciente = new Paciente("Andre Premium");

        double reembolso = calculadora.calcularReembolsoComPlano(paciente, planoPremiumStub, 200.0);

        //assertEquals(160.0, reembolso, 0.0001);
        assertValoresIguais(160.0, reembolso); // usando o helper
    }
    
    // Etapa 7 - agora com o helper
    @Test
    @DisplayName("Spy: Deve chamar a auditoria ao processar um reembolso")
    void deveChamarAuditoriaAoProcessarReembolso() {

        Consulta consulta = criarConsultaPadrao(200.0);
        
        PlanoSaude planoStub = () -> 0.50;
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();

        double reembolso = calculadora.processarReembolsoComAuditoria(consulta, planoStub, auditoriaSpy);

        assertEquals(100.0, reembolso, 0.0001);
        assertTrue(auditoriaSpy.isMetodoFoiChamado());
    }
    
    // Etapa 8 - agora com o helper
    @Test
    @DisplayName("Mock: Deve lançar exceção se o reembolso não for autorizado")
    void deveLancarExcecaoQuandoReembolsoNaoAutorizado() {
        // USO DO HELPER
        Consulta consulta = criarConsultaPadrao(200.0);
        
        PlanoSaude planoStub = () -> 0.50; 
        AutorizadorReembolso autorizadorMock = mock(AutorizadorReembolso.class);
        when(autorizadorMock.isAutorizado(consulta)).thenReturn(false);

        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            calculadora.processarReembolso(consulta, planoStub, autorizadorMock);
        });
        
        assertEquals("Reembolso não autorizado pelo plano!", excecao.getMessage());
    }
    
    // Etapa 11
    @Test
    @DisplayName("Regra de Teto: Deve limitar o reembolso a R$ 150 se o cálculo ultrapassar o limite")
    void deveLimitarReembolsoAoTetoDeCentoECinquentaReais() {

        Consulta consultaCara = criarConsultaPadrao(300.0);
        
        PlanoSaude planoPremiumStub = () -> 0.80; 
        
        AutorizadorReembolso autorizadorMock = mock(AutorizadorReembolso.class);
        when(autorizadorMock.isAutorizado(consultaCara)).thenReturn(true);

        double reembolso = calculadora.processarReembolso(consultaCara, planoPremiumStub, autorizadorMock);

        assertValoresIguais(150.0, reembolso);
    }
    
    // Etapa 12
    @Test
    @DisplayName("Integração: Deve processar reembolso completo validando todos os componentes")
    void deveProcessarReembolsoCompletoComTodosOsDubles() {

        Consulta consulta = criarConsultaPadrao(200.0);
        
        PlanoSaude planoStub = () -> 0.70; 
        
        AutorizadorReembolso autorizadorMock = mock(AutorizadorReembolso.class);
        when(autorizadorMock.isAutorizado(consulta)).thenReturn(true);

        double reembolso = calculadora.processarReembolso(consulta, planoStub, autorizadorMock);

        assertValoresIguais(140.0, reembolso);
        
        verify(autorizadorMock, times(1)).isAutorizado(consulta);
    }
    
    // Etapa 9
    private Consulta criarConsultaPadrao(double valor) {
        Paciente pacientePadrao = new Paciente("Paciente Padrão");
        return new Consulta(pacientePadrao, valor);
        
    }
    
    // Etapa 10
    private void assertValoresIguais(double valorEsperado, double valorAtual) {
        // Usa o assertEquals do próprio JUnit por baixo dos panos, mas fixando o delta em 0.01
        assertEquals(valorEsperado, valorAtual, 0.01, 
            "Os valores deveriam ser iguais com tolerância de 1 centavo.");
    }
    
}
