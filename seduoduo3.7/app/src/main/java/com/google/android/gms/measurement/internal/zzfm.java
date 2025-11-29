package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfm {
    @VisibleForTesting

    /* renamed from: a */
    public final String f21464a;

    /* renamed from: b */
    public final String f21465b;

    /* renamed from: c */
    public final String f21466c;

    /* renamed from: d */
    public final long f21467d;

    /* renamed from: e */
    public final /* synthetic */ zzfj f21468e;

    public zzfm(zzfj zzfjVar, String str, long j) {
        this.f21468e = zzfjVar;
        Preconditions.m24851b(str);
        Preconditions.m24854a(j > 0);
        this.f21464a = String.valueOf(str).concat(":start");
        this.f21465b = String.valueOf(str).concat(":count");
        this.f21466c = String.valueOf(str).concat(":value");
        this.f21467d = j;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22463a(String str, long j) {
        this.f21468e.mo22342c();
        if (m22461c() == 0) {
            m22462b();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.f21468e.m22477s().getLong(this.f21465b, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor edit = this.f21468e.m22477s().edit();
            edit.putString(this.f21466c, str);
            edit.putLong(this.f21465b, 1L);
            edit.apply();
            return;
        }
        long j3 = j2 + 1;
        boolean z = (this.f21468e.m22339j().m21961t().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
        SharedPreferences.Editor edit2 = this.f21468e.m22477s().edit();
        if (z) {
            edit2.putString(this.f21466c, str);
        }
        edit2.putLong(this.f21465b, j3);
        edit2.apply();
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22462b() {
        this.f21468e.mo22342c();
        long b = this.f21468e.mo22132a().mo24756b();
        SharedPreferences.Editor edit = this.f21468e.m22477s().edit();
        edit.remove(this.f21465b);
        edit.remove(this.f21466c);
        edit.putLong(this.f21464a, b);
        edit.apply();
    }

    @WorkerThread
    /* renamed from: c */
    public final long m22461c() {
        return this.f21468e.m22477s().getLong(this.f21464a, 0L);
    }

    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Long> m22464a() {
        long j;
        this.f21468e.mo22342c();
        this.f21468e.mo22342c();
        long c = m22461c();
        if (c == 0) {
            m22462b();
            j = 0;
        } else {
            j = Math.abs(c - this.f21468e.mo22132a().mo24756b());
        }
        long j2 = this.f21467d;
        if (j < j2) {
            return null;
        }
        if (j > (j2 << 1)) {
            m22462b();
            return null;
        }
        String string = this.f21468e.m22477s().getString(this.f21466c, null);
        long j3 = this.f21468e.m22477s().getLong(this.f21465b, 0L);
        m22462b();
        if (string == null || j3 <= 0) {
            return zzfj.f21426c;
        }
        return new Pair<>(string, Long.valueOf(j3));
    }
}
