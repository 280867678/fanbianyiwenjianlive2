package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eo */
/* loaded from: classes.dex */
public final class C3971eo {
    @VisibleForTesting

    /* renamed from: a */
    private final String f22894a;

    /* renamed from: b */
    private final String f22895b;

    /* renamed from: c */
    private final String f22896c;

    /* renamed from: d */
    private final long f22897d;

    /* renamed from: e */
    private final /* synthetic */ C3967ek f22898e;

    private C3971eo(C3967ek ekVar, String str, long j) {
        this.f22898e = ekVar;
        C3156aa.m21633a(str);
        C3156aa.m21627b(j > 0);
        this.f22894a = String.valueOf(str).concat(":start");
        this.f22895b = String.valueOf(str).concat(":count");
        this.f22896c = String.valueOf(str).concat(":value");
        this.f22897d = j;
    }

    @WorkerThread
    /* renamed from: b */
    private final void m18975b() {
        SharedPreferences y;
        this.f22898e.mo18251j();
        long a = this.f22898e.mo18249l().mo21031a();
        y = this.f22898e.m18984y();
        SharedPreferences.Editor edit = y.edit();
        edit.remove(this.f22895b);
        edit.remove(this.f22896c);
        edit.putLong(this.f22894a, a);
        edit.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18976a(String str, long j) {
        SharedPreferences y;
        SharedPreferences y2;
        SharedPreferences y3;
        this.f22898e.mo18251j();
        if (m18974c() == 0) {
            m18975b();
        }
        if (str == null) {
            str = "";
        }
        y = this.f22898e.m18984y();
        long j2 = y.getLong(this.f22895b, 0L);
        if (j2 <= 0) {
            y3 = this.f22898e.m18984y();
            SharedPreferences.Editor edit = y3.edit();
            edit.putString(this.f22896c, str);
            edit.putLong(this.f22895b, 1L);
            edit.apply();
            return;
        }
        long j3 = j2 + 1;
        boolean z = (this.f22898e.mo18274E_().m18458d().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
        y2 = this.f22898e.m18984y();
        SharedPreferences.Editor edit2 = y2.edit();
        if (z) {
            edit2.putString(this.f22896c, str);
        }
        edit2.putLong(this.f22895b, j3);
        edit2.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Long> m18977a() {
        long j;
        SharedPreferences y;
        SharedPreferences y2;
        this.f22898e.mo18251j();
        this.f22898e.mo18251j();
        long c = m18974c();
        if (c == 0) {
            m18975b();
            j = 0;
        } else {
            j = Math.abs(c - this.f22898e.mo18249l().mo21031a());
        }
        long j2 = this.f22897d;
        if (j < j2) {
            return null;
        }
        if (j > (j2 << 1)) {
            m18975b();
            return null;
        }
        y = this.f22898e.m18984y();
        String string = y.getString(this.f22896c, null);
        y2 = this.f22898e.m18984y();
        long j3 = y2.getLong(this.f22895b, 0L);
        m18975b();
        if (string == null || j3 <= 0) {
            return C3967ek.f22852a;
        }
        return new Pair<>(string, Long.valueOf(j3));
    }

    @WorkerThread
    /* renamed from: c */
    private final long m18974c() {
        SharedPreferences y;
        y = this.f22898e.m18984y();
        return y.getLong(this.f22894a, 0L);
    }
}
