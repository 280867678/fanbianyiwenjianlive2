package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eo */
/* loaded from: classes.dex */
public final class C3608eo {
    @VisibleForTesting

    /* renamed from: a */
    private final String f20868a;

    /* renamed from: b */
    private final String f20869b;

    /* renamed from: c */
    private final String f20870c;

    /* renamed from: d */
    private final long f20871d;

    /* renamed from: e */
    private final /* synthetic */ C3604ek f20872e;

    private C3608eo(C3604ek ekVar, String str, long j) {
        this.f20872e = ekVar;
        C2793aa.m19048a(str);
        C2793aa.m19042b(j > 0);
        this.f20868a = String.valueOf(str).concat(":start");
        this.f20869b = String.valueOf(str).concat(":count");
        this.f20870c = String.valueOf(str).concat(":value");
        this.f20871d = j;
    }

    @WorkerThread
    /* renamed from: b */
    private final void m16390b() {
        SharedPreferences y;
        this.f20872e.mo15665j();
        long a = this.f20872e.mo15663l().mo18446a();
        y = this.f20872e.m16399y();
        SharedPreferences.Editor edit = y.edit();
        edit.remove(this.f20869b);
        edit.remove(this.f20870c);
        edit.putLong(this.f20868a, a);
        edit.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16391a(String str, long j) {
        SharedPreferences y;
        SharedPreferences y2;
        SharedPreferences y3;
        this.f20872e.mo15665j();
        if (m16389c() == 0) {
            m16390b();
        }
        if (str == null) {
            str = "";
        }
        y = this.f20872e.m16399y();
        long j2 = y.getLong(this.f20869b, 0L);
        if (j2 <= 0) {
            y3 = this.f20872e.m16399y();
            SharedPreferences.Editor edit = y3.edit();
            edit.putString(this.f20870c, str);
            edit.putLong(this.f20869b, 1L);
            edit.apply();
            return;
        }
        long j3 = j2 + 1;
        boolean z = (this.f20872e.mo15688F_().m15873d().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
        y2 = this.f20872e.m16399y();
        SharedPreferences.Editor edit2 = y2.edit();
        if (z) {
            edit2.putString(this.f20870c, str);
        }
        edit2.putLong(this.f20869b, j3);
        edit2.apply();
    }

    @WorkerThread
    /* renamed from: a */
    public final Pair<String, Long> m16392a() {
        long j;
        SharedPreferences y;
        SharedPreferences y2;
        this.f20872e.mo15665j();
        this.f20872e.mo15665j();
        long c = m16389c();
        if (c == 0) {
            m16390b();
            j = 0;
        } else {
            j = Math.abs(c - this.f20872e.mo15663l().mo18446a());
        }
        long j2 = this.f20871d;
        if (j < j2) {
            return null;
        }
        if (j > (j2 << 1)) {
            m16390b();
            return null;
        }
        y = this.f20872e.m16399y();
        String string = y.getString(this.f20870c, null);
        y2 = this.f20872e.m16399y();
        long j3 = y2.getLong(this.f20869b, 0L);
        m16390b();
        if (string == null || j3 <= 0) {
            return C3604ek.f20826a;
        }
        return new Pair<>(string, Long.valueOf(j3));
    }

    @WorkerThread
    /* renamed from: c */
    private final long m16389c() {
        SharedPreferences y;
        y = this.f20872e.m16399y();
        return y.getLong(this.f20868a, 0L);
    }
}
