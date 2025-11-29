package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.measurement.w7;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: d  reason: collision with root package name */
    private static volatile Handler f6485d;

    /* renamed from: a  reason: collision with root package name */
    private final z5 f6486a;

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f6487b;

    /* renamed from: c  reason: collision with root package name */
    private volatile long f6488c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(z5 z5Var) {
        a0.a(z5Var);
        this.f6486a = z5Var;
        this.f6487b = new j(this, z5Var);
    }

    private final Handler d() {
        Handler handler;
        if (f6485d != null) {
            return f6485d;
        }
        synchronized (g.class) {
            if (f6485d == null) {
                f6485d = new w7(this.f6486a.f().getMainLooper());
            }
            handler = f6485d;
        }
        return handler;
    }

    public abstract void a();

    public final void a(long j) {
        c();
        if (j >= 0) {
            this.f6488c = this.f6486a.l().b();
            if (!d().postDelayed(this.f6487b, j)) {
                this.f6486a.b().u().a("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    public final boolean b() {
        return this.f6488c != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        this.f6488c = 0L;
        d().removeCallbacks(this.f6487b);
    }
}
