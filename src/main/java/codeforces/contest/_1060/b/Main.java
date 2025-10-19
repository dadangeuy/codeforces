package codeforces.contest._1060.b;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * <p>B. Make it Zigzag</p>
 * <p>Verdict: Pretests passed</p>
 * <p>Link: <a href="https://codeforces.com/contest/2154/problem/B">Codeforces</a></p>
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

            final Input input = new Input(n, a);
            final Output output = process.process(input);

            out.format("%d\n", output.minimumCost());
        }

        in.close();
        out.flush();
        out.close();
    }
}

record Input(int n, int[] a) {
}

record Output(int minimumCost) {
}

class Process {
    public Output process(final Input input) {
        final int[] a = input.a();
        int currentMax = a[0];
        for (int i = 1; i < input.n(); i++) {
            currentMax = Math.max(currentMax, a[i]);
            if (i % 2 == 1) a[i] = currentMax;
        }

        int toalOperations = 0;
        for (int i = 0; i < input.n(); i += 2) {
            final int previous = i - 1 < 0 ? Integer.MAX_VALUE : a[i - 1];
            final int next = i + 1 >= input.n() ? Integer.MAX_VALUE : a[i + 1];
            final int current = a[i];

            final boolean valid = previous > current && current < next;
            if (valid) continue;

            final int min = Math.min(previous, next);
            final int difference = current - (min - 1);
            toalOperations += difference;

            a[i] -= difference;
        }

        return new Output(toalOperations);
    }
}