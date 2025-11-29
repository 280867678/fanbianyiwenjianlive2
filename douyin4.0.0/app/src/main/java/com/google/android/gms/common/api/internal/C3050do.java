package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.util.p213a.ExecutorC3304a;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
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

/* renamed from: com.google.android.gms.common.api.internal.do */
/* loaded from: classes.dex */
public final class C3050do implements AbstractC2996bs {

    /* renamed from: c */
    private final Map<C2917a<?>, Boolean> f21174c;

    /* renamed from: d */
    private final C3058g f21175d;

    /* renamed from: e */
    private final C2973aw f21176e;

    /* renamed from: f */
    private final Lock f21177f;

    /* renamed from: g */
    private final Looper f21178g;

    /* renamed from: h */
    private final C3135e f21179h;

    /* renamed from: i */
    private final Condition f21180i;

    /* renamed from: j */
    private final C3228f f21181j;

    /* renamed from: k */
    private final boolean f21182k;

    /* renamed from: l */
    private final boolean f21183l;
    @GuardedBy("mLock")

    /* renamed from: n */
    private boolean f21185n;
    @GuardedBy("mLock")

    /* renamed from: o */
    private Map<C3031cz<?>, ConnectionResult> f21186o;
    @GuardedBy("mLock")

    /* renamed from: p */
    private Map<C3031cz<?>, ConnectionResult> f21187p;
    @GuardedBy("mLock")

    /* renamed from: q */
    private C2951aa f21188q;
    @GuardedBy("mLock")

    /* renamed from: r */
    private ConnectionResult f21189r;

    /* renamed from: a */
    private final Map<C2917a.C2920c<?>, C3049dn<?>> f21172a = new HashMap();

    /* renamed from: b */
    private final Map<C2917a.C2920c<?>, C3049dn<?>> f21173b = new HashMap();

    /* renamed from: m */
    private final Queue<C3032d.AbstractC3033a<?, ?>> f21184m = new LinkedList();

