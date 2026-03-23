package io.github.nathanjrussell;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Sudoku {
    record Move(int[] b, int i, int v) {}

    static final List<Predicate<Move>> RULES = List.of(
            m -> IntStream.range(0, 9).noneMatch(c -> m.b()[9 * (m.i() / 9) + c] == m.v()),
            m -> IntStream.range(0, 9).noneMatch(r -> m.b()[9 * r + m.i() % 9] == m.v()),
            m -> IntStream.range(0, 9).noneMatch(k ->
                    m.b()[27 * ((m.i() / 9) / 3) + 3 * ((m.i() % 9) / 3) + 9 * (k / 3) + k % 3] == m.v())
    );

    static boolean solve(int[] b) {
        int i = IntStream.range(0, 81).filter(k -> b[k] == 0).findFirst().orElse(-1);
        return i < 0 || IntStream.rangeClosed(1, 9).anyMatch(v -> {
            Move m = new Move(b, i, v);
            if (RULES.stream().allMatch(r -> r.test(m))) {
                b[i] = v;
                if (solve(b)) return true;
                b[i] = 0;
            }
            return false;
        });
    }
}