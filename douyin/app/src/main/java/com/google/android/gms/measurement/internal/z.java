package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import b.b.a;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.g;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z extends d4 {

    /* renamed from: d  reason: collision with root package name */
    private long f6688d;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Integer> f6687c = new a();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Long> f6686b = new a();

    public z(b5 b5Var) {
        super(b5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void c(String str, long j) {
        d();
        g();
        a0.b(str);
        if (this.f6687c.isEmpty()) {
            this.f6688d = j;
        }
        Integer num = this.f6687c.get(str);
        if (num != null) {
            this.f6687c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (this.f6687c.size() >= 100) {
            b().x().a("Too many ads visible");
        } else {
            this.f6687c.put(str, 1);
            this.f6686b.put(str, Long.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void d(String str, long j) {
        d();
        g();
        a0.b(str);
        Integer num = this.f6687c.get(str);
        if (num != null) {
            n7 B = s().B();
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f6687c.remove(str);
                Long l = this.f6686b.get(str);
                if (l == null) {
                    b().u().a("First ad unit exposure time was never set");
                } else {
                    this.f6686b.remove(str);
                    a(str, j - l.longValue(), B);
                }
                if (this.f6687c.isEmpty()) {
                    long j2 = this.f6688d;
                    if (j2 == 0) {
                        b().u().a("First ad exposure time was never set");
                        return;
                    }
                    a(j - j2, B);
                    this.f6688d = 0L;
                    return;
                }
                return;
            }
            this.f6687c.put(str, Integer.valueOf(intValue));
            return;
        }
        b().u().a("Call to endAdUnitExposure for unknown ad unit id", str);
    }

    public final void a(String str, long j) {
        if (str == null || str.length() == 0) {
            b().u().a("Ad unit id must be a non-empty string");
        } else {
            a().a(new a(this, str, j));
        }
    }

    public final void b(String str, long j) {
        if (str == null || str.length() == 0) {
            b().u().a("Ad unit id must be a non-empty string");
        } else {
            a().a(new b2(this, str, j));
        }
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ z n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ i6 o() {
        return super.o();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t3 p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ r7 r() {
        return super.r();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ m7 s() {
        return super.s();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ s3 t() {
        return super.t();
    }

    @Override // com.google.android.gms.measurement.internal.d4
    public final /* bridge */ /* synthetic */ t8 u() {
        return super.u();
    }

    @WorkerThread
    private final void a(long j, n7 n7Var) {
        if (n7Var == null) {
            b().C().a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            b().C().a("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            m7.a(n7Var, bundle, true);
            o().a("am", "_xa", bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void b(long j) {
        for (String str : this.f6686b.keySet()) {
            this.f6686b.put(str, Long.valueOf(j));
        }
        if (!this.f6686b.isEmpty()) {
            this.f6688d = j;
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @WorkerThread
    private final void a(String str, long j, n7 n7Var) {
        if (n7Var == null) {
            b().C().a("Not logging ad unit exposure. No active activity");
        } else if (j < 1000) {
            b().C().a("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            m7.a(n7Var, bundle, true);
            o().a("am", "_xu", bundle);
        }
    }

    @Override // com.google.android.gms.measurement.internal.d4, com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @WorkerThread
    public final void a(long j) {
        n7 B = s().B();
        for (String str : this.f6686b.keySet()) {
            a(str, j - this.f6686b.get(str).longValue(), B);
        }
        if (!this.f6686b.isEmpty()) {
            a(j - this.f6688d, B);
        }
        b(j);
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
