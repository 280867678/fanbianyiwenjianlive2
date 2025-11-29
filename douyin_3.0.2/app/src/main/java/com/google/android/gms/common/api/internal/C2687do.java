package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.util.p193a.ExecutorC2941a;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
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
public final class C2687do implements AbstractC2633bs {

    /* renamed from: c */
    private final Map<C2554a<?>, Boolean> f19148c;

    /* renamed from: d */
    private final C2695g f19149d;

    /* renamed from: e */
    private final C2610aw f19150e;

    /* renamed from: f */
    private final Lock f19151f;

    /* renamed from: g */
    private final Looper f19152g;

    /* renamed from: h */
    private final C2772e f19153h;

    /* renamed from: i */
    private final Condition f19154i;

    /* renamed from: j */
    private final C2865f f19155j;

    /* renamed from: k */
    private final boolean f19156k;

    /* renamed from: l */
    private final boolean f19157l;
    @GuardedBy("mLock")

    /* renamed from: n */
    private boolean f19159n;
    @GuardedBy("mLock")

    /* renamed from: o */
    private Map<C2668cz<?>, ConnectionResult> f19160o;
    @GuardedBy("mLock")

    /* renamed from: p */
    private Map<C2668cz<?>, ConnectionResult> f19161p;
    @GuardedBy("mLock")

    /* renamed from: q */
    private C2588aa f19162q;
    @GuardedBy("mLock")

    /* renamed from: r */
    private ConnectionResult f19163r;

    /* renamed from: a */
    private final Map<C2554a.C2557c<?>, C2686dn<?>> f19146a = new HashMap();

    /* renamed from: b */
    private final Map<C2554a.C2557c<?>, C2686dn<?>> f19147b = new HashMap();

    /* renamed from: m */
    private final Queue<C2669d.AbstractC2670a<?, ?>> f19158m = new LinkedList();

