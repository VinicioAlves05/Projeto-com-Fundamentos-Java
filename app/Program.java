package app;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

import entities.Employer;
import entities.Outsourced;
import entities.Worker;
import service.WorkerService;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		List<Worker> list = new ArrayList<>();
		LocalDateTime data = LocalDateTime.now();
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		
		System.out.println("Data: " + data.format(fmt1) + "\n");
		System.out.println("--- SISTEMA DE CADASTRO DO TRABALHADOR --- \n");
		
		try {
			
			System.out.print("Entre com o número de trabalhadores: ");
			int n = sc.nextInt();
			
			for(int i = 1; i <= n; i ++) {
				
				System.out.println();
				System.out.println("Trabalhador #" + i + ": ");
				System.out.print("Crie o ID do trabalhador: ");
				int id = sc.nextInt();
				sc.nextLine();
				
				WorkerService service = new WorkerService();
				while(service.temId(list, id)) {
					System.out.print("ID já existente! \n");
					System.out.print("ID: ");
					id = sc.nextInt();
					sc.nextLine();
				}
				
				System.out.print("Entre com o nome do trabalhador: ");
				String nome = sc.nextLine();
				System.out.print("Entre com o email do trabalhador: ");
				String email = sc.nextLine();
				System.out.print("Entre com o salário do trabalhador: ");
				double salario = sc.nextDouble();
				
				System.out.println();
				System.out.print("Ele é um funcionário empresarial ou é tercerizado? (F/T): ");
				char decisao = sc.next().charAt(0);
				
				if(decisao == 'F' || decisao == 'f') {
					
					System.out.print("Entre com o valor do vale refeição:");
					double vr = sc.nextDouble();
					System.out.print("Entre com o valor do vale alimentação: ");
					double va = sc.nextDouble();
					System.out.print("Entre com o valor do vale transporte: ");
					double vt = sc.nextDouble();
					System.out.print("Entre com o valor da PLR (participação de lucro): ");
					double plr = sc.nextDouble();
					
					Employer fun = new Employer(id, nome, email, salario, vr, va, vt, plr);
					list.add(fun);
				}
				
				else {
					System.out.print("Entre com o valor da bonificação: ");
					double bonificacao = sc.nextDouble();
					
					Outsourced terc = new Outsourced(id, nome, email, salario, bonificacao);
					list.add(terc);
				}
			}
			
			System.out.println();
			System.out.print("Deseja consultar informações de um trabalhador através do ID? (s/n): ");
			char desicao = sc.next().charAt(0);
			
			WorkerService service = new WorkerService();
			if(desicao == 's' || desicao == 'S') {
				System.out.println("Digite o ID: ");
				int id = sc.nextInt();
				
				while(!service.temId(list, id)) {
					System.out.println("ID não encontrado!");
					System.out.println("Digite o id novamente: ");
					id = sc.nextInt();
				}
				
				Optional<Worker> buscarPorId;
				buscarPorId = service.buscarPorId(list, id);
				System.out.println();
				buscarPorId.ifPresent(x -> System.out.println(x));
			}
			
			System.out.println("");
			System.out.println("--- TRABALHADORES --- ");
			Comparator<Worker> comp = (x1, x2) -> x1.getId().compareTo(x2.getId());
			list.sort(comp);
			list.forEach(System.out::println);

			System.out.println("");
			List<String> nome = list.stream().filter(x -> x.getSalary() > 2000.00).map(x -> x.getName())
					.collect(Collectors.toList());
			System.out.println("--- TRABALHADOR(es) CUJO SALÁRIO É SUPERIOR À 2000,00 ---");
			nome.forEach(System.out::println);

			System.out.println("");
			double soma = list.stream().map(x -> x.getSalary()).reduce(0.0, (x, y) -> x + y);
			System.out.println("SOMA DO SALÁRIO DE TODOS OS TRABALHADORES (SEM BENEFICIOS): " + soma);
			
		}
		catch(InputMismatchException e) {
			System.out.println(e);
		}
		
		sc.close();
	}
			
}
