import java.util.*;

public class QueueProblems {

    public static void reverseFirstK(Queue<Integer> queue, int k) {
        if (queue == null || k < 0) return;
        k = Math.min(k, queue.size());

        int[] stack = new int[k];
        int top = -1;
        for (int i = 0; i < k; i++) stack[++top] = queue.poll();
        while (top >= 0) queue.offer(stack[top--]);

        int remaining = queue.size() - k;
        for (int i = 0; i < remaining; i++) queue.offer(queue.poll());
    }

    public static void main(String[] args) {
        Queue<Integer> q1 = new LinkedList<>(List.of(10, 20, 30, 40, 50));
        reverseFirstK(q1, 3);
        System.out.println(q1);

        Queue<Integer> q2 = new LinkedList<>(List.of(10, 20));
        reverseFirstK(q2, 3);
        System.out.println(q2);

        Queue<Integer> q3 = new LinkedList<>(List.of(10, 20));
        reverseFirstK(q3, -1);
        System.out.println(q3);
    }
}
