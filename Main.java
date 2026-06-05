import java.util.ArrayList;
import java.util.Scanner;

public class Main {

 public static void main(String[] args) {

 Scanner scanner = new Scanner(System.in);
 ArrayList<String> eventos = new ArrayList<>();

 int opcao;

 do {
 System.out.println("\n=== SISTEMA DE EVENTOS ===");
 System.out.println("1 - Cadastrar evento");
 System.out.println("2 - Listar eventos");
 System.out.println("3 - Sair");
 System.out.print("Escolha uma opção: ");

 opcao = scanner.nextInt();
 scanner.nextLine();

 switch (opcao) {

 case 1:
 System.out.print("Nome do evento: ");
 String nome = scanner.nextLine();

 System.out.print("Endereço: ");
 String endereco = scanner.nextLine();

 System.out.print("Categoria: ");
 String categoria = scanner.nextLine();

 System.out.print("Horário: ");
 String horario = scanner.nextLine();

 System.out.print("Descrição: ");
 String descricao = scanner.nextLine();

 eventos.add(
 "Evento: " + nome +
 " | Endereço: " + endereco +
 " | Categoria: " + categoria +
 " | Horário: " + horario +
 " | Descrição: " + descricao
 );

 System.out.println("Evento cadastrado com sucesso!");
 break;

 case 2:
 System.out.println("\n=== EVENTOS CADASTRADOS ===");

 if (eventos.isEmpty()) {
 System.out.println("Nenhum evento cadastrado.");
 } else {
 for (String evento : eventos) {
 System.out.println(evento);
 }
 }
 break;

 case 3:
 System.out.println("Sistema encerrado.");
 break;

 default:
 System.out.println("Opção inválida!");
 }

 } while (opcao != 3);

 scanner.close();
 }
}
