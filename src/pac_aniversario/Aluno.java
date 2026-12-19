package pac_aniversario;

public class Aluno extends Aniversariante{
	private String anoEscolar;
	public Aluno() {}
	public Aluno(String nome, String dataAniversario,String matricula, String papel, String anoEscolar) {
		super(nome,dataAniversario,matricula,papel);
		this.anoEscolar=anoEscolar;
	}
	public String getAnoEscolar() {
		return this.anoEscolar;
	}
	public void setAnoEscolar(String anoEscolar) {
		this.anoEscolar=anoEscolar;
	}
}