class Calculator {

    int add(int x, int y) {
        return x + y;
    }

    int multiply(int x, int y) {
        return x * y;
    }

    int square(int x) {
        return multiply(x, x);
    }
}

class Main {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        int part1 = c.multiply(3, 4);
        int part2 = c.multiply(5, 7);
        int sum = c.add(part1, part2);
        int exp1 = c.square(sum);

        int exp2 = c.add(
                c.square(c.add(4, 7)),
                c.square(c.add(8, 3))
        );

        System.out.println("Expression 1 = " + exp1);
        System.out.println("Expression 2 = " + exp2);
    }
}
