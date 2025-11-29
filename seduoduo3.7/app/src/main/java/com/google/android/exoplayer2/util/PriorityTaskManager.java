package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* renamed from: a */
    public final Object f19531a = new Object();

    /* renamed from: b */
    public final PriorityQueue<Integer> f19532b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* renamed from: c */
    public int f19533c = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public static class PriorityTooLowException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public PriorityTooLowException(int r3, int r4) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 60
                r0.<init>(r1)
                java.lang.String r1 = "Priority too low [priority="
                r0.append(r1)
                r0.append(r3)
                java.lang.String r3 = ", highest="
                r0.append(r3)
                r0.append(r4)
                java.lang.String r3 = "]"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException.<init>(int, int):void");
        }
    }

    /* renamed from: a */
    public void m25465a(int i) {
        synchronized (this.f19531a) {
            this.f19532b.add(Integer.valueOf(i));
            this.f19533c = Math.max(this.f19533c, i);
        }
    }

    /* renamed from: b */
    public void m25464b(int i) throws InterruptedException {
        synchronized (this.f19531a) {
            while (this.f19533c != i) {
                this.f19531a.wait();
            }
        }
    }

    /* renamed from: c */
    public void m25463c(int i) throws PriorityTooLowException {
        synchronized (this.f19531a) {
            if (this.f19533c != i) {
                throw new PriorityTooLowException(i, this.f19533c);
            }
        }
    }

    /* renamed from: d */
    public void m25462d(int i) {
        int i2;
        synchronized (this.f19531a) {
            this.f19532b.remove(Integer.valueOf(i));
            if (this.f19532b.isEmpty()) {
                i2 = Integer.MIN_VALUE;
            } else {
                Integer peek = this.f19532b.peek();
                Util.m25335a(peek);
                i2 = peek.intValue();
            }
            this.f19533c = i2;
            this.f19531a.notifyAll();
        }
    }
}
