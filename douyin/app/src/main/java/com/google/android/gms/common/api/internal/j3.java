package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.internal.base.o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j3 implements s1 {

    /* renamed from: c  reason: collision with root package name */
    private final Context f5834c;

    /* renamed from: d  reason: collision with root package name */
    private final w0 f5835d;
    private final Looper e;
    private final f1 f;
    private final f1 g;
    private final Map<a.c<?>, f1> h;
    private final a.f j;
    private Bundle k;
    private final Lock o;
    private final Set<s> i = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult l = null;
    private ConnectionResult m = null;
    private boolean n = false;
    @GuardedBy("mLock")
    private int p = 0;

    private j3(Context context, w0 w0Var, Lock lock, Looper looper, e eVar, Map<a.c<?>, a.f> map, Map<a.c<?>, a.f> map2, f fVar, a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> aVar, a.f fVar2, ArrayList<h3> arrayList, ArrayList<h3> arrayList2, Map<a<?>, Boolean> map3, Map<a<?>, Boolean> map4) {
        this.f5834c = context;
        this.f5835d = w0Var;
        this.o = lock;
        this.e = looper;
        this.j = fVar2;
        this.f = new f1(context, this.f5835d, lock, looper, eVar, map2, null, map4, null, arrayList2, new l3(this, null));
        this.g = new f1(context, this.f5835d, lock, looper, eVar, map, fVar, map3, aVar, arrayList, new m3(this, null));
        b.b.a aVar2 = new b.b.a();
        for (a.c<?> cVar : map2.keySet()) {
            aVar2.put(cVar, this.f);
        }
        for (a.c<?> cVar2 : map.keySet()) {
            aVar2.put(cVar2, this.g);
        }
        this.h = Collections.unmodifiableMap(aVar2);
    }

    public static j3 a(Context context, w0 w0Var, Lock lock, Looper looper, e eVar, Map<a.c<?>, a.f> map, f fVar, Map<a<?>, Boolean> map2, a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> aVar, ArrayList<h3> arrayList) {
        b.b.a aVar2 = new b.b.a();
        b.b.a aVar3 = new b.b.a();
        a.f fVar2 = null;
        for (Map.Entry<a.c<?>, a.f> entry : map.entrySet()) {
            a.f value = entry.getValue();
            if (value.c()) {
                fVar2 = value;
            }
            if (value.k()) {
                aVar2.put(entry.getKey(), value);
            } else {
                aVar3.put(entry.getKey(), value);
            }
        }
        a0.b(!aVar2.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        b.b.a aVar4 = new b.b.a();
        b.b.a aVar5 = new b.b.a();
        for (a<?> aVar6 : map2.keySet()) {
            a.c<?> a2 = aVar6.a();
            if (aVar2.containsKey(a2)) {
                aVar4.put(aVar6, map2.get(aVar6));
            } else if (aVar3.containsKey(a2)) {
                aVar5.put(aVar6, map2.get(aVar6));
            } else {
                throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            h3 h3Var = arrayList.get(i);
            i++;
            h3 h3Var2 = h3Var;
            if (aVar4.containsKey(h3Var2.f5827c)) {
                arrayList2.add(h3Var2);
            } else if (aVar5.containsKey(h3Var2.f5827c)) {
                arrayList3.add(h3Var2);
            } else {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }
        }
        return new j3(context, w0Var, lock, looper, eVar, aVar2, aVar3, fVar, aVar, fVar2, arrayList2, arrayList3, aVar4, aVar5);
    }

    @Nullable
    private final PendingIntent e() {
        if (this.j == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f5834c, System.identityHashCode(this.f5835d), this.j.j(), 134217728);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void f() {
        ConnectionResult connectionResult;
        if (b(this.l)) {
            if (b(this.m) || h()) {
                int i = this.p;
                if (i != 1) {
                    if (i != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.p = 0;
                        return;
                    }
                    this.f5835d.a(this.k);
                }
                g();
                this.p = 0;
                return;
            }
            ConnectionResult connectionResult2 = this.m;
            if (connectionResult2 == null) {
                return;
            }
            if (this.p == 1) {
                g();
                return;
            }
            a(connectionResult2);
            this.f.disconnect();
        } else if (this.l == null || !b(this.m)) {
            ConnectionResult connectionResult3 = this.l;
            if (connectionResult3 != null && (connectionResult = this.m) != null) {
                if (this.g.o < this.f.o) {
                    connectionResult3 = connectionResult;
                }
                a(connectionResult3);
            }
        } else {
            this.g.disconnect();
            a(this.l);
        }
    }

    @GuardedBy("mLock")
    private final void g() {
        for (s sVar : this.i) {
            sVar.onComplete();
        }
        this.i.clear();
    }

    @GuardedBy("mLock")
    private final boolean h() {
        ConnectionResult connectionResult = this.m;
        return connectionResult != null && connectionResult.X() == 4;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T b(@NonNull T t) {
        if (!c((d.a<? extends p, ? extends a.b>) t)) {
            return (T) this.f.b((f1) t);
        }
        if (!h()) {
            return (T) this.g.b((f1) t);
        }
        t.a(new Status(4, null, e()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void c() {
        this.o.lock();
        try {
            boolean a2 = a();
            this.g.disconnect();
            this.m = new ConnectionResult(4);
            if (a2) {
                new o(this.e).post(new k3(this));
            } else {
                g();
            }
        } finally {
            this.o.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final void connect() {
        this.p = 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.f.connect();
        this.g.connect();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final ConnectionResult d() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final void disconnect() {
        this.m = null;
        this.l = null;
        this.p = 0;
        this.f.disconnect();
        this.g.disconnect();
        g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r2.p == 1) goto L_0x0022;
     */
    @Override // com.google.android.gms.common.api.internal.s1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isConnected() {
        /*
            r2 = this;
            java.util.concurrent.locks.Lock r0 = r2.o
            r0.lock()
            com.google.android.gms.common.api.internal.f1 r0 = r2.f     // Catch: all -> 0x0028
            boolean r0 = r0.isConnected()     // Catch: all -> 0x0028
            r1 = 1
            if (r0 == 0) goto L_0x0021
            com.google.android.gms.common.api.internal.f1 r0 = r2.g     // Catch: all -> 0x0028
            boolean r0 = r0.isConnected()     // Catch: all -> 0x0028
            if (r0 != 0) goto L_0x0022
            boolean r0 = r2.h()     // Catch: all -> 0x0028
            if (r0 != 0) goto L_0x0022
            int r0 = r2.p     // Catch: all -> 0x0028
            if (r0 != r1) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            java.util.concurrent.locks.Lock r0 = r2.o
            r0.unlock()
            return r1
        L_0x0028:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r2.o
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.j3.isConnected():boolean");
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final void b() {
        this.f.b();
        this.g.b();
    }

    private static boolean b(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.b0();
    }

    private final boolean c(d.a<? extends p, ? extends a.b> aVar) {
        a.c<? extends a.b> i = aVar.i();
        a0.a(this.h.containsKey(i), "GoogleApiClient is not configured to use the API required for this call.");
        return this.h.get(i).equals(this.g);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final <A extends a.b, T extends d.a<? extends p, A>> T a(@NonNull T t) {
        if (!c((d.a<? extends p, ? extends a.b>) t)) {
            return (T) this.f.a((f1) t);
        }
        if (!h()) {
            return (T) this.g.a((f1) t);
        }
        t.a(new Status(4, null, e()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @Nullable
    @GuardedBy("mLock")
    public final ConnectionResult a(@NonNull a<?> aVar) {
        if (!this.h.get(aVar.a()).equals(this.g)) {
            return this.f.a(aVar);
        }
        if (h()) {
            return new ConnectionResult(4, e());
        }
        return this.g.a(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    @GuardedBy("mLock")
    public final ConnectionResult a(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean a() {
        this.o.lock();
        try {
            return this.p == 2;
        } finally {
            this.o.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean a(s sVar) {
        this.o.lock();
        try {
            if ((a() || isConnected()) && !this.g.isConnected()) {
                this.i.add(sVar);
                if (this.p == 0) {
                    this.p = 1;
                }
                this.m = null;
                this.g.connect();
                return true;
            }
            this.o.unlock();
            return false;
        } finally {
            this.o.unlock();
        }
    }

    @GuardedBy("mLock")
    private final void a(ConnectionResult connectionResult) {
        int i = this.p;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = 0;
            }
            this.f5835d.a(connectionResult);
        }
        g();
        this.p = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void a(int i, boolean z) {
        this.f5835d.a(i, z);
        this.m = null;
        this.l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Bundle bundle) {
        Bundle bundle2 = this.k;
        if (bundle2 == null) {
            this.k = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.g.a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f.a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }
}
