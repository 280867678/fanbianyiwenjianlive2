package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.f;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class o3 implements s1 {
    private final Map<a<?>, Boolean> e;
    private final g f;
    private final w0 g;
    private final Lock h;
    private final Looper i;
    private final e j;
    private final Condition k;
    private final f l;
    private final boolean m;
    private final boolean n;
    @GuardedBy("mLock")
    private boolean p;
    @GuardedBy("mLock")
    private Map<z2<?>, ConnectionResult> q;
    @GuardedBy("mLock")
    private Map<z2<?>, ConnectionResult> r;
    @GuardedBy("mLock")
    private a0 s;
    @GuardedBy("mLock")
    private ConnectionResult t;

    /* renamed from: c  reason: collision with root package name */
    private final Map<a.c<?>, n3<?>> f5862c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<a.c<?>, n3<?>> f5863d = new HashMap();
    private final Queue<d.a<?, ?>> o = new LinkedList();

    public o3(Context context, Lock lock, Looper looper, e eVar, Map<a.c<?>, a.f> map, f fVar, Map<a<?>, Boolean> map2, a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> aVar, ArrayList<h3> arrayList, w0 w0Var, boolean z) {
        this.h = lock;
        this.i = looper;
        this.k = lock.newCondition();
        this.j = eVar;
        this.g = w0Var;
        this.e = map2;
        this.l = fVar;
        this.m = z;
        HashMap hashMap = new HashMap();
        for (a<?> aVar2 : map2.keySet()) {
            hashMap.put(aVar2.a(), aVar2);
        }
        HashMap hashMap2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            h3 h3Var = arrayList.get(i);
            i++;
            h3 h3Var2 = h3Var;
            hashMap2.put(h3Var2.f5827c, h3Var2);
        }
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = true;
        boolean z5 = false;
        for (Map.Entry<a.c<?>, a.f> entry : map.entrySet()) {
            a aVar3 = (a) hashMap.get(entry.getKey());
            a.f value = entry.getValue();
            if (value.g()) {
                z4 = z4;
                z5 = !this.e.get(aVar3).booleanValue() ? true : z5;
                z3 = true;
            } else {
                z3 = z3;
                z5 = z5;
                z4 = false;
            }
            n3<?> n3Var = new n3<>(context, aVar3, looper, value, (h3) hashMap2.get(aVar3), fVar, aVar);
            this.f5862c.put(entry.getKey(), n3Var);
            if (value.k()) {
                this.f5863d.put(entry.getKey(), n3Var);
            }
        }
        this.n = (!z3 || z4 || z5) ? false : z2;
        this.f = g.e();
    }

    private final <T extends d.a<? extends p, ? extends a.b>> boolean c(@NonNull T t) {
        a.c<?> i = t.i();
        ConnectionResult a2 = a(i);
        if (a2 == null || a2.X() != 4) {
            return false;
        }
        t.a(new Status(4, null, this.f.a(this.f5862c.get(i).i(), System.identityHashCode(this.g))));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0005, B:5:0x000a, B:8:0x000f, B:9:0x0019, B:11:0x001f, B:13:0x002b), top: B:24:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean e() {
        /*
            r3 = this;
            java.util.concurrent.locks.Lock r0 = r3.h
            r0.lock()
            boolean r0 = r3.p     // Catch: all -> 0x0044
            r1 = 0
            if (r0 == 0) goto L_0x003e
            boolean r0 = r3.m     // Catch: all -> 0x0044
            if (r0 != 0) goto L_0x000f
            goto L_0x003e
        L_0x000f:
            java.util.Map<com.google.android.gms.common.api.a$c<?>, com.google.android.gms.common.api.internal.n3<?>> r0 = r3.f5863d     // Catch: all -> 0x0044
            java.util.Set r0 = r0.keySet()     // Catch: all -> 0x0044
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0044
        L_0x0019:
            boolean r2 = r0.hasNext()     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0037
            java.lang.Object r2 = r0.next()     // Catch: all -> 0x0044
            com.google.android.gms.common.api.a$c r2 = (com.google.android.gms.common.api.a.c) r2     // Catch: all -> 0x0044
            com.google.android.gms.common.ConnectionResult r2 = r3.a(r2)     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0031
            boolean r2 = r2.b0()     // Catch: all -> 0x0044
            if (r2 != 0) goto L_0x0019
        L_0x0031:
            java.util.concurrent.locks.Lock r0 = r3.h
            r0.unlock()
            return r1
        L_0x0037:
            java.util.concurrent.locks.Lock r0 = r3.h
            r0.unlock()
            r0 = 1
            return r0
        L_0x003e:
            java.util.concurrent.locks.Lock r0 = r3.h
            r0.unlock()
            return r1
        L_0x0044:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r3.h
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.o3.e():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void f() {
        f fVar = this.l;
        if (fVar == null) {
            this.g.t = Collections.emptySet();
            return;
        }
        HashSet hashSet = new HashSet(fVar.j());
        Map<a<?>, f.b> g = this.l.g();
        for (a<?> aVar : g.keySet()) {
            ConnectionResult a2 = a(aVar);
            if (a2 != null && a2.b0()) {
                hashSet.addAll(g.get(aVar).f6002a);
            }
        }
        this.g.t = hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void g() {
        while (!this.o.isEmpty()) {
            a((o3) this.o.remove());
        }
        this.g.a((Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    @GuardedBy("mLock")
    public final ConnectionResult h() {
        ConnectionResult connectionResult = null;
        ConnectionResult connectionResult2 = null;
        int i = 0;
        int i2 = 0;
        for (n3<?> n3Var : this.f5862c.values()) {
            a<?> d2 = n3Var.d();
            ConnectionResult connectionResult3 = this.q.get(n3Var.i());
            if (!connectionResult3.b0() && (!this.e.get(d2).booleanValue() || connectionResult3.a0() || this.j.c(connectionResult3.X()))) {
                if (connectionResult3.X() != 4 || !this.m) {
                    int a2 = d2.c().a();
                    if (connectionResult == null || i > a2) {
                        connectionResult = connectionResult3;
                        i = a2;
                    }
                } else {
                    int a3 = d2.c().a();
                    if (connectionResult2 == null || i2 > a3) {
                        connectionResult2 = connectionResult3;
                        i2 = a3;
                    }
                }
            }
        }
        return (connectionResult == null || connectionResult2 == null || i <= i2) ? connectionResult : connectionResult2;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final <A extends a.b, T extends d.a<? extends p, A>> T a(@NonNull T t) {
        a.c<A> i = t.i();
        if (this.m && c((o3) t)) {
            return t;
        }
        this.g.B.a(t);
        return (T) this.f5862c.get(i).c((n3<?>) t);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T b(@NonNull T t) {
        if (this.m && c((o3) t)) {
            return t;
        }
        if (!isConnected()) {
            this.o.add(t);
            return t;
        }
        this.g.B.a(t);
        return (T) this.f5862c.get(t.i()).b((n3<?>) t);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void b() {
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void connect() {
        this.h.lock();
        try {
            if (!this.p) {
                this.p = true;
                this.q = null;
                this.r = null;
                this.s = null;
                this.t = null;
                this.f.c();
                this.f.a(this.f5862c.values()).a(new com.google.android.gms.common.util.d0.a(this.i), new q3(this, null));
            }
        } finally {
            this.h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final ConnectionResult d() {
        connect();
        while (a()) {
            try {
                this.k.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (isConnected()) {
            return ConnectionResult.O0;
        }
        ConnectionResult connectionResult = this.t;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void disconnect() {
        this.h.lock();
        try {
            this.p = false;
            this.q = null;
            this.r = null;
            if (this.s != null) {
                this.s.a();
                this.s = null;
            }
            this.t = null;
            while (!this.o.isEmpty()) {
                d.a<?, ?> remove = this.o.remove();
                remove.a((t2) null);
                remove.b();
            }
            this.k.signalAll();
        } finally {
            this.h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean isConnected() {
        boolean z;
        this.h.lock();
        try {
            if (this.q != null) {
                if (this.t == null) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final ConnectionResult a(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (a()) {
            if (nanos <= 0) {
                disconnect();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.k.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (isConnected()) {
            return ConnectionResult.O0;
        }
        ConnectionResult connectionResult = this.t;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void c() {
        this.h.lock();
        try {
            this.f.a();
            if (this.s != null) {
                this.s.a();
                this.s = null;
            }
            if (this.r == null) {
                this.r = new b.b.a(this.f5863d.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            for (n3<?> n3Var : this.f5863d.values()) {
                this.r.put(n3Var.i(), connectionResult);
            }
            if (this.q != null) {
                this.q.putAll(this.r);
            }
        } finally {
            this.h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @Nullable
    public final ConnectionResult a(@NonNull a<?> aVar) {
        return a(aVar.a());
    }

    @Nullable
    private final ConnectionResult a(@NonNull a.c<?> cVar) {
        this.h.lock();
        try {
            n3<?> n3Var = this.f5862c.get(cVar);
            if (this.q != null && n3Var != null) {
                return this.q.get(n3Var.i());
            }
            this.h.unlock();
            return null;
        } finally {
            this.h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean a() {
        boolean z;
        this.h.lock();
        try {
            if (this.q == null) {
                if (this.p) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.h.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean a(s sVar) {
        this.h.lock();
        try {
            if (!this.p || e()) {
                this.h.unlock();
                return false;
            }
            this.f.c();
            this.s = new a0(this, sVar);
            this.f.a(this.f5863d.values()).a(new com.google.android.gms.common.util.d0.a(this.i), this.s);
            this.h.unlock();
            return true;
        } catch (Throwable th) {
            this.h.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(n3<?> n3Var, ConnectionResult connectionResult) {
        return !connectionResult.b0() && !connectionResult.a0() && this.e.get(n3Var.d()).booleanValue() && n3Var.j().g() && this.j.c(connectionResult.X());
    }
}
