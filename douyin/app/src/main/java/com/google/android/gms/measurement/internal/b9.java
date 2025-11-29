package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.l9;
import com.google.android.gms.internal.measurement.z8;
import kotlinx.coroutines.s0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class b9 {

    /* renamed from: a  reason: collision with root package name */
    private final g f6439a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ t8 f6440b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b9(t8 t8Var) {
        this.f6440b = t8Var;
        this.f6439a = new e9(this, this.f6440b.f6673a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(long j) {
        this.f6440b.g();
        if (this.f6440b.f6673a.e()) {
            if (this.f6440b.m().e(this.f6440b.p().B(), o.c0)) {
                this.f6440b.k().y.a(false);
            }
            if (this.f6440b.m().n(this.f6440b.p().B())) {
                a(this.f6440b.l().b(), false);
                return;
            }
            this.f6439a.c();
            if (this.f6440b.k().a(this.f6440b.l().b())) {
                this.f6440b.k().r.a(true);
                this.f6440b.k().w.a(0L);
            }
            if (this.f6440b.k().r.a()) {
                this.f6439a.a(Math.max(0L, this.f6440b.k().p.a() - this.f6440b.k().w.a()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    public final void b(long j, boolean z) {
        this.f6440b.g();
        if (l9.a() && this.f6440b.m().e(this.f6440b.p().B(), o.g0)) {
            if (this.f6440b.f6673a.e()) {
                this.f6440b.k().v.a(j);
            } else {
                return;
            }
        }
        this.f6440b.b().C().a("Session started, time", Long.valueOf(this.f6440b.l().a()));
        Long l = null;
        if (this.f6440b.m().l(this.f6440b.p().B())) {
            l = Long.valueOf(j / 1000);
        }
        this.f6440b.o().a(s0.f10237c, "_sid", l, j);
        this.f6440b.k().r.a(false);
        Bundle bundle = new Bundle();
        if (this.f6440b.m().l(this.f6440b.p().B())) {
            bundle.putLong("_sid", l.longValue());
        }
        if (this.f6440b.m().a(o.P0) && z) {
            bundle.putLong("_aib", 1L);
        }
        this.f6440b.o().a(s0.f10237c, "_s", j, bundle);
        if (z8.a() && this.f6440b.m().a(o.X0)) {
            String a2 = this.f6440b.k().B.a();
            if (!TextUtils.isEmpty(a2)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", a2);
                this.f6440b.o().a(s0.f10237c, "_ssr", j, bundle2);
            }
        }
        if (!l9.a() || !this.f6440b.m().e(this.f6440b.p().B(), o.g0)) {
            this.f6440b.k().v.a(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(long j, boolean z) {
        this.f6440b.g();
        this.f6440b.C();
        if (this.f6440b.k().a(j)) {
            this.f6440b.k().r.a(true);
            this.f6440b.k().w.a(0L);
        }
        if (z && this.f6440b.m().o(this.f6440b.p().B())) {
            this.f6440b.k().v.a(j);
        }
        if (this.f6440b.k().r.a()) {
            b(j, z);
        }
    }
}
