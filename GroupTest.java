import java.io.*;
import java.util.concurrent.*;

public class GroupTest {

    static class FileTask implements Callable<Void> {
        private final String inputFile;

        public FileTask(String inputFile) {
            this.inputFile = inputFile;
        }

        @Override
        public Void call() throws Exception {
            StringBuilder original = new StringBuilder();
            StringBuilder transformed = new StringBuilder();
            String line;

            try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
                while ((line = br.readLine()) != null) {
                    original.append(line);
                    String mod = line
                            .replace("A", "@")
                            .replace("E", "3")
                            .replace("I", "!")
                            .replace("O", "0")
                            .replace("S", "$")
                            .toUpperCase();
                    transformed.append(mod);
                }
            }

            try (FileWriter fw = new FileWriter(inputFile, true)) {
                fw.write(transformed.toString());
            }

            return null;
        }
    }

    public static void main(String[] args) throws Exception {
        long t1 = System.nanoTime();

        ExecutorService exec = Executors.newFixedThreadPool(2);

        Future<Void> f1 = exec.submit(new FileTask("gut1.txt"));
        Future<Void> f2 = exec.submit(new FileTask("gut2.txt"));

        f1.get();
        f2.get();

        exec.shutdown();

        long t2 = System.nanoTime();
        System.out.println((t2 - t1) / 1_000_000_000.0);
    }
}
