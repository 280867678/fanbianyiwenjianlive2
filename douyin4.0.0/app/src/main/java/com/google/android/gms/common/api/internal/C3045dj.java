package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.internal.base.HandlerC3414o;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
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
public final class C3045dj implements AbstractC2996bs {

    /* renamed from: a */
    private final Context f21151a;

    /* renamed from: b */
    private final C2973aw f21152b;

    /* renamed from: c */
    private final Looper f21153c;

    /* renamed from: d */
    private final C2983bf f21154d;

    /* renamed from: e */
    private final C2983bf f21155e;

    /* renamed from: f */
    private final Map<C2917a.C2920c<?>, C2983bf> f21156f;

    /* renamed from: h */
    private final C2917a.AbstractC2929f f21158h;

    /* renamed from: i */
    private Bundle f21159i;

    /* renamed from: m */
    private final Lock f21163m;

    /* renamed from: g */
    private final Set<AbstractC3079s> f21157g = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: j */
    private ConnectionResult f21160j = null;

    /* renamed from: k */
    private ConnectionResult f21161k = null;

    /* renamed from: l */
    private boolean f21162l = false;
    @GuardedBy("mLock")

    /* renamed from: n */
    private int f21164n = 0;

    /* renamed from: a */
    public static C3045dj m22152a(Context context, C2973aw awVar, Lock lock, Looper looper, C3135e eVar, Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map, C3228f fVar, Map<C2917a<?>, Boolean> map2, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar, ArrayList<C3043dh> arrayList) {
        ArrayMap aVar2 = new ArrayMap();
        ArrayMap aVar3 = new ArrayMap();
        C2917a.AbstractC2929f fVar2 = null;
        for (Map.Entry<C2917a.C2920c<?>, C2917a.AbstractC2929f> entry : map.entrySet()) {
            C2917a.AbstractC2929f value = entry.getValue();
            if (value.m22428g()) {
                fVar2 = value;
            }
            if (value.mo18223d()) {
                aVar2.put(entry.getKey(), value);
            } else {
                aVar3.put(entry.getKey(), value);
            }
        }
        C3156aa.m21630a(!aVar2.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap aVar4 = new ArrayMap();
        ArrayMap aVar5 = new ArrayMap();
        for (C2917a<?> aVar6 : map2.keySet()) {
            C2917a.C2920c<?> c = aVar6.m22442c();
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
        ArrayList<C3043dh> arrayList4 = arrayList;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            C3043dh dhVar = arrayList4.get(i);
            i++;
            C3043dh dhVar2 = dhVar;
            if (aVar4.containsKey(dhVar2.f21148c)) {
                arrayList2.add(dhVar2);
            } else if (aVar5.containsKey(dhVar2.f21148c)) {
                arrayList3.add(dhVar2);
            } else {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }
        }
        return new C3045dj(context, awVar, lock, looper, eVar, aVar2, aVar3, fVar, aVar, fVar2, arrayList2, arrayList3, aVar4, aVar5);
    }

    private C3045dj(Context context, C2973aw awVar, Lock lock, Looper looper, C3135e eVar, Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map, Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map2, C3228f fVar, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar, C2917a.AbstractC2929f fVar2, ArrayList<C3043dh> arrayList, ArrayList<C3043dh> arrayList2, Map<C2917a<?>, Boolean> map3, Map<C2917a<?>, Boolean> map4) {
        this.f21151a = context;
        this.f21152b = awVar;
        this.f21163m = lock;
        this.f21153c = looper;
        this.f21158h = fVar2;
        this.f21154d = new C2983bf(context, this.f21152b, lock, looper, eVar, map2, null, map4, null, arrayList2, new C3047dl(this, null));
        this.f21155e = new C2983bf(context, this.f21152b, lock, looper, eVar, map, fVar, map3, aVar, arrayList, new C3048dm(this, null));
        ArrayMap aVar2 = new ArrayMap();
        for (C2917a.C2920c<?> cVar : map2.keySet()) {
            aVar2.put(cVar, this.f21154d);
        }
        for (C2917a.C2920c<?> cVar2 : map.keySet()) {
            aVar2.put(cVar2, this.f21155e);
        }
        this.f21156f = Collections.unmodifiableMap(aVar2);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22122a(@NonNull T t) {
        if (!m22141c((C3032d.AbstractC3033a<? extends AbstractC3099p, ? extends C2917a.AbstractC2919b>) t)) {
            return (T) this.f21154d.mo22122a((C2983bf) t);
        }
        if (!m22134j()) {
            return (T) this.f21155e.mo22122a((C2983bf) t);
        }
        t.mo22177a(new Status(4, null, m22133k()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22112b(@NonNull T t) {
        if (!m22141c((C3032d.AbstractC3033a<? extends AbstractC3099p, ? extends C2917a.AbstractC2919b>) t)) {
            return (T) this.f21154d.mo22112b((C2983bf) t);
        }
        if (!m22134j()) {
            return (T) this.f21155e.mo22112b((C2983bf) t);
        }
        t.mo22177a(new Status(4, null, m22133k()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @Nullable
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo22123a(@NonNull C2917a<?> aVar) {
        if (!this.f21156f.get(aVar.m22442c()).equals(this.f21155e)) {
            return this.f21154d.mo22123a(aVar);
        }
        if (m22134j()) {
            return new ConnectionResult(4, m22133k());
        }
        return this.f21155e.mo22123a(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22126a() {
        this.f21164n = 2;
        this.f21162l = false;
        this.f21161k = null;
        this.f21160j = null;
        this.f21154d.mo22126a();
        this.f21155e.mo22126a();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final ConnectionResult mo22113b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo22125a(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: c */
    public final void mo22109c() {
        this.f21161k = null;
        this.f21160j = null;
        this.f21164n = 0;
        this.f21154d.mo22109c();
        this.f21155e.mo22109c();
        m22137e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r2.f21164n == 1) goto L_0x0022;
     */
    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo22102f() {
        /*
            r2 = this;
            java.util.concurrent.locks.Lock r0 = r2.f21163m
            r0.lock()
            com.google.android.gms.common.api.internal.bf r0 = r2.f21154d     // Catch: all -> 0x0028
            boolean r0 = r0.mo22102f()     // Catch: all -> 0x0028
            r1 = 1
            if (r0 == 0) goto L_0x0021
            com.google.android.gms.common.api.internal.bf r0 = r2.f21155e     // Catch: all -> 0x0028
            boolean r0 = r0.mo22102f()     // Catch: all -> 0x0028
            if (r0 != 0) goto L_0x0022
            boolean r0 = r2.m22134j()     // Catch: all -> 0x0028
            if (r0 != 0) goto L_0x0022
            int r0 = r2.f21164n     // Catch: all -> 0x0028
            if (r0 != r1) goto L_0x0021
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            java.util.concurrent.locks.Lock r0 = r2.f21163m
            r0.unlock()
            return r1
        L_0x0028:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r2.f21163m
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C3045dj.mo22102f():boolean");
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: g */
    public final boolean mo22100g() {
        this.f21163m.lock();
        try {
            return this.f21164n == 2;
        } finally {
            this.f21163m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final boolean mo22115a(AbstractC3079s sVar) {
        this.f21163m.lock();
        try {
            if ((mo22100g() || mo22102f()) && !this.f21155e.mo22102f()) {
                this.f21157g.add(sVar);
                if (this.f21164n == 0) {
                    this.f21164n = 1;
                }
                this.f21161k = null;
                this.f21155e.mo22126a();
                return true;
            }
            this.f21163m.unlock();
            return false;
        } finally {
            this.f21163m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: i */
    public final void mo22096i() {
        this.f21154d.mo22096i();
        this.f21155e.mo22096i();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: h */
    public final void mo22098h() {
        this.f21163m.lock();
        try {
            boolean g = mo22100g();
            this.f21155e.mo22109c();
            this.f21161k = new ConnectionResult(4);
            if (g) {
                new HandlerC3414o(this.f21153c).post(new RunnableC3046dk(this));
            } else {
                m22137e();
            }
        } finally {
            this.f21163m.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: d */
    public final void m22139d() {
        if (m22144b(this.f21160j)) {
            if (m22144b(this.f21161k) || m22134j()) {
                switch (this.f21164n) {
                    case 2:
                        this.f21152b.mo22131a(this.f21159i);
                    case 1:
                        m22137e();
                        break;
                    default:
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        break;
                }
                this.f21164n = 0;
                return;
            }
            ConnectionResult connectionResult = this.f21161k;
            if (connectionResult == null) {
                return;
            }
            if (this.f21164n == 1) {
                m22137e();
                return;
            }
            m22150a(connectionResult);
            this.f21154d.mo22109c();
        } else if (this.f21160j == null || !m22144b(this.f21161k)) {
            ConnectionResult connectionResult2 = this.f21160j;
            if (connectionResult2 != null && this.f21161k != null) {
                if (this.f21155e.f21037e < this.f21154d.f21037e) {
                    connectionResult2 = this.f21161k;
                }
                m22150a(connectionResult2);
            }
        } else {
            this.f21155e.mo22109c();
            m22150a(this.f21160j);
        }
    }

    @GuardedBy("mLock")
    /* renamed from: a */
    private final void m22150a(ConnectionResult connectionResult) {
        switch (this.f21164n) {
            case 2:
                this.f21152b.mo22130a(connectionResult);
            case 1:
                m22137e();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                break;
        }
        this.f21164n = 0;
    }

    @GuardedBy("mLock")
    /* renamed from: e */
    private final void m22137e() {
        for (AbstractC3079s sVar : this.f21157g) {
            sVar.m21960a();
        }
        this.f21157g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void m22153a(int i, boolean z) {
        this.f21152b.mo22132a(i, z);
        this.f21161k = null;
        this.f21160j = null;
    }

    @GuardedBy("mLock")
    /* renamed from: j */
    private final boolean m22134j() {
        ConnectionResult connectionResult = this.f21161k;
        return connectionResult != null && connectionResult.m22483c() == 4;
    }

    /* renamed from: c */
    private final boolean m22141c(C3032d.AbstractC3033a<? extends AbstractC3099p, ? extends C2917a.AbstractC2919b> aVar) {
        C2917a.C2920c<? extends C2917a.AbstractC2919b> b = aVar.m22179b();
        C3156aa.m21626b(this.f21156f.containsKey(b), "GoogleApiClient is not configured to use the API required for this call.");
        return this.f21156f.get(b).equals(this.f21155e);
    }

    @Nullable
    /* renamed from: k */
    private final PendingIntent m22133k() {
        if (this.f21158h == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f21151a, System.identityHashCode(this.f21152b), this.f21158h.m22427h(), 134217728);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m22151a(Bundle bundle) {
        Bundle bundle2 = this.f21159i;
        if (bundle2 == null) {
            this.f21159i = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    /* renamed from: b */
    private static boolean m22144b(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.m22484b();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final void mo22114a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f21155e.mo22114a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f21154d.mo22114a(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }
}
