import java.util.Scanner;

public class Main {
  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);
    ObsidianService service = new ObsidianService();

    System.out.println("1 - Criar matéria");
    System.out.println("2 - Criar tópico");

    int op = sc.nextInt();
    sc.nextLine();

    if (op == 1) {
      System.out.print("Nome da matéria: ");
      String materia = sc.nextLine();
      service.criarMateria(materia);
    }

    if (op == 2) {
      System.out.print("Matéria: ");
      String materia = sc.nextLine();

      System.out.print("Tópico: ");
      String topico = sc.nextLine();

      service.criarTopico(materia, topico);
    }
    if (op == 3) {
      service.criarCor();
    }

    sc.close();
  }
}