import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MonotonicDeque {
    public static int[] slidingMaximum(int[] values, int width) {
        return windowExtrema(values, width, true);
    }

    public static int[] slidingMinimum(int[] values, int width) {
        return windowExtrema(values, width, false);
    }

    private static int[] windowExtrema(int[] values, int width, boolean maximum) {
        if (width < 1 || width > values.length) {
            throw new IllegalArgumentException("Window width must be between 1 and the input length");
        }
        Deque<Integer> candidates = new ArrayDeque<>();
        int[] result = new int[values.length - width + 1];
        for (int right = 0; right < values.length; right++) {
            int left = right - width + 1;
            if (!candidates.isEmpty() && candidates.getFirst() < left) {
                candidates.removeFirst();
            }
            while (!candidates.isEmpty()) {
                int lastValue = values[candidates.getLast()];
                if (maximum ? lastValue > values[right] : lastValue < values[right]) break;
                candidates.removeLast();
            }
            candidates.addLast(right);
            if (left >= 0) result[left] = values[candidates.getFirst()];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println(Arrays.toString(slidingMaximum(values, 3)));
        System.out.println(Arrays.toString(slidingMinimum(values, 3)));
    }
}
