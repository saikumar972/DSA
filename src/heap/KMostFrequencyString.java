package heap;

import java.util.Arrays;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.Function;
import java.util.stream.Collectors;

public class KMostFrequencyString {
    public static void main(String[] args) {
        String[] s = { "go", "coding", "byte", "byte", "go", "interview", "go" };
        int k = 2;
        String[] result = function(s, k);
        for (String k1 : result) {
            System.out.println(k1);
        }
        String[] result2 = function2(s, k);
        for (String k1 : result2) {
            System.out.println(k1);
        }
    }

    public static String[] function(String[] s, int k) {
        String[] result = new String[k];
        Map<String, Long> collect = Arrays.stream(s)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        PriorityQueue<Map.Entry<String, Long>> maxHeap = new PriorityQueue<>((a, b) -> {
            if (a.getValue().equals(b.getValue())) {
                return a.getKey().compareTo(b.getKey());
            }
            return Long.compare(b.getValue(), a.getValue());
        });
        maxHeap.addAll(collect.entrySet());
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll().getKey();
        }
        return result;
    }

    public static String[] function2(String[] s, int k) {
        Map<String, Long> collect = Arrays.stream(s)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        PriorityQueue<Map.Entry<String, Long>> minHeap = new PriorityQueue<>((a, b) -> {
            if (a.getValue().equals(b.getValue())) {
                return b.getKey().compareTo(a.getKey());
            }
            return Long.compare(a.getValue(), b.getValue());
        });
        //adding entry to minHeap
        for(Map.Entry<String, Long> entry : collect.entrySet()) {
            minHeap.offer(entry);
            if(minHeap.size()>k) {
                minHeap.poll();
            }
        }
        String[] result = new String[k];
        for (int i = k-1; i >= 0; i--) {
            result[i] = minHeap.poll().getKey();
        }
        return result;
    }
}
