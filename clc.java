package college;

class clc {
    public static void main(String args[]) {

        if (args.length != 3) {
            System.out.println("Usage: java clc <num1> <operator> <num2>");
            return;
        }

        int a = Integer.parseInt(args[0]);
        char op = args[1].charAt(0);
        int b = Integer.parseInt(args[2]);
        int result;

        if (op == '+')
            result = a + b;
        else if (op == '-')
            result = a - b;
        else if (op == '*')
            result = a * b;
        else if (op == '/') {
            if (b == 0) {
                System.out.println("Cannot divide by zero");
                return;
            }
            result = a / b;
        } else {
            System.out.println("Invalid Operator");
            return;
        }

        System.out.println("Result = " + result);
    }
}
