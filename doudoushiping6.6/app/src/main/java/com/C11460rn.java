package com;

import arm.wa;
import java.util.Queue;

/* compiled from: ۖۖۖۢۖۢۖۖۢۖۢۖۖۢۖۢۢۖۢۢۖۖۖۢۖۢۢۖۖۖ */
/* renamed from: com.rn */
/* loaded from: classes6.dex */
public final class C11460rn<A> {

    /* renamed from: d */
    public static final Queue<wa.b<?>> f39209d = C12065tH.m31490a(0);

    /* renamed from: a */
    public int f39210a;

    /* renamed from: b */
    public int f39211b;

    /* renamed from: c */
    public A f39212c;

    /* renamed from: a */
    public static <A> wa.b<A> m33481a(A a, int i, int i2) {
        C11460rn poll;
        synchronized (f39209d) {
            poll = f39209d.poll();
        }
        if (poll == null) {
            poll = new C11460rn();
        }
        poll.f39212c = a;
        poll.f39211b = i;
        poll.f39210a = i2;
        return poll;
    }

    /* renamed from: a */
    public void m33482a() {
        synchronized (f39209d) {
            f39209d.offer(this);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11460rn)) {
            return false;
        }
        C11460rn rnVar = (C11460rn) obj;
        return this.f39211b == rnVar.f39211b && this.f39210a == rnVar.f39210a && this.f39212c.equals(rnVar.f39212c);
    }

    public int hashCode() {
        return this.f39212c.hashCode() + (((this.f39210a * 31) + this.f39211b) * 31);
    }
}
