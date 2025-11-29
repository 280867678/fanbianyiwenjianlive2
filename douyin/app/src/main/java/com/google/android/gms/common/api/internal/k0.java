package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.e;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.signin.internal.zaj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class k0 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final f1 f5836a;

    /* renamed from: b  reason: collision with root package name */
    private final Lock f5837b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f5838c;

    /* renamed from: d  reason: collision with root package name */
    private final e f5839d;
    private ConnectionResult e;
    private int f;
    private int h;
    private c.c.a.a.g.e k;
    private boolean l;
    private boolean m;
    private boolean n;
    private p o;
    private boolean p;
    private boolean q;
    private final f r;
    private final Map<a<?>, Boolean> s;
    private final a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> t;
    private int g = 0;
    private final Bundle i = new Bundle();
    private final Set<a.c> j = new HashSet();
    private ArrayList<Future<?>> u = new ArrayList<>();

    public k0(f1 f1Var, f fVar, Map<a<?>, Boolean> map, e eVar, a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> aVar, Lock lock, Context context) {
        this.f5836a = f1Var;
        this.r = fVar;
        this.s = map;
        this.f5839d = eVar;
        this.t = aVar;
        this.f5837b = lock;
        this.f5838c = context;
    }

    private static String b(int i) {
        return i != 0 ? i != 1 ? "UNKNOWN" : "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final boolean b() {
        this.h--;
        int i = this.h;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GoogleApiClientConnecting", this.f5836a.p.o());
            Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            b(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.e;
        if (connectionResult == null) {
            return true;
        }
        this.f5836a.o = this.f;
        b(connectionResult);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void c() {
        if (this.h == 0) {
            if (!this.m || this.n) {
                ArrayList arrayList = new ArrayList();
                this.g = 1;
                this.h = this.f5836a.h.size();
                for (a.c<?> cVar : this.f5836a.h.keySet()) {
                    if (!this.f5836a.i.containsKey(cVar)) {
                        arrayList.add(this.f5836a.h.get(cVar));
                    } else if (b()) {
                        d();
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.u.add(i1.a().submit(new q0(this, arrayList)));
                }
            }
        }
    }

    @GuardedBy("mLock")
    private final void d() {
        this.f5836a.f();
        i1.a().execute(new l0(this));
        c.c.a.a.g.e eVar = this.k;
        if (eVar != null) {
            if (this.p) {
                eVar.a(this.o, this.q);
            }
            a(false);
        }
        for (a.c<?> cVar : this.f5836a.i.keySet()) {
            this.f5836a.h.get(cVar).disconnect();
        }
        this.f5836a.q.a(this.i.isEmpty() ? null : this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void e() {
        this.m = false;
        this.f5836a.p.t = Collections.emptySet();
        for (a.c<?> cVar : this.j) {
            if (!this.f5836a.i.containsKey(cVar)) {
                this.f5836a.i.put(cVar, new ConnectionResult(17, null));
            }
        }
    }

    private final void f() {
        ArrayList<Future<?>> arrayList = this.u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Future<?> future = arrayList.get(i);
            i++;
            future.cancel(true);
        }
        this.u.clear();
    }

    @Override // com.google.android.gms.common.api.internal.e1
    @GuardedBy("mLock")
    public final void a() {
        this.f5836a.i.clear();
        this.m = false;
        this.e = null;
        this.g = 0;
        this.l = true;
        this.n = false;
        this.p = false;
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (a<?> aVar : this.s.keySet()) {
            a.f fVar = this.f5836a.h.get(aVar.a());
            z |= aVar.c().a() == 1;
            boolean booleanValue = this.s.get(aVar).booleanValue();
            if (fVar.k()) {
                this.m = true;
                if (booleanValue) {
                    this.j.add(aVar.a());
                } else {
                    this.l = false;
                }
            }
            hashMap.put(fVar, new m0(this, aVar, booleanValue));
        }
        if (z) {
            this.m = false;
        }
        if (this.m) {
            this.r.a(Integer.valueOf(System.identityHashCode(this.f5836a.p)));
            t0 t0Var = new t0(this, null);
            a.AbstractC0213a<? extends c.c.a.a.g.e, c.c.a.a.g.a> aVar2 = this.t;
            Context context = this.f5838c;
            Looper f = this.f5836a.p.f();
            f fVar2 = this.r;
            this.k = (c.c.a.a.g.e) aVar2.a(context, f, fVar2, fVar2.k(), t0Var, t0Var);
        }
        this.h = this.f5836a.h.size();
        this.u.add(i1.a().submit(new n0(this, hashMap)));
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final void connect() {
    }

    @Override // com.google.android.gms.common.api.internal.e1
    @GuardedBy("mLock")
    public final boolean disconnect() {
        f();
        a(true);
        this.f5836a.a((ConnectionResult) null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    @GuardedBy("mLock")
    public final void g(int i) {
        b(new ConnectionResult(8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<Scope> g() {
        f fVar = this.r;
        if (fVar == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(fVar.j());
        Map<a<?>, f.b> g = this.r.g();
        for (a<?> aVar : g.keySet()) {
            if (!this.f5836a.i.containsKey(aVar.a())) {
                hashSet.addAll(g.get(aVar).f6002a);
            }
        }
        return hashSet;
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final <A extends a.b, R extends com.google.android.gms.common.api.p, T extends d.a<R, A>> T b(T t) {
        this.f5836a.p.l.add(t);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
        if ((r5.a0() || r4.f5839d.a(r5.X()) != null) != false) goto L_0x0024;
     */
    @javax.annotation.concurrent.GuardedBy("mLock")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.google.android.gms.common.ConnectionResult r5, com.google.android.gms.common.api.a<?> r6, boolean r7) {
        /*
            r4 = this;
            com.google.android.gms.common.api.a$e r0 = r6.c()
            int r0 = r0.a()
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L_0x0024
            boolean r7 = r5.a0()
            if (r7 == 0) goto L_0x0014
        L_0x0012:
            r7 = 1
            goto L_0x0022
        L_0x0014:
            com.google.android.gms.common.e r7 = r4.f5839d
            int r3 = r5.X()
            android.content.Intent r7 = r7.a(r3)
            if (r7 == 0) goto L_0x0021
            goto L_0x0012
        L_0x0021:
            r7 = 0
        L_0x0022:
            if (r7 == 0) goto L_0x002d
        L_0x0024:
            com.google.android.gms.common.ConnectionResult r7 = r4.e
            if (r7 == 0) goto L_0x002c
            int r7 = r4.f
            if (r0 >= r7) goto L_0x002d
        L_0x002c:
            r1 = 1
        L_0x002d:
            if (r1 == 0) goto L_0x0033
            r4.e = r5
            r4.f = r0
        L_0x0033:
            com.google.android.gms.common.api.internal.f1 r7 = r4.f5836a
            java.util.Map<com.google.android.gms.common.api.a$c<?>, com.google.android.gms.common.ConnectionResult> r7 = r7.i
            com.google.android.gms.common.api.a$c r6 = r6.a()
            r7.put(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.k0.b(com.google.android.gms.common.ConnectionResult, com.google.android.gms.common.api.a, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void b(ConnectionResult connectionResult) {
        f();
        a(!connectionResult.a0());
        this.f5836a.a(connectionResult);
        this.f5836a.q.a(connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final void a(zaj zajVar) {
        if (a(0)) {
            ConnectionResult X = zajVar.X();
            if (X.b0()) {
                ResolveAccountResponse Y = zajVar.Y();
                ConnectionResult Y2 = Y.Y();
                if (!Y2.b0()) {
                    String valueOf = String.valueOf(Y2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                    sb.append("Sign-in succeeded with resolve account failure: ");
                    sb.append(valueOf);
                    Log.wtf("GoogleApiClientConnecting", sb.toString(), new Exception());
                    b(Y2);
                    return;
                }
                this.n = true;
                this.o = Y.X();
                this.p = Y.Z();
                this.q = Y.a0();
                c();
            } else if (a(X)) {
                e();
                c();
            } else {
                b(X);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1
    @GuardedBy("mLock")
    public final void a(Bundle bundle) {
        if (a(1)) {
            if (bundle != null) {
                this.i.putAll(bundle);
            }
            if (b()) {
                d();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1
    @GuardedBy("mLock")
    public final void a(ConnectionResult connectionResult, a<?> aVar, boolean z) {
        if (a(1)) {
            b(connectionResult, aVar, z);
            if (b()) {
                d();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.e1
    public final <A extends a.b, T extends d.a<? extends com.google.android.gms.common.api.p, A>> T a(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final boolean a(ConnectionResult connectionResult) {
        return this.l && !connectionResult.a0();
    }

    @GuardedBy("mLock")
    private final void a(boolean z) {
        c.c.a.a.g.e eVar = this.k;
        if (eVar != null) {
            if (eVar.isConnected() && z) {
                this.k.e();
            }
            this.k.disconnect();
            if (this.r.m()) {
                this.k = null;
            }
            this.o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    public final boolean a(int i) {
        if (this.g == i) {
            return true;
        }
        Log.w("GoogleApiClientConnecting", this.f5836a.p.o());
        String valueOf = String.valueOf(this);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("Unexpected callback in ");
        sb.append(valueOf);
        Log.w("GoogleApiClientConnecting", sb.toString());
        int i2 = this.h;
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("mRemainingConnections=");
        sb2.append(i2);
        Log.w("GoogleApiClientConnecting", sb2.toString());
        String b2 = b(this.g);
        String b3 = b(i);
        StringBuilder sb3 = new StringBuilder(String.valueOf(b2).length() + 70 + String.valueOf(b3).length());
        sb3.append("GoogleApiClient connecting is in step ");
        sb3.append(b2);
        sb3.append(" but received callback for step ");
        sb3.append(b3);
        Log.wtf("GoogleApiClientConnecting", sb3.toString(), new Exception());
        b(new ConnectionResult(8, null));
        return false;
    }
}
