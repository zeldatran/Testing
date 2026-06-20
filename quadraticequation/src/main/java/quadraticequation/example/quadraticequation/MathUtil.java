package quadraticequation.example.quadraticequation;

public class MathUtil {
    public double[] QuadraticEquation(int a, int b, int c) {
        if (a == 0) {
            return new double[]{-1};
        }
        int delta = b * b -4 * a * c;
        if (delta < 0) {
            return new double[]{-1}; 
        }
        if(delta == 0) {
            double root = (double) -b / (2 * a);
            return new double[]{root}; 
        }
        if(delta > 0) {
            double root1 = ((double) (-b + Math.sqrt(delta))) / (2 * a);
            double root2 = ((double) (-b - Math.sqrt(delta))) / (2 * a);
            return new double[]{root1, root2}; 
        }   
        return new double[]{-1};
    }
}


