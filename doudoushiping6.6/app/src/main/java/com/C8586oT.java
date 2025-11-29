package com;

import arm.al;
import arm.el;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ۖۖۢۖۖۖۢۖۢۢۢۖۢۢۖۖۢۢۢۖۖۢۖۢۢۖۢۢۖۢ */
/* renamed from: com.oT */
/* loaded from: classes6.dex */
public final class C8586oT {

    /* renamed from: g */
    public static final Executor f27674g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C8600oh.m42073a("OkHttp ConnectionPool", true));

    /* renamed from: b */
    public final long f27676b;

    /* renamed from: f */
    public boolean f27680f;

    /* renamed from: c */
    public final Runnable f27677c = new RunnableC8585oS(this);

    /* renamed from: d */
    public final Deque<al> f27678d = new ArrayDeque();

    /* renamed from: e */
    public final C3488bc f27679e = new C3488bc();

    /* renamed from: a */
    public final int f27675a = 5;

    public C8586oT() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f27676b = timeUnit.toNanos(5L);
    }

    /* renamed from: a */
    public long m42094a(long j) {
        synchronized (this) {
            Iterator<al> it2 = this.f27678d.iterator();
            C2414ah ahVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            while (it2.hasNext()) {
                C2414ah ahVar2 = (C2414ah) it2.next();
                if (m42093a(ahVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - ahVar2.f4552o;
                    if (j3 > j2) {
                        ahVar = ahVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f27676b && i <= this.f27675a) {
                if (i > 0) {
                    return this.f27676b - j2;
                } else if (i2 > 0) {
                    return this.f27676b;
                } else {
                    this.f27680f = false;
                    return -1L;
                }
            }
            this.f27678d.remove(ahVar);
            C8600oh.m42071a(ahVar.f4542e);
            return 0L;
        }
    }

    /* renamed from: a */
    public final int m42093a(C2414ah ahVar, long j) {
        List<Reference<el>> list = ahVar.f4551n;
        int i = 0;
        while (i < list.size()) {
            Reference<el> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                StringBuilder a = C7565hQ.m44562a("A connection to ");
                a.append(ahVar.f4540c.f26228a.f25481a);
                a.append(" was leaked. Did you forget to close a response body?");
                C7631hx.f25459a.mo44266a(a.toString(), ((C4376dP) reference).f12824a);
                list.remove(i);
                ahVar.f4548k = true;
                if (list.isEmpty()) {
                    ahVar.f4552o = j - this.f27676b;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
