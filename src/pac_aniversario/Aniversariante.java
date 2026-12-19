package pac_aniversario;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class Aniversariante {
	private String nome;
	private String dataAniversario;
	private String matricula;
	private String papel;
	public Aniversariante() {
		
	}
    public Aniversariante(String nome, String dataAniversario,String matricula, String papel) {
		this.nome=nome;
		this.dataAniversario=dataAniversario;
		this.matricula=matricula;
		this.papel=papel;
	}
	public void setNome(String nome) {
		this.nome=nome;
	}
	public void setDataAniversario(String dataAniversario) {
		this.dataAniversario=dataAniversario;
	}
	public void setMatricula(String matricula) {
		this.matricula=matricula;
	}
	public void setPapel(String papel) {
		this.papel=papel;
	}
	public String getNome() {
		return this.nome;
	}
	public String getDataAniversario() {
		return this.dataAniversario;
	}
	public String getMatricula() {
		return this.matricula;
	}
	public String getPapel() {
		return this.papel;
	}
	public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("d/M/yyyy");
	public boolean verificarAniversario(int mes) {
		LocalDate dataAniversariante = LocalDate.parse(this.dataAniversario, FORMATO);
		
		int mesAniversariante=dataAniversariante.getMonthValue();
		
		return mesAniversariante==mes;
	}
	public int getDiaAniversario() {
		LocalDate data = LocalDate.parse(this.dataAniversario, FORMATO);
		int dia=data.getDayOfMonth();
		return dia;
	}
	public boolean aniversarioPassou() {
		LocalDate data = LocalDate.parse(this.dataAniversario, FORMATO);
		LocalDate hoje=LocalDate.now();
		
		LocalDate aniversarioNoAnoAtual = data.withYear(hoje.getYear());

	    return aniversarioNoAnoAtual.isBefore(hoje);
	}
}