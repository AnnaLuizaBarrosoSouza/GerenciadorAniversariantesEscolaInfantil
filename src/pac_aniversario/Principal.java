package pac_aniversario;

import java.util.List;
import java.util.Arrays;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.regex.Pattern;

public class Principal {
	public static void main(String[] args) {
		System.out.printf("\nBoas-vindas!");
		System.out.printf("\n== ATENÇÃO: este programa necessita que o dispositivo esteja com a data correta. Verifique se essa informação coincide antes de usar.\n ===");
		Lista_Aniversariantes listaA=new Lista_Aniversariantes();
		Scanner leitor= new Scanner(System.in);
		
		menu(listaA,leitor);
		
		System.out.printf("\nAté logo!");
		leitor.close();
	}
	public static int pegarInteiro_DeUmaN(int n,Scanner leitor) {
		String entrada=leitor.nextLine();
		String intervalo=String.format("[1-%d]", n);
		if(!entrada.matches(intervalo)) {
			System.out.printf("\nInsira um numero de 1-%d", n);
			return 0;
		}
		int inteiro=(int) Integer.parseInt(entrada);
		return inteiro;	
	}
	public static void menu(Lista_Aniversariantes l, Scanner leitor) {
		int op=0, limite=7;
		Arquivo_Aniversariantes arq=new Arquivo_Aniversariantes();
		l.passarAlunosDeAno();
		do {
			System.out.printf("\nO que deseja?"+
					"\n1- Adicionar aniversariante"+
					"\n2- Buscar aniversariante"+
					"\n3- Exibir aniversariantes em certo mes"+
					"\n4- Criar arquivo com aniversariantes em certo mes"+
					"\n5- Alterar dados de aniversariante"+
					"\n6- Remover aniversariante" +
					"\n7- Sair\n"
					);
			op=pegarInteiro_DeUmaN(limite, leitor);
			if(op==0) continue;
			
			String matricula="",nome="";
			int mes=0;
			switch(op) {
				case 1:executarCadastro(l, leitor); break;
				case 2: System.out.printf("\nAtencao: Nao use acentos!"); nome=obterString("nome", leitor); buscarAniversariante(l, nome); break;
				case 3: mes=validarMes(leitor); l.exibir_AniversariantesNoMes(mes); break;
				case 4: mes=validarMes(leitor); arq.imprimir_AniversariantesNoMes(l, mes); System.out.printf("\n\tArquivo criado!"); break;
				case 5: matricula=obterMatricula(leitor); alterarAniversariante(l, matricula, leitor);  break;
				case 6: matricula=obterMatricula(leitor); removerAniversariante(l, matricula); break;
				case 7: System.out.printf("\nTerminando sessão...");	break;
			}
			}while(op!=limite);
	}
	private static void executarCadastro(Lista_Aniversariantes l, Scanner leitor) {
	    int op=0;
	    do {
	        System.out.printf("\nDeseja adicionar:" +
	                "\n1-Aluno" +
	                "\n2-Servidor\n");
	        op = pegarInteiro_DeUmaN(2, leitor);
	    } while(op==0);

	    if(op==1) {
	        Aluno aluno = obterAluno(l, leitor);
	        l.adionarAluno(aluno);
	        l.adicionarItem(aluno);
	    }else{
	        Aniversariante a = obterServidor(l, leitor);
	        l.adicionarItem(a);
	        l.adicionarServidor(a);
	    }
	    System.out.printf("\n\tItem adicionado!");
	}
	public static int validarMes(Scanner leitor) {
		int mesInt=0;
		boolean mesValido;
		do {
			mesValido=true;
			String mes=obterString("mes a conferir", leitor);
			if(mes==null || !(mes.matches("[0-9]\\d*$")))
				mesValido=false;
			else{
				mesInt=Integer.parseInt(mes);
				if(mesInt<1 || mesInt>12) mesValido=false;
			}
			if(!mesValido) System.out.printf("\n\tErro: insira um NÚMERO inteiro de 1 a 12!");
		}while(!mesValido);
		return mesInt;
	}
	public static String obterString(String nome, Scanner leitor) {
		System.out.printf("\nForneca o(a) %s: ",nome);
		String string=leitor.nextLine();
		
		return string;	
	}
	private static final Pattern REGEX_DATA = Pattern.compile(
			"^(0?[1-9]|[12][0-9]|3[01])/(0?[1-9]|1[0-2])/\\d{4}$"
			);

