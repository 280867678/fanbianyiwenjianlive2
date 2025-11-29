package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.dp */
/* loaded from: classes.dex */
public final class C3582dp<V> {

    /* renamed from: f */
    private static final Object f20756f = new Object();

    /* renamed from: a */
    private final String f20757a;

    /* renamed from: b */
    private final AbstractC3579dm<V> f20758b;

    /* renamed from: c */
    private final V f20759c;

    /* renamed from: d */
    private final V f20760d;

    /* renamed from: e */
    private final Object f20761e;
    @GuardedBy("overrideLock")

    /* renamed from: g */
    private volatile V f20762g;
    @GuardedBy("cachingLock")

    /* renamed from: h */
    private volatile V f20763h;

    private C3582dp(@NonNull String str, @NonNull V v, @NonNull V v2, @Nullable AbstractC3579dm<V> dmVar) {
        this.f20761e = new Object();
        this.f20762g = null;
        this.f20763h = null;
        this.f20757a = str;
        this.f20759c = v;
        this.f20760d = v2;
        this.f20758b = dmVar;
    }

    /* renamed from: a */
    public final String m16483a() {
        return this.f20757a;
    }

    /* renamed from: a */
    public final V m16482a(@Nullable V v) {
        synchronized (this.f20761e) {
            V v2 = this.f20762g;
        }
        if (v != null) {
            return v;
        }
        if (C3769o.f21419a == null) {
            return this.f20759c;
        }
        C3762kf kfVar = C3769o.f21419a;
        synchronized (f20756f) {
            if (C3762kf.m15837a()) {
                return this.f20763h == null ? this.f20759c : this.f20763h;
            } else if (!C3762kf.m15837a()) {
                C3762kf kfVar2 = C3769o.f21419a;
                try {
                    for (C3582dp dpVar : C3769o.m15747aS()) {
                        synchronized (f20756f) {
                            if (!C3762kf.m15837a()) {
                                try {
                                    dpVar.f20763h = dpVar.f20758b != null ? dpVar.f20758b.mo15694a() : null;
                                } catch (IllegalStateException unused) {
                                    dpVar.f20763h = null;
                                }
                            } else {
                                throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                            }
                        }
                    }
                } catch (SecurityException e) {
                    C3769o.m15767a(e);
                }
                AbstractC3579dm<V> dmVar = this.f20758b;
                if (dmVar == null) {
                    C3762kf kfVar3 = C3769o.f21419a;
                    return this.f20759c;
                }
                try {
                    return dmVar.mo15694a();
                } catch (IllegalStateException unused2) {
                    C3762kf kfVar4 = C3769o.f21419a;
                    return this.f20759c;
                } catch (SecurityException e2) {
                    C3769o.m15767a(e2);
                    C3762kf kfVar5 = C3769o.f21419a;
                    return this.f20759c;
                }
            } else {
                throw new IllegalStateException("Tried to refresh flag cache on main thread or on package side.");
            }
        }
    }
}
