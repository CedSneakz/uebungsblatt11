package h2;



public class H2_main {

    /
    private static long[] cache = new long[1001];

    public static void main(String[] args) {
    
        int n = 40; 
        
        System.out.println("Starte Benchmark für n = " + n);
        System.out.println("--------------------------------------------------");
        
        benchmark(n);
    }

   
     
    public static void benchmark(int n) {
        long startTime, endTime, result;

       
        startTime = System.nanoTime();
        result = fibonacci(n);
        endTime = System.nanoTime();
        System.out.println("Ergebnis: " + result);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (endTime - startTime));
        System.out.println("-");

        
        startTime = System.nanoTime();
        result = fibonacciCached(n);
        endTime = System.nanoTime();
        System.out.println("Ergebnis: " + result);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (endTime - startTime));
        System.out.println("-");

        
        startTime = System.nanoTime();
        result = fibonacciIterative(n);
        endTime = System.nanoTime();
        System.out.println("Ergebnis: " + result);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (endTime - startTime));
        System.out.println("--------------------------------------------------");
    }

    public static long fibonacci(int n) {
        if (n <= 0) return 0; 
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    
    public static long fibonacciCached(int n) {
        if (n <= 0) return 0;
        
        
        if (n == 1 || n == 2) {
            return 1;
        }

        if (n < cache.length && cache[n] != 0) {
            return cache[n];
        }

        
        long result = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        
        if (n < cache.length) {
            cache[n] = result;
        }
        
        return result;
    }

    public static long fibonacciIterative(int n) {
        if (n <= 0) return 0;
        if (n == 1 || n == 2) return 1;

        long f1 = 1; 
        long f2 = 1; 
        long fn = 0;
      
        for (int i = 3; i <= n; i++) {
            fn = f1 + f2;
            f1 = f2;      
            f2 = fn;
        }
        return fn;
    }
}