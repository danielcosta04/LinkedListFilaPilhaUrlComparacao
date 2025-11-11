package controller;

//Projeto: EDS5LinkedList
//Arquivo: LinkedListFilaPilhaUrlComparacao.java

import java.util.*;

public class LinkedListFilaPilhaUrlComparacao {

 public static void main(String[] args) {
     System.out.println("=== EDS5LinkedList - Exercícios com LinkedList ===\n");

     // 1. LinkedList<Integer> com remoção de pares
     exercicio1();

     // 2. Fila de atendimento de banco
     exercicio2();

     // 3. Pilha de URLs com navegação (avançar/voltar)
     exercicio3();

     // 4. Comparação de desempenho: inserção no início
     exercicio4();
 }

 // ===================================================================
 // 1. Remover números pares de uma LinkedList<Integer>
 // ===================================================================
 private static void exercicio1() {
     System.out.println("1. LinkedList<Integer> - Removendo números pares:");

     LinkedList<Integer> lista = new LinkedList<>();
     Random rand = new Random();

     // Inserir 10 números aleatórios entre 1 e 50
     System.out.print("Lista original: ");
     for (int i = 0; i < 10; i++) {
         int num = rand.nextInt(50) + 1;
         lista.add(num);
         System.out.print(num + " ");
     }
     System.out.println();

     // Remoção de números pares usando Iterator (evita ConcurrentModificationException)
     Iterator<Integer> it = lista.iterator();
     while (it.hasNext()) {
         if (it.next() % 2 == 0) {
             it.remove();
         }
     }

     System.out.print("Após remover pares: ");
     for (Integer n : lista) {
         System.out.print(n + " ");
     }
     System.out.println("\n");
 }

 // ===================================================================
 // 2. Fila de atendimento de banco com LinkedList<String>
 // ===================================================================
 private static void exercicio2() {
     System.out.println("2. Fila de atendimento do banco:");

     LinkedList<String> fila = new LinkedList<>();
     Scanner scanner = new Scanner(System.in);

     // Adicionar clientes
     System.out.println("Digite nomes dos clientes (digite 'fim' para parar):");
     while (true) {
         System.out.print("Cliente: ");
         String nome = scanner.nextLine().trim();
         if (nome.equalsIgnoreCase("fim")) break;
         if (!nome.isEmpty()) {
             fila.add(nome);
             System.out.println("  → " + nome + " entrou na fila.");
         }
     }

     System.out.println("\nAtendendo clientes...");
     while (!fila.isEmpty()) {
         String atendido = fila.removeFirst();
         System.out.println("Atendendo: " + atendido);
     }

     System.out.println("Fila vazia. Todos foram atendidos!\n");
 }

 // ===================================================================
 // 3. Navegador com pilha de URLs (voltar e avançar)
 // ===================================================================
 private static void exercicio3() {
     System.out.println("3. Navegador com histórico (voltar e avançar):");

     Deque<String> voltar = new LinkedList<>();   // URLs anteriores
     Deque<String> avancar = new LinkedList<>();  // URLs futuras
     String atual = "home.html";

     System.out.println("Página atual: " + atual);
     voltar.push(atual);

     // Simulação de navegação
     String[] paginas = {"login.html", "perfil.html", "config.html", "sair.html"};
     Scanner scanner = new Scanner(System.in);

     for (String pagina : paginas) {
         System.out.print("\nAcessando: " + pagina + " [Enter para continuar]");
         scanner.nextLine();

         voltar.push(pagina);
         atual = pagina;
         avancar.clear(); // limpa o "avançar" ao navegar para nova página
         System.out.println("Atual: " + atual);
     }

     // Simular voltar
     System.out.println("\n--- Voltando páginas ---");
     for (int i = 0; i < 2 && !voltar.isEmpty(); i++) {
         System.out.print("[Enter para voltar]");
         scanner.nextLine();

         String anterior = voltar.pop();
         if (!voltar.isEmpty()) {
             atual = voltar.peek();
             avancar.push(anterior);
             System.out.println("Voltou para: " + atual);
         }
     }

     // Simular avançar
     System.out.println("\n--- Avançando páginas ---");
     while (!avancar.isEmpty()) {
         System.out.print("[Enter para avançar]");
         scanner.nextLine();

         atual = avancar.pop();
         voltar.push(atual);
         System.out.println("Avançou para: " + atual);
     }

     System.out.println("\nFim da navegação.\n");
 }

 // ===================================================================
 // 4. Comparação de desempenho: inserção no início
 // ===================================================================
 private static void exercicio4() {
     System.out.println("4. Comparação de desempenho: Inserção no início");

     int tamanho = 100_000;
     Random rand = new Random();

     // ArrayList
     long inicio = System.nanoTime();
     ArrayList<Integer> arrayList = new ArrayList<>();
     for (int i = 0; i < tamanho; i++) {
         arrayList.add(0, rand.nextInt(100)); // insere no início
     }
     long fim = System.nanoTime();
     long tempoArrayList = fim - inicio;

     // LinkedList
     inicio = System.nanoTime();
     LinkedList<Integer> linkedList = new LinkedList<>();
     for (int i = 0; i < tamanho; i++) {
         linkedList.addFirst(rand.nextInt(100)); // insere no início
     }
     fim = System.nanoTime();
     long tempoLinkedList = fim - inicio;

     System.out.printf("ArrayList :  %,d ns (%.2f ms)%n", tempoArrayList, tempoArrayList / 1_000_000.0);
     System.out.printf("LinkedList:  %,d ns (%.2f ms)%n", tempoLinkedList, tempoLinkedList / 1_000_000.0);

     System.out.printf("%n→ LinkedList foi %.1fx mais rápida que ArrayList para %d inserções no início.%n%n",
             (double) tempoArrayList / tempoLinkedList, tamanho);
 }
}
