package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapTeste {

	public static void main(String[] args) {

		// ========================================
		// MAP - CIDADE / ALUNO
		// ========================================

		Map<String, String> alunoPorCidade = new HashMap<>();
		alunoPorCidade.put("Paris", "Alberto Silva");
		alunoPorCidade.put("Tóquio", "Anna Borges");
		alunoPorCidade.put("Nova York", "Artur Sousa");
		alunoPorCidade.put("Londres", "Artur Rezende");
		alunoPorCidade.put("Roma", "Bernardo Ramos");
		alunoPorCidade.put("Sydney", "Brice Roduit");
		alunoPorCidade.put("Dubai", "Bruno Vieira");
		alunoPorCidade.put("Barcelona", "Caio Araújo");
		alunoPorCidade.put("Amsterdam", "Carlos Oliveira");
		alunoPorCidade.put("Lisboa", "Daniel Oliveira");
		alunoPorCidade.put("Praga", "Diego Ratti");
		alunoPorCidade.put("Viena", "Diogo Medeiros");
		alunoPorCidade.put("Berlim", "Eduardo Losso");
		alunoPorCidade.put("Madrid", "Eduardo Facchini");
		alunoPorCidade.put("Atenas", "Erick Moraes");
		alunoPorCidade.put("Cairo", "Estevão Sirqueira");
		alunoPorCidade.put("Istambul", "Felipe Gomes");
		alunoPorCidade.put("Bangkok", "Felipe Correa");
		alunoPorCidade.put("Singapura", "Gabriel Barboza");
		alunoPorCidade.put("Hong Kong", "Gabriel Santos");
		alunoPorCidade.put("Seul", "Geovana Trigueiro");
		alunoPorCidade.put("Pequim", "Guilherme Patrão");
		alunoPorCidade.put("Xangai", "Gustavo Chaves");
		alunoPorCidade.put("Mumbai", "Hendrick Gonçalves");
		alunoPorCidade.put("Delhi", "Ibrahim Neto");
		alunoPorCidade.put("Cidade do Cabo", "Igor Santos");
		alunoPorCidade.put("Marrakech", "Isaac Nascimento");
		alunoPorCidade.put("Buenos Aires", "João Norte");
		alunoPorCidade.put("Santiago", "João Junior");
		alunoPorCidade.put("Lima", "João Weyll");
		alunoPorCidade.put("Cidade do México", "João Cordeiro");
		alunoPorCidade.put("Toronto", "José Gama");
		alunoPorCidade.put("Vancouver", "Julia Santos");
		alunoPorCidade.put("Chicago", "Karina Gomes");
		alunoPorCidade.put("Los Angeles", "Lara Brandão");
		alunoPorCidade.put("San Francisco", "Laura Jubé");
		alunoPorCidade.put("Miami", "Leonardo Arantes");
		alunoPorCidade.put("Las Vegas", "Lidiano Santos");
		alunoPorCidade.put("Honolulu", "Lucas Silva");
		alunoPorCidade.put("Rio de Janeiro", "Luís Almeida");
		alunoPorCidade.put("São Paulo", "Luiz Romero");
		alunoPorCidade.put("Salvador", "Luiz Mattos");
		alunoPorCidade.put("Veneza", "Maraiza Reis");
		alunoPorCidade.put("Florença", "Marcel Lima");
		alunoPorCidade.put("Milão", "Marcelo Dionizio");
		alunoPorCidade.put("Nápoles", "Maria Ribeiro");
		alunoPorCidade.put("Dublin", "Matheus Santos");
		alunoPorCidade.put("Edimburgo", "Nickolas Ferraz");
		alunoPorCidade.put("Copenhague", "Rafaelo Rondon");
		alunoPorCidade.put("Estocolmo", "Rodrigo Rozani");
		alunoPorCidade.put("Oslo", "Rodrigo Wagner");
		alunoPorCidade.put("Helsinque", "Stephanie Pinho");
		alunoPorCidade.put("Reykjavik", "Thiago Oliveira");
		alunoPorCidade.put("Bruxelas", "Thiago Miorelli");
		alunoPorCidade.put("Genebra", "Uanderson Bueno");
		alunoPorCidade.put("Zurique", "Wallace Santos");
		alunoPorCidade.put("Moscou", "William Silva");

		// ========================================
		// TAMANHO DO MAP
		// ========================================

		System.out.println("Quantidade de alunos: " + alunoPorCidade.size());

		// ========================================
		// GET
		// ========================================

		System.out.println();

		System.out.println("Quem está em Paris? " + alunoPorCidade.get("Paris"));

		System.out.println("Quem está em Tóquio? " + alunoPorCidade.get("Tóquio"));

		// ========================================
		// GETORDEFAULT
		// ========================================

		System.out.println();

		System.out.println("Quem está em Niterói? " + alunoPorCidade.getOrDefault("Niterói", "Ninguém"));

		// ========================================
		// KEYSET
		// ========================================

		System.out.println();
		System.out.println("=== CIDADES ===");

		for(String cidade : alunoPorCidade.keySet()) {

			System.out.println("Cidade: " + cidade);
		}

		// ========================================
		// VALUES
		// ========================================

		System.out.println();
		System.out.println("=== ALUNOS ===");

		for(String aluno : alunoPorCidade.values()) {

			System.out.println("Aluno: " + aluno);
		}
		
		// ========================================
		// VALUES
		// ========================================

		System.out.println();
		System.out.println("=== CIDADES X ALUNOS ===");

		for(Map.Entry<String, String> item : alunoPorCidade.entrySet()) {
			System.out.println(item.getKey() + " - " + item.getValue());
		}
		
		// ========================================
		// CONVERTER VALUES PARA LIST
		// ========================================

		List<String> nomes = new ArrayList<>(alunoPorCidade.values());

		// ========================================
		// ORDENAÇÃO
		// ========================================

		System.out.println();
		System.out.println("=== NOMES - ANTES DA ORDENAÇÃO ===");

		for(String nome : nomes) {

			System.out.println("- " + nome);
		}

		Collections.sort(nomes);

		System.out.println();
		System.out.println("=== NOMES - ORDEM ALFABÉTICA ===");

		for(String nome : nomes) {

			System.out.println("- " + nome);
		}

		// ========================================
		// REMOVE
		// ========================================

		System.out.println();

		System.out.println("Removido de Paris: " + alunoPorCidade.remove("Paris"));

		System.out.println("Quem está em Paris agora? " + alunoPorCidade.getOrDefault("Paris", "Ninguém"));

		System.out.println("Quantidade após remoção: " + alunoPorCidade.size());
	}
}