    public C3050do(Context context, Lock lock, Looper looper, C3135e eVar, Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map, C3228f fVar, Map<C2917a<?>, Boolean> map2, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar, ArrayList<C3043dh> arrayList, C2973aw awVar, boolean z) {
        this.f21177f = lock;
        this.f21178g = looper;
        this.f21180i = lock.newCondition();
        this.f21179h = eVar;
        this.f21176e = awVar;
        this.f21174c = map2;
        this.f21181j = fVar;
        this.f21182k = z;
        HashMap hashMap = new HashMap();
        for (C2917a<?> aVar2 : map2.keySet()) {
            hashMap.put(aVar2.m22442c(), aVar2);
        }
        HashMap hashMap2 = new HashMap();
        ArrayList<C3043dh> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            C3043dh dhVar = arrayList2.get(i);
            i++;
            C3043dh dhVar2 = dhVar;
            hashMap2.put(dhVar2.f21148c, dhVar2);
        }
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = true;
        boolean z5 = false;
        for (Map.Entry<C2917a.C2920c<?>, C2917a.AbstractC2929f> entry : map.entrySet()) {
            C2917a aVar3 = (C2917a) hashMap.get(entry.getKey());
            C2917a.AbstractC2929f value = entry.getValue();
            if (!value.m22429f()) {
                z3 = z3;
                z5 = z5;
                z4 = false;
            } else if (!this.f21174c.get(aVar3).booleanValue()) {
                z4 = z4;
                z5 = true;
                z3 = true;
            } else {
                z4 = z4;
                z5 = z5;
                z3 = true;
            }
            C3049dn<?> dnVar = new C3049dn<>(context, aVar3, looper, value, (C3043dh) hashMap2.get(aVar3), fVar, aVar);
            this.f21172a.put(entry.getKey(), dnVar);
            if (value.mo18223d()) {
                this.f21173b.put(entry.getKey(), dnVar);
            }
        }
        this.f21183l = (!z3 || z4 || z5) ? false : z2;
        this.f21175d = C3058g.m22084a();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final void mo22114a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: i */
    public final void mo22096i() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22122a(@NonNull T t) {
        if (this.f21182k && m22108c((C3050do) t)) {
            return t;
        }
        if (!mo22102f()) {
            this.f21184m.add(t);
            return t;
        }
        this.f21176e.f21004h.m22196a(t);
        return (T) this.f21172a.get(t.m22179b()).m22400a((C3049dn<?>) t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22112b(@NonNull T t) {
        C2917a.C2920c<A> b = t.m22179b();
        if (this.f21182k && m22108c((C3050do) t)) {
            return t;
        }
        this.f21176e.f21004h.m22196a(t);
        return (T) this.f21172a.get(b).m22393b((C3049dn<?>) t);
    }

    /* renamed from: c */
    private final <T extends C3032d.AbstractC3033a<? extends AbstractC3099p, ? extends C2917a.AbstractC2919b>> boolean m22108c(@NonNull T t) {
        C2917a.C2920c<?> b = t.m22179b();
        ConnectionResult a = m22124a(b);
        if (a == null || a.m22483c() != 4) {
            return false;
        }
        t.mo22177a(new Status(4, null, this.f21175d.m22075a(this.f21172a.get(b).m22388d(), System.identityHashCode(this.f21176e))));
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final void mo22126a() {
        this.f21177f.lock();
        try {
            if (!this.f21185n) {
                this.f21185n = true;
                this.f21186o = null;
                this.f21187p = null;
                this.f21188q = null;
                this.f21189r = null;
                this.f21175d.m22064d();
                this.f21175d.m22073a(this.f21172a.values()).mo18162a(new ExecutorC3304a(this.f21178g), new C3052dq(this, null));
            }
        } finally {
            this.f21177f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final ConnectionResult mo22113b() {
        mo22126a();
        while (mo22100g()) {
            try {
                this.f21180i.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (mo22102f()) {
            return ConnectionResult.f20807w;
        }
        ConnectionResult connectionResult = this.f21189r;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo22125a(long j, TimeUnit timeUnit) {
        mo22126a();
        long nanos = timeUnit.toNanos(j);
        while (mo22100g()) {
            if (nanos <= 0) {
                mo22109c();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.f21180i.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (mo22102f()) {
            return ConnectionResult.f20807w;
        }
        ConnectionResult connectionResult = this.f21189r;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: c */
    public final void mo22109c() {
        this.f21177f.lock();
        try {
            this.f21185n = false;
            this.f21186o = null;
            this.f21187p = null;
            if (this.f21188q != null) {
                this.f21188q.m22341a();
                this.f21188q = null;
            }
            this.f21189r = null;
            while (!this.f21184m.isEmpty()) {
                C3032d.AbstractC3033a<?, ?> remove = this.f21184m.remove();
                remove.m22357a((AbstractC3025ct) null);
                remove.mo21926a();
            }
            this.f21180i.signalAll();
        } finally {
            this.f21177f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @Nullable
    /* renamed from: a */
    public final ConnectionResult mo22123a(@NonNull C2917a<?> aVar) {
        return m22124a(aVar.m22442c());
    }

    @Nullable
    /* renamed from: a */
    private final ConnectionResult m22124a(@NonNull C2917a.C2920c<?> cVar) {
        this.f21177f.lock();
        try {
            C3049dn<?> dnVar = this.f21172a.get(cVar);
            if (this.f21186o != null && dnVar != null) {
                return this.f21186o.get(dnVar.m22388d());
            }
            this.f21177f.unlock();
            return null;
        } finally {
            this.f21177f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: f */
    public final boolean mo22102f() {
        boolean z;
        this.f21177f.lock();
        try {
            if (this.f21186o != null) {
                if (this.f21189r == null) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.f21177f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: g */
    public final boolean mo22100g() {
        boolean z;
        this.f21177f.lock();
        try {
            if (this.f21186o == null) {
                if (this.f21185n) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.f21177f.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0005, B:5:0x000a, B:8:0x000f, B:9:0x0019, B:11:0x001f, B:13:0x002b), top: B:24:0x0005 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean m22106d() {
        /*
            r3 = this;
            java.util.concurrent.locks.Lock r0 = r3.f21177f
            r0.lock()
            boolean r0 = r3.f21185n     // Catch: all -> 0x0044
            r1 = 0
            if (r0 == 0) goto L_0x003e
            boolean r0 = r3.f21182k     // Catch: all -> 0x0044
            if (r0 != 0) goto L_0x000f
            goto L_0x003e
        L_0x000f:
            java.util.Map<com.google.android.gms.common.api.a$c<?>, com.google.android.gms.common.api.internal.dn<?>> r0 = r3.f21173b     // Catch: all -> 0x0044
            java.util.Set r0 = r0.keySet()     // Catch: all -> 0x0044
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0044
        L_0x0019:
            boolean r2 = r0.hasNext()     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0037
            java.lang.Object r2 = r0.next()     // Catch: all -> 0x0044
            com.google.android.gms.common.api.a$c r2 = (com.google.android.gms.common.api.C2917a.C2920c) r2     // Catch: all -> 0x0044
            com.google.android.gms.common.ConnectionResult r2 = r3.m22124a(r2)     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0031
            boolean r2 = r2.m22484b()     // Catch: all -> 0x0044
            if (r2 != 0) goto L_0x0019
        L_0x0031:
            java.util.concurrent.locks.Lock r0 = r3.f21177f
            r0.unlock()
            return r1
        L_0x0037:
            java.util.concurrent.locks.Lock r0 = r3.f21177f
            r0.unlock()
            r0 = 1
            return r0
        L_0x003e:
            java.util.concurrent.locks.Lock r0 = r3.f21177f
            r0.unlock()
            return r1
        L_0x0044:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r3.f21177f
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C3050do.m22106d():boolean");
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final boolean mo22115a(AbstractC3079s sVar) {
        this.f21177f.lock();
        try {
            if (!this.f21185n || m22106d()) {
                this.f21177f.unlock();
                return false;
            }
            this.f21175d.m22064d();
            this.f21188q = new C2951aa(this, sVar);
            this.f21175d.m22073a(this.f21173b.values()).mo18162a(new ExecutorC3304a(this.f21178g), this.f21188q);
            this.f21177f.unlock();
            return true;
        } catch (Throwable th) {
            this.f21177f.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: h */
    public final void mo22098h() {
        this.f21177f.lock();
        try {
            this.f21175d.m22062e();
            if (this.f21188q != null) {
                this.f21188q.m22341a();
                this.f21188q = null;
            }
            if (this.f21187p == null) {
                this.f21187p = new ArrayMap(this.f21173b.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            for (C3049dn<?> dnVar : this.f21173b.values()) {
                this.f21187p.put(dnVar.m22388d(), connectionResult);
            }
            if (this.f21186o != null) {
                this.f21186o.putAll(this.f21187p);
            }
        } finally {
            this.f21177f.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: e */
    public final void m22104e() {
        C3228f fVar = this.f21181j;
        if (fVar == null) {
            this.f21176e.f21002f = Collections.emptySet();
            return;
        }
        HashSet hashSet = new HashSet(fVar.m21511e());
        Map<C2917a<?>, C3228f.C3230b> g = this.f21181j.m21509g();
        for (C2917a<?> aVar : g.keySet()) {
            ConnectionResult a = mo22123a(aVar);
            if (a != null && a.m22484b()) {
                hashSet.addAll(g.get(aVar).f21581a);
            }
        }
        this.f21176e.f21002f = hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: j */
    public final void m22094j() {
        while (!this.f21184m.isEmpty()) {
            mo22112b((C3050do) this.f21184m.remove());
        }
        this.f21176e.mo22131a((Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m22121a(C3049dn<?> dnVar, ConnectionResult connectionResult) {
        return !connectionResult.m22484b() && !connectionResult.m22487a() && this.f21174c.get(dnVar.m22394b()).booleanValue() && dnVar.m22127j().m22429f() && this.f21179h.mo21784a(connectionResult.m22483c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    @GuardedBy("mLock")
    /* renamed from: k */
    public final ConnectionResult m22092k() {
        ConnectionResult connectionResult = null;
        ConnectionResult connectionResult2 = null;
        int i = 0;
        int i2 = 0;
        for (C3049dn<?> dnVar : this.f21172a.values()) {
            C2917a<?> b = dnVar.m22394b();
            ConnectionResult connectionResult3 = this.f21186o.get(dnVar.m22388d());
            if (!connectionResult3.m22484b() && (!this.f21174c.get(b).booleanValue() || connectionResult3.m22487a() || this.f21179h.mo21784a(connectionResult3.m22483c()))) {
                if (connectionResult3.m22483c() != 4 || !this.f21182k) {
                    int a = b.m22444a().m22438a();
                    if (connectionResult == null || i > a) {
                        connectionResult = connectionResult3;
                        i = a;
                    }
                } else {
                    int a2 = b.m22444a().m22438a();
                    if (connectionResult2 == null || i2 > a2) {
                        connectionResult2 = connectionResult3;
                        i2 = a2;
                    }
                }
            }
        }
        return (connectionResult == null || connectionResult2 == null || i <= i2) ? connectionResult : connectionResult2;
    }
}
