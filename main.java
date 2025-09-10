
import java.util.Scanner;
import java.util.Stack;

public class main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Arraylist list = new Arraylist();
        Stack<Character> stack = new Stack<>();

        System.out.print("input your infix : ");
        String infix = input.nextLine();

        String c = "";
        boolean flag = false;
        for (char i : infix.toCharArray()) {
            if (precedence(i+"") < 0) {
                while (precedence(i+"") < 0) {
                    c += i;
                    flag = true;
                    break;
                }
            } else {
                if (flag) {
                list.add(c);
                c = "";
                flag = false;
                }
                list.add(i+"");
                c = "";
            }
        }
        if (!c.isEmpty()) list.add(c);

        String prefix = "";
        flag = true;
        for (String i : list.show()) {
            if (precedence(i) < 0) {
                prefix += i + " ";
            } else if (stack.isEmpty()) {
                stack.push(i.charAt(0));
            } else if (precedence(i) == 4) {
                while (stack.peek() != '(') {
                    prefix += stack.pop() + " ";
                }
                stack.pop();
                flag = true;
            } else if (precedence(i) <= precedence(stack.peek()+"") && flag) {
                while (precedence(i) <= precedence(stack.peek()+"")) {
                    prefix += stack.pop() + " ";
                    if (stack.isEmpty()) break;
                }
                stack.push(i.charAt(0));
            } else if (i.equals("(")){
                stack.push(i.charAt(0));
                flag = false;
            } else {
                stack.push(i.charAt(0));
            }
        }

        while (!stack.isEmpty()) {
            prefix += stack.pop() + " ";
        }

        System.out.println(prefix.trim());
        input.close();
    }

    static byte precedence(String operator) {
        switch (operator) {
            case "+":
            case "-":
                return 0;
            case "*":
            case "/":
                return 1;
            case "^":
                return 2;
            case "(":
                return 3;
            case ")":
                return 4;
            default:
                return -1;
        }
    }
}