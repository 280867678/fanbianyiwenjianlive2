package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* renamed from: a */
    private final Object f18323a = new Object();

    /* renamed from: b */
    private final PriorityQueue<Integer> f18324b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    private int f18325c = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    /* renamed from: a */
    public void m20415a(int i) {
        synchronized (this.f18323a) {
            this.f18324b.add(Integer.valueOf(i));
            this.f18325c = Math.max(this.f18325c, i);
        }
    }

    /* renamed from: b */
    public void m20414b(int i) throws InterruptedException {
        synchronized (this.f18323a) {
            while (this.f18325c != i) {
                this.f18323a.wait();
            }
        }
    }

    /* renamed from: c */
    public boolean m20413c(int i) {
        boolean z;
        synchronized (this.f18323a) {
            z = this.f18325c == i;
        }
        return z;
    }

    /* renamed from: d */
    public void m20412d(int i) throws PriorityTooLowException {
        synchronized (this.f18323a) {
            if (this.f18325c != i) {
                throw new PriorityTooLowException(i, this.f18325c);
            }
        }
    }

    /* renamed from: e */
    public void m20411e(int i) {
        synchronized (this.f18323a) {
            this.f18324b.remove(Integer.valueOf(i));
            this.f18325c = this.f18324b.isEmpty() ? Integer.MIN_VALUE : this.f18324b.peek().intValue();
            this.f18323a.notifyAll();
        }
    }
}
