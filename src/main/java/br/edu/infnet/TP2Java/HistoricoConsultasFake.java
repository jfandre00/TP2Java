package br.edu.infnet.TP2Java;

import java.util.ArrayList;
import java.util.List;

public class HistoricoConsultasFake implements HistoricoConsultas {

	// Simulando um banco de dados que armazena as consultas
	private List<Consulta> bancoDeDadosEmMemoria = new ArrayList<>();

    @Override
    public void adicionarConsulta(Consulta consulta) {
        bancoDeDadosEmMemoria.add(consulta);
    }

    @Override
    public List<Consulta> buscarConsultasDoPaciente(Paciente paciente) {
        List<Consulta> resultado = new ArrayList<>();
        // Busca todas as consultas que pertencem ao paciente que passamos como parâmetro
        for (Consulta c : bancoDeDadosEmMemoria) {
            if (c.getPaciente().equals(paciente)) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}
