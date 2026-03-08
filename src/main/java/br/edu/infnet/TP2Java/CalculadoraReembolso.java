package br.edu.infnet.TP2Java;

public class CalculadoraReembolso {
	public double calcularReembolsoBasico(Paciente paciente, double valorConsulta, double percentualCobertura) {

        return valorConsulta * percentualCobertura;
    }
	
	public double calcularReembolsoComPlano(Paciente paciente, PlanoSaude plano, double valorConsulta) {

        return valorConsulta * plano.getPercentualCobertura();
	}
	
	public double processarReembolsoComAuditoria(Consulta consulta, PlanoSaude plano, Auditoria auditoria) {
	        
        double valorReembolso = consulta.getValor() * plano.getPercentualCobertura();
        
        auditoria.registrarConsulta(consulta);
        
        return valorReembolso;

	}
	
	// Atualizado na etapa 11
	public double processarReembolso(Consulta consulta, PlanoSaude plano, AutorizadorReembolso autorizador) {
        
        if (!autorizador.isAutorizado(consulta)) {
            throw new IllegalArgumentException("Reembolso não autorizado pelo plano!");
        }
        
        double valorCalculado = consulta.getValor() * plano.getPercentualCobertura();
        
        // Regra do teto
        return Math.min(valorCalculado, 150.0);
    }
	
}
