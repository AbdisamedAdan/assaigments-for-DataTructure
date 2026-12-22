
import java.util.Scanner;

// 1. CIRCULAR QUEUE CLASS
class CircularQueue {

    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public CircularQueue(int capacity) {

        this.capacity = capacity;
        queue = new int[capacity];

        front = 0;
        rear = -1;
        size = 0;
    }
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(int element) {

        if (isFull()) {
            System.out.println("Error: Queue is full!");
            return;
        }

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            if (queue[index] == element) {
                System.out.println(
                        "Duplicate value is not allowed!");
                return;
            }
        }

        rear = (rear + 1) % capacity;

        queue[rear] = element;
        size++;

        System.out.println("Element inserted successfully!");
    }

    public void dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        int removed = queue[front];

        System.out.println("Deleted element: " + removed);

        front = (front + 1) % capacity;
        size--;

        if (size == 0) {
            front = 0;
            rear = -1;
        }
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("\nCircular Queue Elements:");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    public void search(int element) {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            if (queue[index] == element) {

                System.out.println(
                        "Element " + element + " found in the queue."
                );

                return;
            }
        }

        System.out.println("Element not found!");
    }
}


public class CircularQueueProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask user for queue capacity
        System.out.print("Enter queue capacity: ");
        int capacity = input.nextInt();

        if (capacity <= 0) {
            System.out.println(
                    "Capacity must be greater than zero.");
            input.close();
            return;
        }

        CircularQueue cq = new CircularQueue(capacity);

        int choice;

        do {
            System.out.println("      ");
            System.out.println("     CIRCULAR QUEUE MENU");
            System.out.println("       ");
            System.out.println("1. Insert (Enqueue)");
            System.out.println("2. Delete (Dequeue)");
            System.out.println("3. Display Queue");
            System.out.println("4. Search Element");
            System.out.println("5. Check if Queue is Empty");
            System.out.println("6. Check if Queue is Full");
            System.out.println("7. Exit");
            System.out.println("        ");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element to insert: ");
                    int element = input.nextInt();

                    cq.enqueue(element);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    cq.display();
                    break;

                case 4:
                    System.out.print("Enter element to search: ");
                    int searchElement = input.nextInt();

                    cq.search(searchElement);
                    break;

                case 5:
                    if (cq.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Queue is not empty.");
                    }
                    break;

                case 6:
                    if (cq.isFull()) {
                        System.out.println("Queue is full.");
                    } else {
                        System.out.println("Queue is not full.");
                    }
                    break;

                case 7:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        input.close();
    }
}
