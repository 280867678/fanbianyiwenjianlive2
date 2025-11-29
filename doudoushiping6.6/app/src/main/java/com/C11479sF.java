package com;

import arm.hk;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ۢۢۖۢۢۖۖۖۢۖۖۖۢۖۖۢۖۢۢۖۢۖۢۢۖۢۢۢۖۢ */
/* renamed from: com.sF */
/* loaded from: classes6.dex */
public final class C11479sF {

    /* renamed from: c */
    public ExecutorService f39286c;

    /* renamed from: a */
    public int f39284a = 64;

    /* renamed from: b */
    public int f39285b = 5;

    /* renamed from: d */
    public final Deque<hk.a> f39287d = new ArrayDeque();

    /* renamed from: e */
    public final Deque<hk.a> f39288e = new ArrayDeque();

    /* renamed from: f */
    public final Deque<hk> f39289f = new ArrayDeque();

    /* renamed from: a */
    public synchronized ExecutorService m33468a() {
        if (this.f39286c == null) {
            this.f39286c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C8600oh.m42073a("OkHttp Dispatcher", false));
        }
        return this.f39286c;
    }

    /* renamed from: a */
    public synchronized void m33467a(C4683fY fYVar) {
        if (this.f39288e.size() >= this.f39284a || m33463b(fYVar) >= this.f39285b) {
            this.f39287d.add(fYVar);
        } else {
            this.f39288e.add(fYVar);
            m33468a().execute(fYVar);
        }
    }

    /* renamed from: a */
    public synchronized void m33466a(C5196ga gaVar) {
        this.f39289f.add(gaVar);
    }

    /* renamed from: a */
    public final <T> void m33465a(Deque<T> deque, T t, boolean z) {
        synchronized (this) {
            if (deque.remove(t)) {
                if (z) {
                    m33464b();
                }
                m33462c();
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
    }

    /* renamed from: b */
    public final int m33463b(C4683fY fYVar) {
        Iterator<hk.a> it2 = this.f39288e.iterator();
        int i = 0;
        while (it2.hasNext()) {
            if (it2.next().f13643c.f15453c.f15409a.f13106d.equals(fYVar.f13643c.f15453c.f15409a.f13106d)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public final void m33464b() {
        if (this.f39288e.size() < this.f39284a && !this.f39287d.isEmpty()) {
            Iterator<hk.a> it2 = this.f39287d.iterator();
            while (it2.hasNext()) {
                hk.a aVar = (C4683fY) it2.next();
                if (m33463b(aVar) < this.f39285b) {
                    it2.remove();
                    this.f39288e.add(aVar);
                    m33468a().execute(aVar);
                }
                if (this.f39288e.size() >= this.f39284a) {
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    public synchronized int m33462c() {
        return this.f39288e.size() + this.f39289f.size();
    }
}
