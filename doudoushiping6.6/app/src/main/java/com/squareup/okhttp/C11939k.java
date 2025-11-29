package com.squareup.okhttp;

import com.squareup.okhttp.C11820e;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.p331a.C11849f;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.squareup.okhttp.k */
/* loaded from: classes5.dex */
public final class C11939k {

    /* renamed from: c */
    private ExecutorService f40628c;

    /* renamed from: a */
    private int f40626a = 64;

    /* renamed from: b */
    private int f40627b = 5;

    /* renamed from: d */
    private final Deque<C11820e.C11822a> f40629d = new ArrayDeque();

    /* renamed from: e */
    private final Deque<C11820e.C11822a> f40630e = new ArrayDeque();

    public C11939k(ExecutorService executorService) {
        this.f40628c = executorService;
    }

    public C11939k() {
    }

    /* renamed from: a */
    public synchronized ExecutorService m32099a() {
        if (this.f40628c == null) {
            this.f40628c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C11892i.m32360a("OkHttp Dispatcher", false));
        }
        return this.f40628c;
    }

    /* renamed from: a */
    public synchronized void m32098a(int i) {
        if (i >= 1) {
            this.f40626a = i;
            m32090d();
        } else {
            throw new IllegalArgumentException("max < 1: " + i);
        }
    }

    /* renamed from: b */
    public synchronized int m32095b() {
        return this.f40626a;
    }

    /* renamed from: b */
    public synchronized void m32094b(int i) {
        if (i >= 1) {
            this.f40627b = i;
            m32090d();
        } else {
            throw new IllegalArgumentException("max < 1: " + i);
        }
    }

    /* renamed from: c */
    public synchronized int m32092c() {
        return this.f40627b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m32097a(C11820e.C11822a aVar) {
        if (this.f40630e.size() >= this.f40626a || m32091c(aVar) >= this.f40627b) {
            this.f40629d.add(aVar);
        } else {
            this.f40630e.add(aVar);
            m32099a().execute(aVar);
        }
    }

    /* renamed from: a */
    public synchronized void m32096a(Object obj) {
        Iterator<C11820e.C11822a> it2 = this.f40629d.iterator();
        while (it2.hasNext()) {
            if (C11892i.m32363a(obj, it2.next().m32694c())) {
                it2.remove();
            }
        }
        for (C11820e.C11822a aVar : this.f40630e) {
            if (C11892i.m32363a(obj, aVar.m32694c())) {
                aVar.m32693d().f40138a = true;
                C11849f fVar = aVar.m32693d().f40139b;
                if (fVar != null) {
                    fVar.m32563n();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m32093b(C11820e.C11822a aVar) {
        if (this.f40630e.remove(aVar)) {
            m32090d();
        } else {
            throw new AssertionError("AsyncCall wasn't running!");
        }
    }

    /* renamed from: d */
    private void m32090d() {
        if (this.f40630e.size() < this.f40626a && !this.f40629d.isEmpty()) {
            Iterator<C11820e.C11822a> it2 = this.f40629d.iterator();
            while (it2.hasNext()) {
                C11820e.C11822a next = it2.next();
                if (m32091c(next) < this.f40627b) {
                    it2.remove();
                    this.f40630e.add(next);
                    m32099a().execute(next);
                }
                if (this.f40630e.size() >= this.f40626a) {
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    private int m32091c(C11820e.C11822a aVar) {
        int i = 0;
        for (C11820e.C11822a aVar2 : this.f40630e) {
            if (aVar2.m32696a().equals(aVar.m32696a())) {
                i++;
            }
        }
        return i;
    }
}
