package br.edu.infnet.TP2Java;

public class AuditoriaSpy implements Auditoria {

	private boolean metodoFoiChamado = false;
    private int quantidadeDeChamadas = 0;
    private Consulta consultaRegistrada = null;

    @Override
    public void registrarConsulta(Consulta consulta) {
        this.metodoFoiChamado = true;
        this.quantidadeDeChamadas++;
        this.consultaRegistrada = consulta;
    }

    public boolean isMetodoFoiChamado() { return metodoFoiChamado; }
    public int getQuantidadeDeChamadas() { return quantidadeDeChamadas; }
    public Consulta getConsultaRegistrada() { return consultaRegistrada; }
}