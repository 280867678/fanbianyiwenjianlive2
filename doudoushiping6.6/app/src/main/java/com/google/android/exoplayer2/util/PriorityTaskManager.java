package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes4.dex */
public final class PriorityTaskManager {

    /* renamed from: a */
    private final Object f22466a = new Object();

    /* renamed from: b */
    private final PriorityQueue<Integer> f22467b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    private int f22468c = Integer.MIN_VALUE;

    /* loaded from: classes4.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    /* renamed from: a */
    public void m47835a(int i) {
        synchronized (this.f22466a) {
            this.f22467b.add(Integer.valueOf(i));
            this.f22468c = Math.max(this.f22468c, i);
        }
    }

    /* renamed from: b */
    public void m47834b(int i) throws InterruptedException {
        synchronized (this.f22466a) {
            while (this.f22468c != i) {
                this.f22466a.wait();
            }
        }
    }

    /* renamed from: c */
    public boolean m47833c(int i) {
        boolean z;
        synchronized (this.f22466a) {
            z = this.f22468c == i;
        }
        return z;
    }

    /* renamed from: d */
    public void m47832d(int i) throws PriorityTooLowException {
        synchronized (this.f22466a) {
            if (this.f22468c != i) {
                throw new PriorityTooLowException(i, this.f22468c);
            }
        }
    }

    /* renamed from: e */
    public void m47831e(int i) {
        synchronized (this.f22466a) {
            this.f22467b.remove(Integer.valueOf(i));
            this.f22468c = this.f22467b.isEmpty() ? Integer.MIN_VALUE : this.f22467b.peek().intValue();
            this.f22466a.notifyAll();
        }
    }
}
