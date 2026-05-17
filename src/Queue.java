class Queue {
    int max = 5;
    int[] data = new int[max];

    int front = 0;
    int rear = -1;
    int jumlah = 0;

    void enqueue(int nilai) {
        if (jumlah == max) {
            System.out.println("Queue penuh");
        } else {
            rear++;
            data[rear] = nilai;
            jumlah++;
            System.out.println(nilai + " ditambahkan");
        }
    }

    void dequeue() {
        if (jumlah == 0) {
            System.out.println("Queue kosong");
        } else {
            System.out.println(data[front] + " dihapus");
            front++;
            jumlah--;
        }
    }

    void display() {
        for (int i = front; i <= rear; i++) {
            System.out.println(data[i]);
        }
    }
}

class QueueMain {
    public static void main(String[] args) {
        Queue q = new Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();

        q.display();
    }
}