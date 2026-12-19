package pac_aniversario;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.Iterator;

public class Lista_Aniversariantes {
	private int ultimaAtualizacao=0;
	private ArrayList<Aniversariante> lista;
	private ArrayList<Aluno> lista_Alunos;
	private ArrayList<Aniversariante> lista_Servidores;
	private Arquivo_Aniversariantes arq;
	public Lista_Aniversariantes() {
		this.arq=new Arquivo_Aniversariantes();
		this.ultimaAtualizacao=arq.ler_ultimoAnoDeAtualizacao();
		this.lista=new ArrayList<Aniversariante>();
		this.lista_Alunos=new ArrayList<Aluno>();
		this.lista_Servidores=new ArrayList<Aniversariante>();
		
		ArrayList<Aniversariante> lista_Arquivo_Servidores=this.arq.ler_Arquivo_Servidores();
		if(lista_Arquivo_Servidores!=null) {
			this.lista_Servidores=lista_Arquivo_Servidores;
			this.lista.addAll(lista_Arquivo_Servidores);
		}
		
		ArrayList<Aluno> lista_Arquivo_Alunos=this.arq.ler_Arquivo_Alunos();
		if(lista_Arquivo_Alunos!=null) {
			this.lista_Alunos=lista_Arquivo_Alunos;
			this.lista.addAll(lista_Arquivo_Alunos);
		}
	}
	public int getultimaAtualizacao() {
		return this.ultimaAtualizacao;
	}
	public void setltimaAtualizacao(int ultimaAtualizacao) {
		this.ultimaAtualizacao=ultimaAtualizacao;
	}
	public List<Aniversariante> getLista_Servidores(){
		return Collections.unmodifiableList(lista_Servidores);
	}
	public List<Aniversariante> getLista(){
		return Collections.unmodifiableList(lista);
	}
	public List<Aluno> getLista_Alunos(){
		return Collections.unmodifiableList(lista_Alunos);
	}
	public Aniversariante buscarItem(String matricula) {
		for(Aniversariante a : lista) {
			if(a.getMatricula().equals(matricula)) return a;
		}
		return null;
	}
	public Aluno buscarAluno(String matricula) {
		for(Aluno a : lista_Alunos) {
			if(a.getMatricula().equals(matricula)) return a;
		}
		return null;
	}
	public void adicionarItem(Aniversariante item) {
		lista.add(item);
	}
	public void adionarAluno(Aluno aluno) {
		lista_Alunos.add(aluno);
		arq.guardar_Arquivo_Alunos(this);
	}
	public void adicionarServidor(Aniversariante servidor) {
		lista_Servidores.add(servidor);
		arq.guardar_Arquivo_Servidores(this);
	}
	public boolean removerItem(String matricula) {
		Aniversariante item=buscarItem(matricula);
		
		if(item==null) return false;
		
		if(item.getPapel().equals("Aluno")){
			item=buscarAluno(matricula);
			lista_Alunos.remove(item);
			arq.guardar_Arquivo_Alunos(this);
		}else{
			lista_Servidores.remove(item);
			arq.guardar_Arquivo_Servidores(this);
		}
		lista.remove(item);
		
		return true;
	}
	public void alterarItem(Aniversariante antigoItem, String novoDado, int op) {
		switch(op) {
		case 1: antigoItem.setNome(novoDado); break;
		case 2: antigoItem.setDataAniversario(novoDado); break;
		case 3: antigoItem.setMatricula(novoDado); break;
		}
		this.arq.guardar_Arquivo_Servidores(this);
	}
	public void alterarAluno(Aluno antigoItem, String novoDado, int op) {
		switch(op) {
		case 1: antigoItem.setNome(novoDado); break;
		case 2: antigoItem.setDataAniversario(novoDado); break;
		case 3: antigoItem.setMatricula(novoDado); break;
		case 4: antigoItem.setAnoEscolar(novoDado); break;
		}
		this.arq.guardar_Arquivo_Alunos(this);
	}
	public void passarAlunosDeAno() {
		DateTimeFormatter FORMATO=Aniversariante.FORMATO;
		LocalDate hoje=LocalDate.now();
		int anoAtual=hoje.getYear();
		String dataLimite_String=String.format("31/12/%d",anoAtual);
		LocalDate dataLimite = LocalDate.parse(dataLimite_String, FORMATO);
		
		if(this.ultimaAtualizacao==-1)return;
		if(hoje.equals(dataLimite) && hoje.getYear()!=this.ultimaAtualizacao) {
			Iterator<Aluno> it = lista_Alunos.iterator();

			while (it.hasNext()) {
			    Aluno a = it.next();

			    if (a.getAnoEscolar().equals("M1"))
			        a.setAnoEscolar("M2");
			    else if (a.getAnoEscolar().equals("M2"))
			        a.setAnoEscolar("P1");
			    else if (a.getAnoEscolar().equals("P1"))
			        a.setAnoEscolar("P2");
			    else if (a.getAnoEscolar().equals("P2")) {
			        lista.remove(a);   
			        it.remove();       
			    }
			}
			this.arq.guardar_Arquivo_Alunos(this);
			this.ultimaAtualizacao=hoje.getYear();
			this.arq.guardar_ultimoAnoDeAtualizacao(this);
		}
	}
	public ArrayList<Aniversariante> Lista_AniversariantesNoMes(int mes) {
		ArrayList<Aniversariante> aNoMes= new ArrayList<Aniversariante>();
		for(Aniversariante a : lista) {
			if(a.verificarAniversario(mes)) aNoMes.add(a);
		}
		
		if(aNoMes.isEmpty()) {
			System.out.printf("\n\tNinguem faz aniversario nesse mês. :(");
			return null;
		}
		
		for(int i=0;i<aNoMes.size()-1;i++) {
			boolean flag=false;
			for(int j=0;j<aNoMes.size()-1-i;j++) {
				if(aNoMes.get(j).getDiaAniversario()>aNoMes.get(j+1).getDiaAniversario()) {
					Aniversariante aux=aNoMes.get(j);
					aNoMes.set(j, aNoMes.get(j+1));
					aNoMes.set(j+1,aux);
					flag=true;
				}
			}
			if(!flag) break;
		}
		return aNoMes;
	}
	public String verificarAniversarioPassou(Aniversariante a) {
		if(a.aniversarioPassou()) return "(X)";
		else return "( )";
	}
	public void exibir_AniversariantesNoMes(int mes) {
		ArrayList<Aniversariante> aNoMes= Lista_AniversariantesNoMes(mes);
		if(aNoMes!=null) {
		System.out.printf("\n\tNome\t\t\t\t\t\t\tData de Aniversario\t\tMatricula\t\tPapel");
			for(Aniversariante a : aNoMes) {
			String sinal=verificarAniversarioPassou(a);
				System.out.printf("\n\t%s%40s\t\t%10s\t\t\t%9s\t\t%s",sinal, a.getNome(),	
						 a.getDataAniversario(),
						 a.getMatricula(),
						 a.getPapel());
			}
		}
	}
}