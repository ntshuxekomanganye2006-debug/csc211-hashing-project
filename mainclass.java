import java.util.*;

public class Main {

    public static void main(String[] args) {

        // 🆕 ADD — Step 2 Data Generation
        int N = 1 << 20;  // 2^20

        String[] keys = new String[N];
        String[] values = new String[N];

        for (int i = 0; i < N; i++) {
            keys[i] = Integer.toString(i + 1);
        }

        List<String> keyList = Arrays.asList(keys);
        Collections.shuffle(keyList);

        for (int i = 0; i < N; i++) {
            values[i] = Integer.toString(i + 1);
        }

        double[] alphas = {0.75, 0.80, 0.85, 0.90, 0.95};

        System.out.println("Alpha    OpenHash(s)    ChainedHash(s)");

        for (double alpha : alphas) {

            int entries = (int)(alpha * 1000000);
            int m = (int)(entries / alpha);

            // 🆕 ADD — create hash tables
            openHash open = new openHash(m);
            chainedHash chain = new chainedHash(m);

            // 🆕 ADD — insert data
            for (int i = 0; i < entries; i++) {
                open.insert(keys[i], values[i]);
                chain.insert(keys[i], values[i]);
            }

            // 🟢 KEEP — your repetition structure
            int repetitions = 30;

            long totalOpen = 0;
            long totalChain = 0;

            // 🟢 KEEP — timing structure
            for (int r = 0; r < repetitions; r++) {

                long startOpen = System.currentTimeMillis();

                for (int i = 0; i < entries; i++) {
                    open.lookup(keys[i]);
                }

                long endOpen = System.currentTimeMillis();
                totalOpen += (endOpen - startOpen);


                long startChain = System.currentTimeMillis();

                for (int i = 0; i < entries; i++) {
                    chain.lookup(keys[i]);
                }

                long endChain = System.currentTimeMillis();
                totalChain += (endChain - startChain);
            }

            double avgOpen = totalOpen / (double) repetitions / 1000.0;
            double avgChain = totalChain / (double) repetitions / 1000.0;

            System.out.printf("%.2f      %.4f        %.4f\n",
                    alpha, avgOpen, avgChain);
        }
    }
}