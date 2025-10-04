package threadsafe;

import java.util.ArrayList;
import java.util.List;

public class GenericThreadSafeStorage<T> {
    private final List<T> storage = new ArrayList<>();

    
    public synchronized void addItem(T item) {
        storage.add(item);
        System.out.println(Thread.currentThread().getName() + " added: " + item);
    }

    
    public synchronized T removeItem() {
        if (!storage.isEmpty()) {
            T item = storage.remove(0);
            System.out.println(Thread.currentThread().getName() + " removed: " + item);
            return item;
        } else {
            System.out.println(Thread.currentThread().getName() + " tried to remove but storage is empty.");
            return null;
        }
    }

    
    public synchronized List<T> getAllItems() {
        return new ArrayList<>(storage);
    }

    
    public synchronized void display() {
        System.out.println("Current Storage: " + storage);
    }

    
    public static void main(String[] args) {
        GenericThreadSafeStorage<Integer> storage = new GenericThreadSafeStorage<>();

        
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                storage.addItem(i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Producer");

        // Thread 2 - removes items
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                storage.removeItem();
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Consumer");

        
        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        
        storage.display();
    }
}
