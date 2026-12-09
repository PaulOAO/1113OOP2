package queue;

public class LinkedListQueueDemo {
    public static void main(String[] args) {
        LinkedListQueue<Integer> intQueue = new LinkedListQueue<>();
        intQueue.enqueue(10);
        intQueue.enqueue(20);
        System.out.println(intQueue.dequeue()); // 10
        System.out.println(intQueue.dequeue()); // 20
        System.out.println(intQueue.isEmpty()); // true

        // 測試自訂物件
        LinkedListQueue<Person> people = new LinkedListQueue<>();
        people.enqueue(new Person("Alice", 25));
        people.enqueue(new Person("Bob", 30));
        System.out.println(people.dequeue()); // Person{name='Alice', age=25}
        System.out.println(people.dequeue()); // Person{name='Bob', age=30}
    }
}
