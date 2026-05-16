package br.com.contador.Contador;

import br.com.contador.Contador.Classes.Assinaturas;
import br.com.contador.Contador.Classes.Avaliacoes;
import br.com.contador.Contador.Classes.Servico;
import br.com.contador.Contador.Classes.Tarefas;
import br.com.contador.Contador.Principal.Principal;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.util.List;

@SpringBootApplication
public class ContadorApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ContadorApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		Principal principal = new Principal();
//		principal.exibirNumero();

//		Tarefas tarefa = new Tarefas("Estudar", true, "Caio");
//		ObjectMapper mapper = new ObjectMapper();
//		mapper.writeValue(new File("tarefas.json"), tarefa);
//		System.out.println("Dados salvo no tarefas.json");
//
//		ObjectMapper objectMapper = new ObjectMapper();
//		Tarefas tarefaLida = objectMapper.readValue(new File("tarefas.json"), Tarefas.class);
//		System.out.println("Tarefa lida do JSON:");
//		System.out.println(tarefaLida);

//		Tarefas tarefas = new Tarefas("Estudar", true, "Caio");
//		ObjectMapper mapper = new ObjectMapper();
//		mapper.writeValue(new File("tarefas.json"), tarefas);
//		System.out.println("Dados salvos no arquivo tarefas.json");
//
//		ObjectMapper mapper2 = new ObjectMapper();
//		Tarefas tarefaLida = mapper2.readValue(new File("Tarefas.json"), Tarefas.class);
//		System.out.println("Tarefa: ");
//		System.out.println(tarefaLida.getDescricao());
//
//		if (tarefaLida.isConcluida()) {
//			System.out.println("Tarefa concluída! ");
//		}
//
//		System.out.println("Pessoa responsável: " + tarefaLida.getPessoaResponsavel());

		Servico servico = new Servico("Limpeza");
		Servico servico2 = new Servico("Mudança");

		Avaliacoes<Servico> s1 = new Avaliacoes<>(servico, 10.0, "Bom");
		Avaliacoes<Servico> s2 = new Avaliacoes<>(servico2, 8.0, "Bom");

		List<Avaliacoes<Servico>> listaDeServicos = List.of(s1, s2);

		double media = Avaliacoes.calcularMediaAvaliacoes(listaDeServicos);
		System.out.println(media);

		Assinaturas assinatura1 = new Assinaturas("Disney plus");
		Assinaturas assinatura2 = new Assinaturas("HBO max");

		Avaliacoes<Assinaturas> a1 = new Avaliacoes<>(assinatura1, 8.0, "boa mas tem mtos anúncios");
		Avaliacoes<Assinaturas> a2 =  new Avaliacoes<>(assinatura2, 7.0, "boa mas tem mtos anúncios");

		List<Avaliacoes<Assinaturas>> listaAssinaturas = List.of(a1,a2);

		double calcularMediaAssinaturas = Avaliacoes.calcularMediaAvaliacoes(listaAssinaturas);
		System.out.println(calcularMediaAssinaturas);


	}
}
