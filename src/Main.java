class Stack {
    int max = 5;
    int[] data = new int[max];
    int top = -1;

    void push(int nilai) {
        if (top == max - 1) {
            System.out.println("Stack penuh");
        } else {
            top++;
            data[top] = nilai;
            System.out.println(nilai + " ditambahkan");
        }
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack kosong");
        } else {
            System.out.println(data[top] + " dihapus");
            top--;
        }
    }

    void peek() {
        if (top == -1) {
            System.out.println("Stack kosong");
        } else {
            System.out.println("Data teratas: " + data[top]);
        }
    }

    void display() {
        for (int i = top; i >= 0; i--) {
            System.out.println(data[i]);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        s.pop();

        s.peek();
    }
}