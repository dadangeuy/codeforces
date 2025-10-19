package codeforces.helper;

@FunctionalInterface
public interface ThrowingRunnable {
    void run(String... args) throws Exception;
}