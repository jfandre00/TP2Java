package br.edu.infnet.TP2Java;

import java.util.List;

public interface HistoricoConsultas {
	
	void adicionarConsulta(Consulta consulta);
    List<Consulta> buscarConsultasDoPaciente(Paciente paciente);

}
