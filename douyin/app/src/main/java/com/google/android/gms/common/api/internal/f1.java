package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.f;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class f1 implements s1, i3 {

    /* renamed from: c  reason: collision with root package name */
    private final Lock f5806c;

    /* renamed from: d  reason: collision with root package name */
    private final Condition f5807d;
    private final Context e;
    private final e f;
    private final h1 g;
    final Map<a.c<?>, a.f> h;
    private final f j;
    private final Map<a<?>, Boolean> k;
    private final a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> l;
    private volatile e1 m;
    int o;
    final w0 p;
    final t1 q;
    final Map<a.c<?>, ConnectionResult> i = new HashMap();
    private ConnectionResult n = null;

    public f1(Context context, w0 w0Var, Lock lock, Looper looper, e eVar, Map<a.c<?>, a.f> map, f fVar, Map<a<?>, Boolean> map2, a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> aVar, ArrayList<h3> arrayList, t1 t1Var) {
        this.e = context;
        this.f5806c = lock;
        this.f = eVar;
        this.h = map;
        this.j = fVar;
        this.k = map2;
        this.l = aVar;
        this.p = w0Var;
        this.q = t1Var;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            h3 h3Var = arrayList.get(i);
            i++;
            h3Var.a(this);
        }
        this.g = new h1(this, looper);
        this.f5807d = lock.newCondition();
        this.m = new v0(this);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final <A extends a.b, T extends d.a<? extends p, A>> T a(@NonNull T t) {
        t.g();
        return (T) this.m.a((e1) t);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean a(s sVar) {
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T b(@NonNull T t) {
        t.g();
        return (T) this.m.b(t);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void c() {
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final void connect() {
        this.m.connect();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final ConnectionResult d() {
        connect();
        while (a()) {
            try {
                this.f5807d.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (isConnected()) {
            return ConnectionResult.O0;
        }
        ConnectionResult connectionResult = this.n;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final void disconnect() {
        if (this.m.disconnect()) {
            this.i.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        this.f5806c.lock();
        try {
            this.m = new k0(this, this.j, this.k, this.f, this.l, this.f5806c, this.e);
            this.m.a();
            this.f5807d.signalAll();
        } finally {
            this.f5806c.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        this.f5806c.lock();
        try {
            this.p.m();
            this.m = new h0(this);
            this.m.a();
            this.f5807d.signalAll();
        } finally {
            this.f5806c.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void g(int i) {
        this.f5806c.lock();
        try {
            this.m.g(i);
        } finally {
            this.f5806c.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean isConnected() {
        return this.m instanceof h0;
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
                nanos = this.f5807d.awaitNanos(nanos);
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
        ConnectionResult connectionResult = this.n;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final void b() {
        if (isConnected()) {
            ((h0) this.m).b();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @Nullable
    @GuardedBy("mLock")
    public final ConnectionResult a(@NonNull a<?> aVar) {
        a.c<?> a2 = aVar.a();
        if (!this.h.containsKey(a2)) {
            return null;
        }
        if (this.h.get(a2).isConnected()) {
            return ConnectionResult.O0;
        }
        if (this.i.containsKey(a2)) {
            return this.i.get(a2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(ConnectionResult connectionResult) {
        this.f5806c.lock();
        try {
            this.n = connectionResult;
            this.m = new v0(this);
            this.m.a();
            this.f5807d.signalAll();
        } finally {
            this.f5806c.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean a() {
        return this.m instanceof k0;
    }

    @Override // com.google.android.gms.common.api.internal.i3
    public final void a(@NonNull ConnectionResult connectionResult, @NonNull a<?> aVar, boolean z) {
        this.f5806c.lock();
        try {
            this.m.a(connectionResult, aVar, z);
        } finally {
            this.f5806c.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void a(@Nullable Bundle bundle) {
        this.f5806c.lock();
        try {
            this.m.a(bundle);
        } finally {
            this.f5806c.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(g1 g1Var) {
        this.g.sendMessage(this.g.obtainMessage(1, g1Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(RuntimeException runtimeException) {
        this.g.sendMessage(this.g.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String concat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        for (a<?> aVar : this.k.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) aVar.b()).println(":");
            this.h.get(aVar.a()).a(concat, fileDescriptor, printWriter, strArr);
        }
    }
}
