package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class n6 implements Runnable {
    private final /* synthetic */ long o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n6(i6 i6Var, long j) {
        this.p0 = i6Var;
        this.o0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i6 i6Var = this.p0;
        long j = this.o0;
        i6Var.g();
        i6Var.d();
        i6Var.x();
        i6Var.b().B().a("Resetting analytics data (FE)");
        t8 u = i6Var.u();
        u.g();
        u.e.a();
        if (i6Var.m().i(i6Var.p().B())) {
            i6Var.k().j.a(j);
        }
        if (!TextUtils.isEmpty(i6Var.k().B.a())) {
            i6Var.k().B.a(null);
        }
        boolean e = i6Var.f6673a.e();
        if (!i6Var.m().p()) {
            i6Var.k().d(!e);
        }
        i6Var.r().D();
        i6Var.h = !e;
        this.p0.r().a(new AtomicReference<>());
    }
}
