package br.edu.infnet.TP2Java;

public class Consulta {
	
	private Paciente paciente;
    private double valor;

    public Consulta(Paciente paciente, double valor) {
        this.paciente = paciente;
        this.valor = valor;
    }

    public Paciente getPaciente() { return paciente; }
    public double getValor() { return valor; }

}
