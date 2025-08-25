    import java.util.*;

    public class StringPerformance {

        public static long testStringConcat(int iterations) {
            long start = System.currentTimeMillis();
            String str = "";
            for (int i = 0; i < iterations; i++) {
                str += "a";
            }
            long end = System.currentTimeMillis();
            System.out.println("String length: " + str.length());
            return end - start;
        }

        public static long testStringBuilder(int iterations) {
            long start = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < iterations; i++) {
                sb.append("a");
            }
            long end = System.currentTimeMillis();
            System.out.println("StringBuilder length: " + sb.length());
            return end - start;
        }

        public static long testStringBuffer(int iterations) {
            long start = System.currentTimeMillis();
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < iterations; i++) {
                sb.append("a");
            }
            long end = System.currentTimeMillis();
            System.out.println("StringBuffer length: " + sb.length());
            return end - start;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter number of iterations (e.g. 1000, 10000, 100000):");
            int iterations = sc.nextInt();

            long stringTime = testStringConcat(iterations);
            long builderTime = testStringBuilder(iterations);
            long bufferTime = testStringBuffer(iterations);

            System.out.printf("%-15s %-15s\n", "Method", "Time(ms)");
            System.out.printf("%-15s %-15d\n", "String (+)", stringTime);
            System.out.printf("%-15s %-15d\n", "StringBuilder", builderTime);
            System.out.printf("%-15s %-15d\n", "StringBuffer", bufferTime);

            sc.close();
        }
    }