	public static String validarData(Scanner leitor) {
		String dataA="";
		boolean entradaValida;
		do {
			entradaValida=true;
			System.out.printf("\nUse o formato dd/mm/aaaa.");
			dataA=obterString("data de aniversario",leitor);
			if (dataA == null || !REGEX_DATA.matcher(dataA).matches()){
				entradaValida=false;
			}else{

			String[] camposData = dataA.split("/");
		    int dia = Integer.parseInt(camposData[0]),
		    mes = Integer.parseInt(camposData[1]),
		    ano = Integer.parseInt(camposData[2]);
		        
		    YearMonth yearMonth = YearMonth.of(ano, mes);
		    if(dia < 1 || dia > yearMonth.lengthOfMonth()) {
		    	entradaValida=false;
		    }else {
		    	LocalDate hoje=LocalDate.now();
				
				int anoAtual=hoje.getYear();
				if(ano<1900 || ano>anoAtual) entradaValida=false;
		    }
			}
		    if(!entradaValida) System.out.printf("\n\tErro: data invalida! Atente-se ao formato e ao seu intervalo.");
		}while(!entradaValida);
		return dataA;
	}
	public static String obterMatricula(Scanner leitor) {
		String matricula="";
		boolean entradaValida=true;
		matricula=obterString("matrícula",leitor);
		if(!matricula.matches("[0-9]+")) {
			entradaValida=false;
		}else{
		
		long matNumero=(long) Long.parseLong(matricula);
		if(matNumero<1000) entradaValida=false;
		}
		 if(entradaValida) { return matricula;
		 }else return null;
	}
	public static String validarMatricula(Lista_Aniversariantes l, Scanner leitor) {
		String matricula="";
		boolean entradaValida;
		do {
			entradaValida=true;
			matricula=obterMatricula(leitor);
			 if(matricula==null) { entradaValida=false;
			 }else {
				if(l.buscarItem(matricula)!=null) entradaValida=false;
			 }
			if(!entradaValida) System.out.printf("\n\tErro: matricula invalida! Atente-se ao formato NUMERICO de 4 ou mais digitos e o caráter unico desse dado.");
		}while(!entradaValida);
		return matricula;
	}
	public static String validarAnoEscolar(Scanner leitor){
		String ano="";
		boolean entradaValida;
		do {
			entradaValida=true;
			String[] anos= {"M1","M2","P1","P2"};
			System.out.printf("\nAnos escolares disponiveis:");
			for(String p : anos) System.out.printf("\n. %s",p);
			
			ano=obterString("ano escolar",leitor);
			
			boolean contem = Arrays.asList(anos).contains(ano);
			if(!contem) {
				entradaValida=false;
			}
			
			if(!entradaValida) System.out.printf("\n\tErro: ano invalido! Escolha um entre os listados.");
		}while(!entradaValida);
		return ano;
	}
	public static Aniversariante obterAniversariante(Lista_Aniversariantes l, Scanner leitor) {
		String nome=obterString("nome",leitor);
		
		String dataA=validarData(leitor);
		
		String matricula= validarMatricula(l, leitor);
		
		String papel="";
		
		Aniversariante novoA=new Aniversariante(nome,dataA,matricula,papel);
		
		return novoA;
	}
	public static Aluno obterAluno(Lista_Aniversariantes l, Scanner leitor) {
		Aniversariante a=obterAniversariante(l,leitor);
		String ano=validarAnoEscolar(leitor);
		Aluno novoAluno=new Aluno(a.getNome(),a.getDataAniversario(),a.getMatricula(),"Aluno",ano);
		return novoAluno;
	}
	public static Aniversariante obterServidor(Lista_Aniversariantes l, Scanner leitor) {
		Aniversariante novoServidor=obterAniversariante(l, leitor);
		novoServidor.setPapel("Servidor");
		return novoServidor;
	}
public static void buscarAniversariante(Lista_Aniversariantes l, String nome) {
		System.out.printf("\n\tBuscando itens com o nome %s...",nome);
		List<Aniversariante> lista=l.getLista();
		boolean haItens=false;
		System.out.printf("\n\tNome\t\t\t\t\t\t\tData de Aniversario\tMatricula\tPapel");
		for(Aniversariante a : lista) {
			if(a.getNome().contains(nome)) {
				haItens=true;
				System.out.printf("\n\t%40s\t\t%10s\t\t%9s\t\t%s", a.getNome(),	
						 a.getDataAniversario(),
						 a.getMatricula(),
						 a.getPapel());
			}
		}
		if(!haItens) System.out.printf("\n\tAniversariante não foi encontrado.");
}
public static void removerAniversariante(Lista_Aniversariantes l, String matricula) {
	Aniversariante a=null;
	if(matricula!=null) a= l.buscarItem(matricula);
	if(a!=null) {
		System.out.printf("\n\tItem de nome %s, matrícula %s removido!",a.getNome(),a.getMatricula());
		l.removerItem(matricula);
	}else {
		System.out.printf("\n\tAniversariante não foi encontrado.");
	}
}
public static void alterarAniversariante(Lista_Aniversariantes l,String matricula_antigoItem, Scanner leitor) {
	Aniversariante antigoItem=null;
	if(matricula_antigoItem!=null) antigoItem=l.buscarItem(matricula_antigoItem);
	if(antigoItem!=null) {
		System.out.printf("\nForneca os novos dados para %s, %s",antigoItem.getNome(),antigoItem.getMatricula());
		String papel=antigoItem.getPapel();
		int op=0;
		boolean eAluno=papel.equals("Aluno");
		int limite= eAluno ? 5:4;
					do {
						System.out.printf("\nO que deseja alterar?"+
								"\n1- Nome"+
								"\n2- Data de aniversario"+
								"\n3- Matricula"+
								 (eAluno ? "\n4- Ano escolar" : "") +
					             "\n" + (eAluno ? "5" : "4") + "- Terminar alterações\n");
						op=pegarInteiro_DeUmaN(limite, leitor);
						if(op==0) continue;
						
						String novoDado="";
						switch(op) {
						case 1: novoDado=obterString("nome",leitor); break;
						case 2: novoDado=validarData(leitor); break;
						case 3: novoDado=validarMatricula(l, leitor); break;
						case 4:
			                    if(eAluno) novoDado = validarAnoEscolar(leitor); 
			                    break;
			            }
			            
			            if(eAluno) l.alterarAluno((Aluno) antigoItem, novoDado, op);
			            else l.alterarItem(antigoItem, novoDado, op);
					}while(op!=limite);		
		System.out.printf("\n\tAniversariante alterado!");	
	}else {
		System.out.printf("\n\tAniversariante não existe na lista.");
		
	}
}
}