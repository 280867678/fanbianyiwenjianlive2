package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class p3<V> {
    private static final Object h = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final String f6606a;

    /* renamed from: b  reason: collision with root package name */
    private final m3<V> f6607b;

    /* renamed from: c  reason: collision with root package name */
    private final V f6608c;

    /* renamed from: d  reason: collision with root package name */
    private final V f6609d;
    private final Object e;
    @GuardedBy("overrideLock")
    private volatile V f;
    @GuardedBy("cachingLock")
    private volatile V g;

    private p3(@NonNull String str, @NonNull V v, @NonNull V v2, @Nullable m3<V> m3Var) {
        this.e = new Object();
        this.f = null;
        this.g = null;
        this.f6606a = str;
        this.f6608c = v;
        this.f6609d = v2;
        this.f6607b = m3Var;
    }

    public final String a() {
        return this.f6606a;
    }

    public final V a(@Nullable V v) {
        List<p3> list;
        synchronized (this.e) {
        }
        if (v != null) {
            return v;
        }
        if (o.f6590a == null) {
            return this.f6608c;
        }
        synchronized (h) {
            if (fa.a()) {
                return this.g == null ? this.f6608c : this.g;
            } else if (!fa.a()) {
                fa faVar = o.f6590a;
                try {
                    list = o.f6591b;
                    for (p3 p3Var : list) {
                        synchronized (h) {
                            if (!fa.a()) {
                                try {
                                    p3Var.g = p3Var.f6607b != null ? p3Var.f6607b.zza() : null;
                                } catch (IllegalStateException unused) {
                                    p3Var.g = null;
                                }
                            } else {
                                throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                            }
                        }
                    }
                } catch (SecurityException e) {
                    o.a(e);
                }
                m3<V> m3Var = this.f6607b;
                if (m3Var == null) {
                    fa faVar2 = o.f6590a;
                    return this.f6608c;
                }
                try {
                    return m3Var.zza();
                } catch (IllegalStateException unused2) {
                    fa faVar3 = o.f6590a;
                    return this.f6608c;
                } catch (SecurityException e2) {
                    o.a(e2);
                    fa faVar4 = o.f6590a;
                    return this.f6608c;
                }
            } else {
                throw new IllegalStateException("Tried to refresh flag cache on main thread or on package side.");
            }
        }
    }
}
