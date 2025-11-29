package com;

import arm.aa;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: ۢۖۖۢۖۖۖۖۖۖۖۖۖۢۢۖۖۢۢۖۢۖۖۢۖۢۖۢۢۢ */
/* renamed from: com.C */
/* loaded from: classes6.dex */
public class C2015C {

    /* renamed from: a */
    public final Queue<aa.a> f4002a = new ArrayDeque();

    /* renamed from: a */
    public C2014B m68472a() {
        C2014B poll;
        synchronized (this.f4002a) {
            poll = this.f4002a.poll();
        }
        return poll == null ? new C2014B() : poll;
    }

    /* renamed from: a */
    public void m68471a(C2014B b) {
        synchronized (this.f4002a) {
            if (this.f4002a.size() < 10) {
                this.f4002a.offer(b);
            }
        }
    }
}
