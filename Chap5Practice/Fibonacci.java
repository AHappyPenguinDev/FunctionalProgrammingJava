package Chap5Practice;

import java.math.BigInteger;
import java.util.stream.Stream;

public class Fibonacci {
    public static void main(String[] args) {
        Stream.iterate(new BigInteger[] { BigInteger.ZERO, BigInteger.ONE },
                n -> new BigInteger[] { n[1], n[0].add(n[1]) })
                .forEach(n -> System.out.printf("[\n-------------------------------------\n%s   ,\n-------------------------------------\n %s\n-------------------------------------\n]\n\n\n\n" +
                        "\tFibonacci num is:\n\n %s\n-------------------------------------\n\n", n[0], n[1],
                        n[0].add(n[1])));
    }
}
