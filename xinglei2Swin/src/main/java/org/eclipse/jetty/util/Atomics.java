package org.eclipse.jetty.util;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Atomics {
    private Atomics() {
    }

    public static void updateMin(AtomicLong atomicLong, long j) {
        long j2 = atomicLong.get();
        while (j < j2) {
            if (!atomicLong.compareAndSet(j2, j)) {
                j2 = atomicLong.get();
            } else {
                return;
            }
        }
    }

    public static void updateMax(AtomicLong atomicLong, long j) {
        long j2 = atomicLong.get();
        while (j > j2) {
            if (!atomicLong.compareAndSet(j2, j)) {
                j2 = atomicLong.get();
            } else {
                return;
            }
        }
    }

    public static void updateMin(AtomicInteger atomicInteger, int i) {
        int i2 = atomicInteger.get();
        while (i < i2) {
            if (!atomicInteger.compareAndSet(i2, i)) {
                i2 = atomicInteger.get();
            } else {
                return;
            }
        }
    }

    public static void updateMax(AtomicInteger atomicInteger, int i) {
        int i2 = atomicInteger.get();
        while (i > i2) {
            if (!atomicInteger.compareAndSet(i2, i)) {
                i2 = atomicInteger.get();
            } else {
                return;
            }
        }
    }
}
