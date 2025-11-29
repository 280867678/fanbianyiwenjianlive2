package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import kotlinx.coroutines.s0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z8 {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    private long f6692a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    private long f6693b;

    /* renamed from: c  reason: collision with root package name */
    private final g f6694c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ t8 f6695d;

    public z8(t8 t8Var) {
        this.f6695d = t8Var;
        this.f6694c = new c9(this, this.f6695d.f6673a);
        this.f6692a = t8Var.l().a();
        this.f6693b = this.f6692a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void c() {
        this.f6695d.g();
        a(false, false);
        this.f6695d.n().a(this.f6695d.l().a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(long j) {
        this.f6695d.g();
        this.f6694c.c();
        this.f6692a = j;
        this.f6693b = this.f6692a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void b(long j) {
        this.f6694c.c();
        if (this.f6692a != 0) {
            this.f6695d.k().w.a(this.f6695d.k().w.a() + (j - this.f6692a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f6694c.c();
        this.f6692a = 0L;
        this.f6693b = this.f6692a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    public final long b() {
        long a2 = this.f6695d.l().a();
        long j = a2 - this.f6693b;
        this.f6693b = a2;
        return j;
    }

    @WorkerThread
    public final boolean a(boolean z, boolean z2) {
        this.f6695d.g();
        this.f6695d.x();
        long a2 = this.f6695d.l().a();
        this.f6695d.k().v.a(this.f6695d.l().b());
        long j = a2 - this.f6692a;
        if (z || j >= 1000) {
            this.f6695d.k().w.a(j);
            this.f6695d.b().C().a("Recording user engagement, ms", Long.valueOf(j));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j);
            m7.a(this.f6695d.s().B(), bundle, true);
            if (this.f6695d.m().p(this.f6695d.p().B())) {
                if (this.f6695d.m().e(this.f6695d.p().B(), o.j0)) {
                    if (!z2) {
                        b();
                    }
                } else if (z2) {
                    bundle.putLong("_fr", 1L);
                } else {
                    b();
                }
            }
            if (!this.f6695d.m().e(this.f6695d.p().B(), o.j0) || !z2) {
                this.f6695d.o().a(s0.f10237c, "_e", bundle);
            }
            this.f6692a = a2;
            this.f6694c.c();
            this.f6694c.a(Math.max(0L, 3600000 - this.f6695d.k().w.a()));
            return true;
        }
        this.f6695d.b().C().a("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j));
        return false;
    }
}
