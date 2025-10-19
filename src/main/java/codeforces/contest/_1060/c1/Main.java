package codeforces.contest._1060.c1;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

/**
 * <p>C1. No Cost Too Great (Easy Version)</p>
 * <p>Verdict: Not Submitted</p>
 * <p>Link: <a href="https://codeforces.com/contest/2154/problem/C1">Codeforces</a></p>
 */
public class Main {
    public static void main(final String... args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in, 1 << 8));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 8));
        final Process process = new Process();

        final int totalCases = in.nextInt();
        for (int i = 0; i < totalCases; i++) {
            final int n = in.nextInt();
            final int[] a = new int[n];
            for (int j = 0; j < n; j++) a[j] = in.nextInt();
            final int[] b = new int[n];
            for (int j = 0; j < n; j++) b[j] = in.nextInt();

            final Input input = new Input(n, a, b);
            final Output output = process.process(input);

            out.println(output.minimumCost());
        }

        in.close();
        out.flush();
        out.close();
    }
}

record Input(int n, int[] a, int[] b) {

}

record Output(int minimumCost) {

}

class Process {
    private static final int[] PRIMES = getExcludingOnePrimes(100_000);

    public Output process(final Input input) {
        final Map<Integer, Set<Item>> numbersPerFactor = new HashMap<>();
        for (int i = 0; i < input.n(); i++) {
            final int ai = input.a()[i];
            final int bi = input.b()[i];
            final Item item = new Item(i, ai, bi);

            final int[] factors = getPrimeFactors(item.ai());
            for (final int factor : factors) {
                numbersPerFactor
                    .computeIfAbsent(factor, k -> new HashSet<>())
                    .add(item);

                if (numbersPerFactor.get(factor).size() >= 2) {
                    return new Output(0);
                }
            }
        }

        final List<Item> oneCandidates = new ArrayList<>();
        for (int i = 0; i < input.n(); i++) {
            final int ai = input.a()[i];
            final int bi = input.b()[i];
            final Item item = new Item(i, ai, bi);

            // try increment number and see if it formed
            final int newAi = ai + 1;
            final Item newItem = new Item(i, newAi, bi);

            // swap item with new item
            for (final int factor : getPrimeFactors(item.ai())) {
                numbersPerFactor.get(factor).remove(item);
            }
            for (final int factor : getPrimeFactors(newItem.ai())) {
                numbersPerFactor
                    .computeIfAbsent(factor, k -> new HashSet<>())
                    .add(item);

                if (numbersPerFactor.get(factor).size() >= 2) {
                    oneCandidates.add(newItem);
                }
            }

            // reverse swap new item with item
            for (final int factor : getPrimeFactors(newItem.ai())) {
                numbersPerFactor.get(factor).remove(item);
            }
            for (final int factor : getPrimeFactors(item.ai())) {
                numbersPerFactor
                    .computeIfAbsent(factor, k -> new HashSet<>())
                    .add(item);
            }
        }


        return new Output(0);
    }

    private static int[] getPrimeFactors(int number) {
        final LinkedList<Integer> factorLL = new LinkedList<>();
        for (final int prime : PRIMES) {
            if (prime > number) break;
            if (number % prime != 0) continue;

            factorLL.addLast(prime);
            while (number % prime == 0) number /= prime;
        }

        return factorLL.stream().mapToInt(i -> i).toArray();
    }

    private static int[] getExcludingOnePrimes(final int max) {
        final boolean[] isPrimes = new boolean[max + 1];
        Arrays.fill(isPrimes, true);
        isPrimes[0] = false;
        isPrimes[1] = false;

        for (int i = 2; i <= max; i++) {
            if (!isPrimes[i]) continue;
            for (int j = i + i; j <= max; j += i) {
                isPrimes[j] = false;
            }
        }

        return IntStream.rangeClosed(2, max)
            .filter(i -> isPrimes[i])
            .toArray();
    }
}

record Item(int i, int ai, int bi) {
}