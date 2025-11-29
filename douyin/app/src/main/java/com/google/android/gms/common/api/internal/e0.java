package com.google.android.gms.common.api.internal;

import android.app.Activity;
import b.b.b;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a0;

/* loaded from: classes.dex */
public class e0 extends c3 {
    private final b<z2<?>> t0 = new b<>();
    private g u0;

    private e0(k kVar) {
        super(kVar);
        this.o0.a("ConnectionlessLifecycleHelper", this);
    }

    public static void a(Activity activity, g gVar, z2<?> z2Var) {
        k a2 = LifecycleCallback.a(activity);
        e0 e0Var = (e0) a2.a("ConnectionlessLifecycleHelper", e0.class);
        if (e0Var == null) {
            e0Var = new e0(a2);
        }
        e0Var.u0 = gVar;
        a0.a(z2Var, "ApiKey cannot be null");
        e0Var.t0.add(z2Var);
        gVar.a(e0Var);
    }

    private final void i() {
        if (!this.t0.isEmpty()) {
            this.u0.a(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void c() {
        super.c();
        i();
    }

    @Override // com.google.android.gms.common.api.internal.c3, com.google.android.gms.common.api.internal.LifecycleCallback
    public void d() {
        super.d();
        i();
    }

    @Override // com.google.android.gms.common.api.internal.c3, com.google.android.gms.common.api.internal.LifecycleCallback
    public void e() {
        super.e();
        this.u0.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.c3
    protected final void f() {
        this.u0.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final b<z2<?>> h() {
        return this.t0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.c3
    public final void a(ConnectionResult connectionResult, int i) {
        this.u0.a(connectionResult, i);
    }
}
