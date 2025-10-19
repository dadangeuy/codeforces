package codeforces.contest.c1060.a;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * <p>A. Notelock</p>
 * <p>Verdict: Pretests passed</p>
 * <p>Link: <a href="https://codeforces.com/contest/2154/problem/A">Codeforces</a></p>
 */
public class Main {
    public static void main(final String... args) {
        final var in = new Scanner(new BufferedInputStream(System.in, 1 << 8));
        final var out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 8));
        final var process = new Process();

        final var totalCases = in.nextInt();
        for (int i = 0; i < totalCases; i++) {
            final var n = in.nextInt();
            final var k = in.nextInt();
            final var s = in.next().toCharArray();

            final var input = new Input(n, k, s);
            final var output = process.process(input);

            out.write(String.format("%d\n", output.minTotalProtections()));
        }

        in.close();
        out.flush();
        out.close();
    }
}

record Input(int n, int k, char[] s) {

}

record Output(int minTotalProtections) {

}

class Process {
    public Output process(final Input input) {
        final boolean[] isProtected = new boolean[input.n()];

        for (int i = 0; i < input.n(); i++) {
            if (input.s()[i] == '0') continue;

            isProtected[i] = true;
            int until = i + input.k() - 1;
            for (int j = i + 1; j < input.n() && j <= until; j++) {
                if (input.s()[j] == '0') continue;
                until = j + input.k() - 1;
            }

            i = until;
        }

        final int count = (int) IntStream.range(0, input.n()).filter(i -> isProtected[i]).count();
        return new Output(count);
    }
}
