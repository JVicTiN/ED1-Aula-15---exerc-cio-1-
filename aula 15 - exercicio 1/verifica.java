import java.util.Scanner;

class DynamicStack<T> {
    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T val) { value = val; }
    }

    private Node<T> top;
    private int size;

    public boolean isEmpty() {
        return top == null;
    }

    public void push(T item) {
        Node<T> node = new Node<>(item);
        node.next = top;
        top = node;
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new java.util.EmptyStackException();
        }
        T val = top.value;
        top = top.next;
        size--;
        return val;
    }

    public T peek() {
        if (isEmpty()) {
            throw new java.util.EmptyStackException();
        }
        return top.value;
    }

    public int size() {
        return size;
    }
}

public class verifica {

    public static boolean verificarExpressao(String expressao) {
        DynamicStack<Character> pilha = new DynamicStack<>();

        for (int i = 0; i < expressao.length(); i++) {
            char c = expressao.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pilha.push(c);
            }

            else if (c == ')' || c == ']' || c == '}') {
                if (pilha.isEmpty()) {
                    System.out.println("Erro: há um '" + c + "' sem abertura correspondente!");
                    return false;
                }

                char topo = pilha.pop();

                if (!correspondem(topo, c)) {
                    System.out.println("Erro: '" + topo + "' não corresponde a '" + c + "'");
                    return false;
                }
            }
        }

        if (!pilha.isEmpty()) {
            System.out.println("Erro: há símbolo(s) de abertura sem fechamento correspondente!");
            return false;
        }

        return true;
    }

    private static boolean correspondem(char abre, char fecha) {
        return (abre == '(' && fecha == ')') ||
               (abre == '[' && fecha == ']') ||
               (abre == '{' && fecha == '}');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma expressão: ");
        String expressao = sc.nextLine();

        boolean resultado = verificarExpressao(expressao);

        if (resultado) {
            System.out.println("Expressão CORRETA!");
        } else {
            System.out.println("Expressão INCORRETA!");
        }

        sc.close();
    }
}
