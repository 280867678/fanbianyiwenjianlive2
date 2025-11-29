package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.dp */
/* loaded from: classes.dex */
public final class C3945dp<V> {

    /* renamed from: f */
    private static final Object f22782f = new Object();

    /* renamed from: a */
    private final String f22783a;

    /* renamed from: b */
    private final AbstractC3942dm<V> f22784b;

    /* renamed from: c */
    private final V f22785c;

    /* renamed from: d */
    private final V f22786d;

    /* renamed from: e */
    private final Object f22787e;
    @GuardedBy("overrideLock")

    /* renamed from: g */
    private volatile V f22788g;
    @GuardedBy("cachingLock")

    /* renamed from: h */
    private volatile V f22789h;

    private C3945dp(@NonNull String str, @NonNull V v, @NonNull V v2, @Nullable AbstractC3942dm<V> dmVar) {
        this.f22787e = new Object();
        this.f22788g = null;
        this.f22789h = null;
        this.f22783a = str;
        this.f22785c = v;
        this.f22786d = v2;
        this.f22784b = dmVar;
    }

    /* renamed from: a */
    public final String m19068a() {
        return this.f22783a;
    }

    /* renamed from: a */
    public final V m19067a(@Nullable V v) {
        synchronized (this.f22787e) {
            V v2 = this.f22788g;
        }
        if (v != null) {
            return v;
        }
        if (C4132o.f23445a == null) {
            return this.f22785c;
        }
        C4125kf kfVar = C4132o.f23445a;
        synchronized (f22782f) {
            if (C4125kf.m18422a()) {
                return this.f22789h == null ? this.f22785c : this.f22789h;
            } else if (!C4125kf.m18422a()) {
                C4125kf kfVar2 = C4132o.f23445a;
                try {
                    for (C3945dp dpVar : C4132o.m18332aS()) {
                        synchronized (f22782f) {
                            if (!C4125kf.m18422a()) {
                                try {
                                    dpVar.f22789h = dpVar.f22784b != null ? dpVar.f22784b.mo18279a() : null;
                                } catch (IllegalStateException unused) {
                                    dpVar.f22789h = null;
                                }
                            } else {
                                throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                            }
                        }
                    }
                } catch (SecurityException e) {
                    C4132o.m18352a(e);
                }
                AbstractC3942dm<V> dmVar = this.f22784b;
                if (dmVar == null) {
                    C4125kf kfVar3 = C4132o.f23445a;
                    return this.f22785c;
                }
                try {
                    return dmVar.mo18279a();
                } catch (IllegalStateException unused2) {
                    C4125kf kfVar4 = C4132o.f23445a;
                    return this.f22785c;
                } catch (SecurityException e2) {
                    C4132o.m18352a(e2);
                    C4125kf kfVar5 = C4132o.f23445a;
                    return this.f22785c;
                }
            } else {
                throw new IllegalStateException("Tried to refresh flag cache on main thread or on package side.");
            }
        }
    }
}
