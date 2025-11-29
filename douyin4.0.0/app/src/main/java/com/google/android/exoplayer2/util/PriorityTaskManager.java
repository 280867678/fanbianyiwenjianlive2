package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* renamed from: a */
    private final Object f20349a = new Object();

    /* renamed from: b */
    private final PriorityQueue<Integer> f20350b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    private int f20351c = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    /* renamed from: a */
    public void m23000a(int i) {
        synchronized (this.f20349a) {
            this.f20350b.add(Integer.valueOf(i));
            this.f20351c = Math.max(this.f20351c, i);
        }
    }

    /* renamed from: b */
    public void m22999b(int i) throws InterruptedException {
        synchronized (this.f20349a) {
            while (this.f20351c != i) {
                this.f20349a.wait();
            }
        }
    }

    /* renamed from: c */
    public boolean m22998c(int i) {
        boolean z;
        synchronized (this.f20349a) {
            z = this.f20351c == i;
        }
        return z;
    }

    /* renamed from: d */
    public void m22997d(int i) throws PriorityTooLowException {
        synchronized (this.f20349a) {
            if (this.f20351c != i) {
                throw new PriorityTooLowException(i, this.f20351c);
            }
        }
    }

    /* renamed from: e */
    public void m22996e(int i) {
        synchronized (this.f20349a) {
            this.f20350b.remove(Integer.valueOf(i));
            this.f20351c = this.f20350b.isEmpty() ? Integer.MIN_VALUE : this.f20350b.peek().intValue();
            this.f20349a.notifyAll();
        }
    }
}
