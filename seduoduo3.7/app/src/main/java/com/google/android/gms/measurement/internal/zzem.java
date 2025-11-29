package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzem<V> {

    /* renamed from: a */
    public static final Object f21321a = new Object();

    /* renamed from: b */
    public final String f21322b;

    /* renamed from: c */
    public final zzek<V> f21323c;

    /* renamed from: d */
    public final V f21324d;

    /* renamed from: e */
    public final V f21325e;

    /* renamed from: f */
    public final Object f21326f;

    /* renamed from: g */
    public volatile V f21327g;

    /* renamed from: h */
    public volatile V f21328h;

    public zzem(@NonNull String str, @NonNull V v, @NonNull V v2, @Nullable zzek<V> zzekVar) {
        this.f21326f = new Object();
        this.f21327g = null;
        this.f21328h = null;
        this.f21322b = str;
        this.f21324d = v;
        this.f21325e = v2;
        this.f21323c = zzekVar;
    }

    /* renamed from: a */
    public final String m22625a() {
        return this.f21322b;
    }

    /* renamed from: a */
    public final V m22624a(@Nullable V v) {
        synchronized (this.f21326f) {
            V v2 = this.f21327g;
        }
        if (v != null) {
            return v;
        }
        if (zzen.f21329a == null) {
            return this.f21324d;
        }
        synchronized (f21321a) {
            if (zzx.m21931a()) {
                return this.f21328h == null ? this.f21324d : this.f21328h;
            }
            try {
                for (zzem zzemVar : zzat.m22645ua()) {
                    if (!zzx.m21931a()) {
                        V v3 = null;
                        try {
                            if (zzemVar.f21323c != null) {
                                v3 = zzemVar.f21323c.mo22626b();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f21321a) {
                            zzemVar.f21328h = v3;
                        }
                    } else {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                }
            } catch (SecurityException unused2) {
            }
            zzek<V> zzekVar = this.f21323c;
            if (zzekVar == null) {
                return this.f21324d;
            }
            try {
                return zzekVar.mo22626b();
            } catch (IllegalStateException unused3) {
                return this.f21324d;
            } catch (SecurityException unused4) {
                return this.f21324d;
            }
        }
    }
}
