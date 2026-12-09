package queue;

import java.util.LinkedList;

class LinkedListQueue<T> {
    private LinkedList<T> queue; // 使用 LinkedList 當作底層儲存結構

    public LinkedListQueue() {
        queue = new LinkedList<>();
    }

    // 入列：放到尾端
    public void enqueue(T item) {
        queue.addLast(item);
    }

    // 出列：取出並移除第一個元素
    public T dequeue() {
        if (queue.isEmpty()) {
            return null; // 或可丟例外，看測試需求
        }
        return queue.removeFirst();
    }

    // 判斷是否為空
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // 回傳元素數量
    public int size() {
        return queue.size();
    }
}
