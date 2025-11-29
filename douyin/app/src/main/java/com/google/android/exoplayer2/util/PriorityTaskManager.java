package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* renamed from: a  reason: collision with root package name */
    private final Object f5624a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final PriorityQueue<Integer> f5625b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c  reason: collision with root package name */
    private int f5626c = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    public void a(int i) {
        synchronized (this.f5624a) {
            this.f5625b.add(Integer.valueOf(i));
            this.f5626c = Math.max(this.f5626c, i);
        }
    }

    public void b(int i) throws InterruptedException {
        synchronized (this.f5624a) {
            while (this.f5626c != i) {
                this.f5624a.wait();
            }
        }
    }

    public boolean c(int i) {
        boolean z;
        synchronized (this.f5624a) {
            z = this.f5626c == i;
        }
        return z;
    }

    public void d(int i) throws PriorityTooLowException {
        synchronized (this.f5624a) {
            if (this.f5626c != i) {
                throw new PriorityTooLowException(i, this.f5626c);
            }
        }
    }

    public void e(int i) {
        synchronized (this.f5624a) {
            this.f5625b.remove(Integer.valueOf(i));
            this.f5626c = this.f5625b.isEmpty() ? Integer.MIN_VALUE : this.f5625b.peek().intValue();
            this.f5624a.notifyAll();
        }
    }
}
