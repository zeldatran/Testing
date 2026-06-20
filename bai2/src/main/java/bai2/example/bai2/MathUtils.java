package bai2.example.bai2;

public class MathUtils {
    public int max(int a, int b, int c) {
        int max = (a > b) ? a : b;
        max = (max > c) ? max : c;
        return max;
    }
}
