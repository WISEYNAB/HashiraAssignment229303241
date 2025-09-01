import java.math.BigInteger;
import java.util.*;

public class HashiraPlacement {

    public static void main(String[] args) {
        System.out.println("=== Hashira Placements Assignment ===");
        System.out.println();

        System.out.println("Processing Test Case 1...");
        BigInteger secret1 = solveTestCase1();
        System.out.println("Test Case 1 Secret: " + secret1);
        System.out.println();

        System.out.println("Processing Test Case 2...");
        BigInteger secret2 = solveTestCase2();
        System.out.println("Test Case 2 Secret: " + secret2);
        System.out.println();

        System.out.println("=== Assignment Complete ===");
    }

    public static BigInteger solveTestCase1() {
        System.out.println("n=4, k=3");
        List<Point> points = new ArrayList<>();

        BigInteger y1 = convertFromBase("4", 10);
        points.add(new Point(BigInteger.valueOf(1), y1));
        System.out.println("Point 1: x=1, y=" + y1);

        BigInteger y2 = convertFromBase("111", 2);
        points.add(new Point(BigInteger.valueOf(2), y2));
        System.out.println("Point 2: x=2, y=" + y2);

        BigInteger y3 = convertFromBase("12", 10);
        points.add(new Point(BigInteger.valueOf(3), y3));
        System.out.println("Point 3: x=3, y=" + y3);

        BigInteger y6 = convertFromBase("213", 4);
        points.add(new Point(BigInteger.valueOf(6), y6));
        System.out.println("Point 6: x=6, y=" + y6);

        List<Point> selectedPoints = points.subList(0, 3);
        System.out.println("Using first 3 points for interpolation...");

        return lagrangeInterpolation(selectedPoints, BigInteger.ZERO);
    }

    public static BigInteger solveTestCase2() {
        System.out.println("n=10, k=7");
        List<Point> points = new ArrayList<>();

        points.add(new Point(BigInteger.valueOf(1), convertFromBase("13444211440455345511", 6)));
        points.add(new Point(BigInteger.valueOf(2), convertFromBase("aed7015a346d635", 15)));
        points.add(new Point(BigInteger.valueOf(3), convertFromBase("6aeeb69631c227c", 15)));
        points.add(new Point(BigInteger.valueOf(4), convertFromBase("e1b5e05623d881f", 16)));
        points.add(new Point(BigInteger.valueOf(5), convertFromBase("316034514573652620673", 8)));
        points.add(new Point(BigInteger.valueOf(6), convertFromBase("2122212201122002221120200210011020220200", 3)));
        points.add(new Point(BigInteger.valueOf(7), convertFromBase("20120221122211000100210021102001201112121", 3)));
        points.add(new Point(BigInteger.valueOf(8), convertFromBase("20220554335330240002224253", 6)));
        points.add(new Point(BigInteger.valueOf(9), convertFromBase("45153788322a1255483", 12)));
        points.add(new Point(BigInteger.valueOf(10), convertFromBase("1101613130313526312514143", 7)));

        for (int i = 0; i < Math.min(5, points.size()); i++) {
            Point p = points.get(i);
            System.out.println("Point " + (i+1) + ": x=" + p.x + ", y=" + p.y);
        }
        System.out.println("... (showing first 5 points)");

        List<Point> selectedPoints = points.subList(0, 7);
        System.out.println("Using first 7 points for interpolation...");

        return lagrangeInterpolation(selectedPoints, BigInteger.ZERO);
    }

    public static BigInteger convertFromBase(String value, int base) {
        BigInteger result = BigInteger.ZERO;
        BigInteger baseValue = BigInteger.valueOf(base);
        BigInteger power = BigInteger.ONE;

        for (int i = value.length() - 1; i >= 0; i--) {
            char digit = value.charAt(i);
            int digitValue;

            if (Character.isDigit(digit)) {
                digitValue = digit - '0';
            } else {
                digitValue = Character.toLowerCase(digit) - 'a' + 10;
            }

            result = result.add(BigInteger.valueOf(digitValue).multiply(power));
            power = power.multiply(baseValue);
        }

        return result;
    }

    public static BigInteger lagrangeInterpolation(List<Point> points, BigInteger x) {
        BigInteger result = BigInteger.ZERO;

        for (int i = 0; i < points.size(); i++) {
            BigInteger term = points.get(i).y;
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < points.size(); j++) {
                if (i != j) {
                    numerator = numerator.multiply(x.subtract(points.get(j).x));
                    denominator = denominator.multiply(points.get(i).x.subtract(points.get(j).x));
                }
            }

            term = term.multiply(numerator).divide(denominator);
            result = result.add(term);
        }

        return result;
    }

    static class Point {
        BigInteger x, y;

        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}