    public C2687do(Context context, Lock lock, Looper looper, C2772e eVar, Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map, C2865f fVar, Map<C2554a<?>, Boolean> map2, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar, ArrayList<C2680dh> arrayList, C2610aw awVar, boolean z) {
        this.f19151f = lock;
        this.f19152g = looper;
        this.f19154i = lock.newCondition();
        this.f19153h = eVar;
        this.f19150e = awVar;
        this.f19148c = map2;
        this.f19155j = fVar;
        this.f19156k = z;
        HashMap hashMap = new HashMap();
        for (C2554a<?> aVar2 : map2.keySet()) {
            hashMap.put(aVar2.m19857c(), aVar2);
        }
        HashMap hashMap2 = new HashMap();
        ArrayList<C2680dh> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            C2680dh dhVar = arrayList2.get(i);
            i++;
            C2680dh dhVar2 = dhVar;
            hashMap2.put(dhVar2.f19122c, dhVar2);
        }
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = true;
        boolean z5 = false;
        for (Map.Entry<C2554a.C2557c<?>, C2554a.AbstractC2566f> entry : map.entrySet()) {
            C2554a aVar3 = (C2554a) hashMap.get(entry.getKey());
            C2554a.AbstractC2566f value = entry.getValue();
            if (!value.m19844f()) {
                z3 = z3;
                z5 = z5;
                z4 = false;
            } else if (!this.f19148c.get(aVar3).booleanValue()) {
                z4 = z4;
                z5 = true;
                z3 = true;
            } else {
                z4 = z4;
                z5 = z5;
                z3 = true;
            }
            C2686dn<?> dnVar = new C2686dn<>(context, aVar3, looper, value, (C2680dh) hashMap2.get(aVar3), fVar, aVar);
            this.f19146a.put(entry.getKey(), dnVar);
            if (value.mo15638d()) {
                this.f19147b.put(entry.getKey(), dnVar);
            }
        }
        this.f19157l = (!z3 || z4 || z5) ? false : z2;
        this.f19149d = C2695g.m19499a();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final void mo19529a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: i */
    public final void mo19511i() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19537a(@NonNull T t) {
        if (this.f19156k && m19523c((C2687do) t)) {
            return t;
        }
        if (!mo19517f()) {
            this.f19158m.add(t);
            return t;
        }
        this.f19150e.f18978h.m19611a(t);
        return (T) this.f19146a.get(t.m19594b()).m19815a((C2686dn<?>) t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19527b(@NonNull T t) {
        C2554a.C2557c<A> b = t.m19594b();
        if (this.f19156k && m19523c((C2687do) t)) {
            return t;
        }
        this.f19150e.f18978h.m19611a(t);
        return (T) this.f19146a.get(b).m19808b((C2686dn<?>) t);
    }

    /* renamed from: c */
    private final <T extends C2669d.AbstractC2670a<? extends AbstractC2736p, ? extends C2554a.AbstractC2556b>> boolean m19523c(@NonNull T t) {
        C2554a.C2557c<?> b = t.m19594b();
        ConnectionResult a = m19539a(b);
        if (a == null || a.m19898c() != 4) {
            return false;
        }
        t.mo19592a(new Status(4, null, this.f19149d.m19490a(this.f19146a.get(b).m19803d(), System.identityHashCode(this.f19150e))));
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final void mo19541a() {
        this.f19151f.lock();
        try {
            if (!this.f19159n) {
                this.f19159n = true;
                this.f19160o = null;
                this.f19161p = null;
                this.f19162q = null;
                this.f19163r = null;
                this.f19149d.m19479d();
                this.f19149d.m19488a(this.f19146a.values()).mo15577a(new ExecutorC2941a(this.f19152g), new C2689dq(this, null));
            }
        } finally {
            this.f19151f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final ConnectionResult mo19528b() {
        mo19541a();
        while (mo19515g()) {
            try {
                this.f19154i.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (mo19517f()) {
            return ConnectionResult.f18781w;
        }
        ConnectionResult connectionResult = this.f19163r;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo19540a(long j, TimeUnit timeUnit) {
        mo19541a();
        long nanos = timeUnit.toNanos(j);
        while (mo19515g()) {
            if (nanos <= 0) {
                mo19524c();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.f19154i.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (mo19517f()) {
            return ConnectionResult.f18781w;
        }
        ConnectionResult connectionResult = this.f19163r;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: c */
    public final void mo19524c() {
        this.f19151f.lock();
        try {
            this.f19159n = false;
            this.f19160o = null;
            this.f19161p = null;
            if (this.f19162q != null) {
                this.f19162q.m19756a();
                this.f19162q = null;
            }
            this.f19163r = null;
            while (!this.f19158m.isEmpty()) {
                C2669d.AbstractC2670a<?, ?> remove = this.f19158m.remove();
                remove.m19772a((AbstractC2662ct) null);
                remove.mo19341a();
            }
            this.f19154i.signalAll();
        } finally {
            this.f19151f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @Nullable
    /* renamed from: a */
    public final ConnectionResult mo19538a(@NonNull C2554a<?> aVar) {
        return m19539a(aVar.m19857c());
    }

    @Nullable
    /* renamed from: a */
    private final ConnectionResult m19539a(@NonNull C2554a.C2557c<?> cVar) {
        this.f19151f.lock();
        try {
            C2686dn<?> dnVar = this.f19146a.get(cVar);
            if (this.f19160o != null && dnVar != null) {
                return this.f19160o.get(dnVar.m19803d());
            }
            this.f19151f.unlock();
            return null;
        } finally {
            this.f19151f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: f */
    public final boolean mo19517f() {
        boolean z;
        this.f19151f.lock();
        try {
            if (this.f19160o != null) {
                if (this.f19163r == null) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.f19151f.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: g */
    public final boolean mo19515g() {
        boolean z;
        this.f19151f.lock();
        try {
            if (this.f19160o == null) {
                if (this.f19159n) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.f19151f.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0005, B:5:0x000a, B:8:0x000f, B:9:0x0019, B:11:0x001f, B:13:0x002b), top: B:24:0x0005 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean m19521d() {
        /*
            r3 = this;
            java.util.concurrent.locks.Lock r0 = r3.f19151f
            r0.lock()
            boolean r0 = r3.f19159n     // Catch: all -> 0x0044
            r1 = 0
            if (r0 == 0) goto L_0x003e
            boolean r0 = r3.f19156k     // Catch: all -> 0x0044
            if (r0 != 0) goto L_0x000f
            goto L_0x003e
        L_0x000f:
            java.util.Map<com.google.android.gms.common.api.a$c<?>, com.google.android.gms.common.api.internal.dn<?>> r0 = r3.f19147b     // Catch: all -> 0x0044
            java.util.Set r0 = r0.keySet()     // Catch: all -> 0x0044
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0044
        L_0x0019:
            boolean r2 = r0.hasNext()     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0037
            java.lang.Object r2 = r0.next()     // Catch: all -> 0x0044
            com.google.android.gms.common.api.a$c r2 = (com.google.android.gms.common.api.C2554a.C2557c) r2     // Catch: all -> 0x0044
            com.google.android.gms.common.ConnectionResult r2 = r3.m19539a(r2)     // Catch: all -> 0x0044
            if (r2 == 0) goto L_0x0031
            boolean r2 = r2.m19899b()     // Catch: all -> 0x0044
            if (r2 != 0) goto L_0x0019
        L_0x0031:
            java.util.concurrent.locks.Lock r0 = r3.f19151f
            r0.unlock()
            return r1
        L_0x0037:
            java.util.concurrent.locks.Lock r0 = r3.f19151f
            r0.unlock()
            r0 = 1
            return r0
        L_0x003e:
            java.util.concurrent.locks.Lock r0 = r3.f19151f
            r0.unlock()
            return r1
        L_0x0044:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r3.f19151f
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C2687do.m19521d():boolean");
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final boolean mo19530a(AbstractC2716s sVar) {
        this.f19151f.lock();
        try {
            if (!this.f19159n || m19521d()) {
                this.f19151f.unlock();
                return false;
            }
            this.f19149d.m19479d();
            this.f19162q = new C2588aa(this, sVar);
            this.f19149d.m19488a(this.f19147b.values()).mo15577a(new ExecutorC2941a(this.f19152g), this.f19162q);
            this.f19151f.unlock();
            return true;
        } catch (Throwable th) {
            this.f19151f.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: h */
    public final void mo19513h() {
        this.f19151f.lock();
        try {
            this.f19149d.m19477e();
            if (this.f19162q != null) {
                this.f19162q.m19756a();
                this.f19162q = null;
            }
            if (this.f19161p == null) {
                this.f19161p = new ArrayMap(this.f19147b.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            for (C2686dn<?> dnVar : this.f19147b.values()) {
                this.f19161p.put(dnVar.m19803d(), connectionResult);
            }
            if (this.f19160o != null) {
                this.f19160o.putAll(this.f19161p);
            }
        } finally {
            this.f19151f.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: e */
    public final void m19519e() {
        C2865f fVar = this.f19155j;
        if (fVar == null) {
            this.f19150e.f18976f = Collections.emptySet();
            return;
        }
        HashSet hashSet = new HashSet(fVar.m18926e());
        Map<C2554a<?>, C2865f.C2867b> g = this.f19155j.m18924g();
        for (C2554a<?> aVar : g.keySet()) {
            ConnectionResult a = mo19538a(aVar);
            if (a != null && a.m19899b()) {
                hashSet.addAll(g.get(aVar).f19555a);
            }
        }
        this.f19150e.f18976f = hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: j */
    public final void m19509j() {
        while (!this.f19158m.isEmpty()) {
            mo19527b((C2687do) this.f19158m.remove());
        }
        this.f19150e.mo19546a((Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m19536a(C2686dn<?> dnVar, ConnectionResult connectionResult) {
        return !connectionResult.m19899b() && !connectionResult.m19902a() && this.f19148c.get(dnVar.m19809b()).booleanValue() && dnVar.m19542j().m19844f() && this.f19153h.mo19199a(connectionResult.m19898c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    @GuardedBy("mLock")
    /* renamed from: k */
    public final ConnectionResult m19507k() {
        ConnectionResult connectionResult = null;
        ConnectionResult connectionResult2 = null;
        int i = 0;
        int i2 = 0;
        for (C2686dn<?> dnVar : this.f19146a.values()) {
            C2554a<?> b = dnVar.m19809b();
            ConnectionResult connectionResult3 = this.f19160o.get(dnVar.m19803d());
            if (!connectionResult3.m19899b() && (!this.f19148c.get(b).booleanValue() || connectionResult3.m19902a() || this.f19153h.mo19199a(connectionResult3.m19898c()))) {
                if (connectionResult3.m19898c() != 4 || !this.f19156k) {
                    int a = b.m19859a().m19853a();
                    if (connectionResult == null || i > a) {
                        connectionResult = connectionResult3;
                        i = a;
                    }
                } else {
                    int a2 = b.m19859a().m19853a();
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
