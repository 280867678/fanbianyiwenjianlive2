package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.internal.base.HandlerC3051o;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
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
/* renamed from: com.google.android.gms.common.api.internal.dj */
/* loaded from: classes.dex */
public final class C2682dj implements AbstractC2633bs {

    /* renamed from: a */
    private final Context f19125a;

    /* renamed from: b */
    private final C2610aw f19126b;

    /* renamed from: c */
    private final Looper f19127c;

    /* renamed from: d */
    private final C2620bf f19128d;

    /* renamed from: e */
    private final C2620bf f19129e;

    /* renamed from: f */
    private final Map<C2554a.C2557c<?>, C2620bf> f19130f;

    /* renamed from: h */
    private final C2554a.AbstractC2566f f19132h;

    /* renamed from: i */
    private Bundle f19133i;

    /* renamed from: m */
    private final Lock f19137m;

    /* renamed from: g */
    private final Set<AbstractC2716s> f19131g = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: j */
    private ConnectionResult f19134j = null;

    /* renamed from: k */
    private ConnectionResult f19135k = null;

    /* renamed from: l */
    private boolean f19136l = false;
    @GuardedBy("mLock")

    /* renamed from: n */
    private int f19138n = 0;

    /* renamed from: a */
    public static C2682dj m19567a(Context context, C2610aw awVar, Lock lock, Looper looper, C2772e eVar, Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map, C2865f fVar, Map<C2554a<?>, Boolean> map2, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar, ArrayList<C2680dh> arrayList) {
        ArrayMap aVar2 = new ArrayMap();
        ArrayMap aVar3 = new ArrayMap();
        C2554a.AbstractC2566f fVar2 = null;
        for (Map.Entry<C2554a.C2557c<?>, C2554a.AbstractC2566f> entry : map.entrySet()) {
            C2554a.AbstractC2566f value = entry.getValue();
            if (value.m19843g()) {
                fVar2 = value;
            }
            if (value.mo15638d()) {
                aVar2.put(entry.getKey(), value);
            } else {
                aVar3.put(entry.getKey(), value);
            }
        }
        C2793aa.m19045a(!aVar2.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap aVar4 = new ArrayMap();
        ArrayMap aVar5 = new ArrayMap();
        for (C2554a<?> aVar6 : map2.keySet()) {
            C2554a.C2557c<?> c = aVar6.m19857c();
            if (aVar2.containsKey(c)) {
                aVar4.put(aVar6, map2.get(aVar6));
            } else if (aVar3.containsKey(c)) {
                aVar5.put(aVar6, map2.get(aVar6));
            } else {
                throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList<C2680dh> arrayList4 = arrayList;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            C2680dh dhVar = arrayList4.get(i);
            i++;
            C2680dh dhVar2 = dhVar;
            if (aVar4.containsKey(dhVar2.f19122c)) {
                arrayList2.add(dhVar2);
            } else if (aVar5.containsKey(dhVar2.f19122c)) {
                arrayList3.add(dhVar2);
            } else {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }
        }
        return new C2682dj(context, awVar, lock, looper, eVar, aVar2, aVar3, fVar, aVar, fVar2, arrayList2, arrayList3, aVar4, aVar5);
    }

    private C2682dj(Context context, C2610aw awVar, Lock lock, Looper looper, C2772e eVar, Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map, Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map2, C2865f fVar, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar, C2554a.AbstractC2566f fVar2, ArrayList<C2680dh> arrayList, ArrayList<C2680dh> arrayList2, Map<C2554a<?>, Boolean> map3, Map<C2554a<?>, Boolean> map4) {
        this.f19125a = context;
        this.f19126b = awVar;
        this.f19137m = lock;
        this.f19127c = looper;
        this.f19132h = fVar2;
        this.f19128d = new C2620bf(context, this.f19126b, lock, looper, eVar, map2, null, map4, null, arrayList2, new C2684dl(this, null));
        this.f19129e = new C2620bf(context, this.f19126b, lock, looper, eVar, map, fVar, map3, aVar, arrayList, new C2685dm(this, null));
        ArrayMap aVar2 = new ArrayMap();
        for (C2554a.C2557c<?> cVar : map2.keySet()) {
            aVar2.put(cVar, this.f19128d);
        }
        for (C2554a.C2557c<?> cVar2 : map.keySet()) {
            aVar2.put(cVar2, this.f19129e);
        }
        this.f19130f = Collections.unmodifiableMap(aVar2);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19537a(@NonNull T t) {
        if (!m19556c((C2669d.AbstractC2670a<? extends AbstractC2736p, ? extends C2554a.AbstractC2556b>) t)) {
            return (T) this.f19128d.mo19537a((C2620bf) t);
        }
        if (!m19549j()) {
            return (T) this.f19129e.mo19537a((C2620bf) t);
        }
        t.mo19592a(new Status(4, null, m19548k()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19527b(@NonNull T t) {
        if (!m19556c((C2669d.AbstractC2670a<? extends AbstractC2736p, ? extends C2554a.AbstractC2556b>) t)) {
            return (T) this.f19128d.mo19527b((C2620bf) t);
        }
        if (!m19549j()) {
            return (T) this.f19129e.mo19527b((C2620bf) t);
        }
        t.mo19592a(new Status(4, null, m19548k()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @Nullable
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo19538a(@NonNull C2554a<?> aVar) {
        if (!this.f19130f.get(aVar.m19857c()).equals(this.f19129e)) {
            return this.f19128d.mo19538a(aVar);
        }
        if (m19549j()) {
            return new ConnectionResult(4, m19548k());
        }
        return this.f19129e.mo19538a(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19541a() {
        this.f19138n = 2;
        this.f19136l = false;
        this.f19135k = null;
        this.f19134j = null;
        this.f19128d.mo19541a();
        this.f19129e.mo19541a();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final ConnectionResult mo19528b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo19540a(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: c */
    public final void mo19524c() {
        this.f19135k = null;
        this.f19134j = null;
        this.f19138n = 0;
        this.f19128d.mo19524c();
        this.f19129e.mo19524c();
        m19552e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r2.f19138n == 1) goto L_0x0022;
     */
    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo19517f() {
        /*
            r2 = this;
            java.util.concurrent.locks.Lock r0 = r2.f19137m
            r0.lock()
            com.google.android.gms.common.api.internal.bf r0 = r2.f19128d     // Catch: all -> 0x0028
            boolean r0 = r0.mo19517f()     // Catch: all -> 0x0028
            r1 = 1
            if (r0 == 0) goto L_0x0021
            com.google.android.gms.common.api.internal.bf r0 = r2.f19129e     // Catch: all -> 0x0028
            boolean r0 = r0.mo19517f()     // Catch: all -> 0x0028
            if (r0 != 0) goto L_0x0022
            boolean r0 = r2.m19549j()     // Catch: all -> 0x0028
            if (r0 != 0) goto L_0x0022
            int r0 = r2.f19138n     // Catch: all -> 0x0028
            if (r0 != r1) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            java.util.concurrent.locks.Lock r0 = r2.f19137m
            r0.unlock()
            return r1
        L_0x0028:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r2.f19137m
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C2682dj.mo19517f():boolean");
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: g */
    public final boolean mo19515g() {
        this.f19137m.lock();
        try {
            return this.f19138n == 2;
        } finally {
            this.f19137m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final boolean mo19530a(AbstractC2716s sVar) {
        this.f19137m.lock();
        try {
            if ((mo19515g() || mo19517f()) && !this.f19129e.mo19517f()) {
                this.f19131g.add(sVar);
                if (this.f19138n == 0) {
                    this.f19138n = 1;
                }
                this.f19135k = null;
                this.f19129e.mo19541a();
                return true;
            }
            this.f19137m.unlock();
            return false;
        } finally {
            this.f19137m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: i */
    public final void mo19511i() {
        this.f19128d.mo19511i();
        this.f19129e.mo19511i();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: h */
    public final void mo19513h() {
        this.f19137m.lock();
        try {
            boolean g = mo19515g();
            this.f19129e.mo19524c();
            this.f19135k = new ConnectionResult(4);
            if (g) {
                new HandlerC3051o(this.f19127c).post(new RunnableC2683dk(this));
            } else {
                m19552e();
            }
        } finally {
            this.f19137m.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: d */
    public final void m19554d() {
        if (m19559b(this.f19134j)) {
            if (m19559b(this.f19135k) || m19549j()) {
                switch (this.f19138n) {
                    case 2:
                        this.f19126b.mo19546a(this.f19133i);
                    case 1:
                        m19552e();
                        break;
                    default:
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        break;
                }
                this.f19138n = 0;
                return;
            }
            ConnectionResult connectionResult = this.f19135k;
            if (connectionResult == null) {
                return;
            }
            if (this.f19138n == 1) {
                m19552e();
                return;
            }
            m19565a(connectionResult);
            this.f19128d.mo19524c();
        } else if (this.f19134j == null || !m19559b(this.f19135k)) {
            ConnectionResult connectionResult2 = this.f19134j;
            if (connectionResult2 != null && this.f19135k != null) {
                if (this.f19129e.f19011e < this.f19128d.f19011e) {
                    connectionResult2 = this.f19135k;
                }
                m19565a(connectionResult2);
            }
        } else {
            this.f19129e.mo19524c();
            m19565a(this.f19134j);
        }
    }

    @GuardedBy("mLock")
    /* renamed from: a */
    private final void m19565a(ConnectionResult connectionResult) {
        switch (this.f19138n) {
            case 2:
                this.f19126b.mo19545a(connectionResult);
            case 1:
                m19552e();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                break;
        }
        this.f19138n = 0;
    }

    @GuardedBy("mLock")
    /* renamed from: e */
    private final void m19552e() {
        for (AbstractC2716s sVar : this.f19131g) {
            sVar.m19375a();
        }
        this.f19131g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void m19568a(int i, boolean z) {
        this.f19126b.mo19547a(i, z);
        this.f19135k = null;
        this.f19134j = null;
    }

    @GuardedBy("mLock")
    /* renamed from: j */
    private final boolean m19549j() {
        ConnectionResult connectionResult = this.f19135k;
        return connectionResult != null && connectionResult.m19898c() == 4;
    }

    /* renamed from: c */
    private final boolean m19556c(C2669d.AbstractC2670a<? extends AbstractC2736p, ? extends C2554a.AbstractC2556b> aVar) {
        C2554a.C2557c<? extends C2554a.AbstractC2556b> b = aVar.m19594b();
        C2793aa.m19041b(this.f19130f.containsKey(b), "GoogleApiClient is not configured to use the API required for this call.");
        return this.f19130f.get(b).equals(this.f19129e);
    }

    @Nullable
    /* renamed from: k */
    private final PendingIntent m19548k() {
        if (this.f19132h == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f19125a, System.identityHashCode(this.f19126b), this.f19132h.m19842h(), 134217728);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m19566a(Bundle bundle) {
        Bundle bundle2 = this.f19133i;
        if (bundle2 == null) {
            this.f19133i = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    /* renamed from: b */
    private static boolean m19559b(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.m19899b();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final void mo19529a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f19129e.mo19529a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f19128d.mo19529a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }
}
