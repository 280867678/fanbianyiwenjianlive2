package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class o4 {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    private final String f6597a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6598b;

    /* renamed from: c  reason: collision with root package name */
    private final String f6599c;

    /* renamed from: d  reason: collision with root package name */
    private final long f6600d;
    private final /* synthetic */ k4 e;

    private o4(k4 k4Var, String str, long j) {
        this.e = k4Var;
        a0.b(str);
        a0.a(j > 0);
        this.f6597a = String.valueOf(str).concat(":start");
        this.f6598b = String.valueOf(str).concat(":count");
        this.f6599c = String.valueOf(str).concat(":value");
        this.f6600d = j;
    }

    @WorkerThread
    private final void b() {
        SharedPreferences C;
        this.e.g();
        long b2 = this.e.l().b();
        C = this.e.C();
        SharedPreferences.Editor edit = C.edit();
        edit.remove(this.f6598b);
        edit.remove(this.f6599c);
        edit.putLong(this.f6597a, b2);
        edit.apply();
    }

    @WorkerThread
    private final long c() {
        SharedPreferences C;
        C = this.e.C();
        return C.getLong(this.f6597a, 0L);
    }

    @WorkerThread
    public final void a(String str, long j) {
        SharedPreferences C;
        SharedPreferences C2;
        SharedPreferences C3;
        this.e.g();
        if (c() == 0) {
            b();
        }
        if (str == null) {
            str = "";
        }
        C = this.e.C();
        long j2 = C.getLong(this.f6598b, 0L);
        if (j2 <= 0) {
            C3 = this.e.C();
            SharedPreferences.Editor edit = C3.edit();
            edit.putString(this.f6599c, str);
            edit.putLong(this.f6598b, 1L);
            edit.apply();
            return;
        }
        long j3 = j2 + 1;
        boolean z = (this.e.j().v().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
        C2 = this.e.C();
        SharedPreferences.Editor edit2 = C2.edit();
        if (z) {
            edit2.putString(this.f6599c, str);
        }
        edit2.putLong(this.f6598b, j3);
        edit2.apply();
    }

    @WorkerThread
    public final Pair<String, Long> a() {
        long j;
        SharedPreferences C;
        SharedPreferences C2;
        this.e.g();
        this.e.g();
        long c2 = c();
        if (c2 == 0) {
            b();
            j = 0;
        } else {
            j = Math.abs(c2 - this.e.l().b());
        }
        long j2 = this.f6600d;
        if (j < j2) {
            return null;
        }
        if (j > (j2 << 1)) {
            b();
            return null;
        }
        C = this.e.C();
        String string = C.getString(this.f6599c, null);
        C2 = this.e.C();
        long j3 = C2.getLong(this.f6598b, 0L);
        b();
        if (string == null || j3 <= 0) {
            return k4.C;
        }
        return new Pair<>(string, Long.valueOf(j3));
    }
}
