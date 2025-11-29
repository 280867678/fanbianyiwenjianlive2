package com.googlecode.mp4parser.util;

public class Math {
    public static long gcd(long j, long j2) {
        while (true) {
            j = j2;
            if (j <= 0) {
                return j;
            }
            j2 = j % j;
        }
    }

    public static int gcd(int i, int i2) {
        while (true) {
            i = i2;
            if (i <= 0) {
                return i;
            }
            i2 = i % i;
        }
    }

    public static long lcm(long j, long j2) {
        return j * (j2 / gcd(j, j2));
    }

    public static int lcm(int i, int i2) {
        return i * (i2 / gcd(i, i2));
    }
}
