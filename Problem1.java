
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;


class Problem1 {

    HashMap<String, Integer> map;
    Queue<String> q;

    public Problem1() {
        map = new HashMap<>();
        q = new LinkedList<>();
    }

    public boolean shouldPrintMessage(int timestamp, String message) {

        // Remove expired messages
        while (!q.isEmpty() && timestamp >= map.get(q.peek())) {
            map.remove(q.poll());
        }

        if (map.containsKey(message)) {
            return false;
        }

        map.put(message, timestamp + 10);
        q.add(message);

        return true;
    }

    public static void main(String[] args) {

    Problem1 obj = new Problem1();

    System.out.println(obj.shouldPrintMessage(1, "foo"));
    System.out.println(obj.shouldPrintMessage(2, "bar"));
    System.out.println(obj.shouldPrintMessage(3, "foo"));
    System.out.println(obj.shouldPrintMessage(8, "bar"));
    System.out.println(obj.shouldPrintMessage(10, "foo"));
    System.out.println(obj.shouldPrintMessage(11, "foo"));
}
}

/*
Time Complexity  : O(1)
Space Complexity : O(k)
*/