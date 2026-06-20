package com.example.demo1;

public class MathUtil {
    public int[] QuadraticEquation(int a, int b, int c) {
        if (a == 0) {
            return new int[]{-1};
        }
        int delta = b * b -4 * a * c;
        if (delta < 0) {
            return new int[]{-1}; 
        }
        if(delta == 0) {
            int root = -b / (2 * a);
            return new int[]{root}; 
        }
        if(delta > 0) {
            int root1 = (int) ((-b + Math.sqrt(delta)) / (2 * a));
            int root2 = (int) ((-b - Math.sqrt(delta)) / (2 * a));
            return new int[]{root1, root2}; 
        }   
        return new int[]{-1};
    }
}


