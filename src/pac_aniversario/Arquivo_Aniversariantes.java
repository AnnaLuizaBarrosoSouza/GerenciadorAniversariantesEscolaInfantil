package pac_aniversario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Arquivo_Aniversariantes {
	private Path caminho_ArqLeitura_Alunos;
	private Path caminho_ArqLeitura_Servidores;
	private Path caminho_ArqLeitura_AnoDeUltimaAtualizacao;
	private Path caminho_ArqImpressao;
	public Arquivo_Aniversariantes() {
		this.caminho_ArqLeitura_Alunos=Path.of("src","dados","Aniversariantes_Teste_Alunos.txt");
		this.caminho_ArqLeitura_Servidores=Path.of("src","dados","Aniversariantes_Teste_Servidores.txt");
		this.caminho_ArqLeitura_AnoDeUltimaAtualizacao=Path.of("src","dados", "ano_UltimaAtualizacao.txt");
		this.caminho_ArqImpressao=Path.of("src","dados","Aniversariantes_no_mes.txt");
	}
	public ArrayList<Aniversariante> ler_Arquivo_Servidores() {
		Path caminhoArquivo=caminho_ArqLeitura_Servidores;
		ArrayList<Aniversariante> lista_Servidores= new ArrayList<Aniversariante>();
		try {
			List<String> linhas=Files.readAllLines(caminhoArquivo);
			for(String linha : linhas) {
				String[] campos=linha.split(",");
				if(campos.length==4) {
					Aniversariante a=new Aniversariante(campos[0],campos[1],campos[2],campos[3]);
					lista_Servidores.add(a);
				}
			}
			return lista_Servidores;
		}catch(IOException erro) {
			System.out.printf("\nErro: arquivo de Servidores não existe para o caminho fornecido!");
			return lista_Servidores;
		}
	}
	public ArrayList<Aluno> ler_Arquivo_Alunos() {
		Path caminhoArquivo=caminho_ArqLeitura_Alunos;
		ArrayList<Aluno> lista_Alunos= new ArrayList<Aluno>();
		try {
			List<String> linhas=Files.readAllLines(caminhoArquivo);
			for(String linha : linhas) {
				String[] campos=linha.split(",");
				if(campos.length==5) {
					Aluno a=new Aluno(campos[0],campos[1],campos[2],campos[3],campos[4]);
					lista_Alunos.add(a);
				}
			}
			return lista_Alunos;
		}catch(IOException erro) {
			System.out.printf("\nErro: arquivo de Alunos não existe para o caminho fornecido!");
			return lista_Alunos;
		}
	}
	public int ler_ultimoAnoDeAtualizacao() {
		 Path caminho =caminho_ArqLeitura_AnoDeUltimaAtualizacao;

	        try {
	            String primeiraLinha = Files.readAllLines(caminho).get(0);
	            int ano=(int) Integer.parseInt(primeiraLinha);
	            return ano;
	        } catch (IOException e) {
	        	System.out.printf("\nErro: arquivo de Ultimo Ano de Atualizacao não existe para o caminho fornecido!");
	        	return -1;
	        }
	}
	public void guardar_ultimoAnoDeAtualizacao(Lista_Aniversariantes listaA) {
		ArrayList<String> linhas= new ArrayList<String>();
		String linha=String.valueOf(listaA.getultimaAtualizacao());
		linhas.add(linha);
		escrever_Arquivo(caminho_ArqLeitura_AnoDeUltimaAtualizacao, linhas);
	}
	public void escrever_Arquivo(Path caminho, List<String> linhas) {
		try {
			Files.write(caminho,linhas);
		}catch(IOException erro) {
			System.out.printf("\nErro: não foi possível escrver no arquivo por"+
			"\n. acesso negado;" +
			"\n. arquivo aberto em outro canal; ou" +
			"\n. pouco armazenamento.");
		}
	}
	public void guardar_Arquivo_Servidores(Lista_Aniversariantes listaA) {
		ArrayList<String> linhas= new ArrayList<String>();
		for(Aniversariante a : listaA.getLista_Servidores()) {
			String linha = a.getNome() + ","
						 + a.getDataAniversario() + ","
						 + a.getMatricula() + ","
						 + a.getPapel();
			linhas.add(linha);
		}
		
		Path caminhoArquivo=caminho_ArqLeitura_Servidores;
		escrever_Arquivo(caminhoArquivo, linhas);
	}
	public void guardar_Arquivo_Alunos(Lista_Aniversariantes listaA) {
		ArrayList<String> linhas= new ArrayList<String>();
		for(Aluno a : listaA.getLista_Alunos()) {
			String linha = a.getNome() + ","
						 + a.getDataAniversario() + ","
						 + a.getMatricula() + ","
						 + a.getPapel()+ ","
						 + a.getAnoEscolar();
			linhas.add(linha);
		}
		
		Path caminhoArquivo=caminho_ArqLeitura_Alunos;
		escrever_Arquivo(caminhoArquivo, linhas);
	}
	public void imprimir_AniversariantesNoMes(Lista_Aniversariantes listaA, int mes) {
		ArrayList<Aniversariante> aNoMes=listaA.Lista_AniversariantesNoMes(mes);
		ArrayList<String> linhas= new ArrayList<String>();
		String data = String.format("\tMes conferido: %d",mes);
		linhas.add(data);
		String cabecalho = String.format("\tNome\t\t\t\t\t\tData de Aniversario\t\tMatricula\t\tPapel");
		linhas.add(cabecalho);
		for(Aniversariante a : aNoMes) {
			String linha ="";
			String sinal=listaA.verificarAniversarioPassou(a);
				linha =String.format("\t%s%40s\t\t%10s\t\t%9s\t\t%s",sinal,a.getNome(),	
						 a.getDataAniversario(),
						 a.getMatricula(),
						 a.getPapel());
			linhas.add(linha);
		}
		
		Path caminhoArquivo=caminho_ArqImpressao;
		escrever_Arquivo(caminhoArquivo, linhas);
	}
}