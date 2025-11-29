package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.c;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public class u1 extends c3 {
    private l<Void> t0 = new l<>();

    private u1(k kVar) {
        super(kVar);
        this.o0.a("GmsAvailabilityHelper", this);
    }

    public static u1 b(Activity activity) {
        k a2 = LifecycleCallback.a(activity);
        u1 u1Var = (u1) a2.a("GmsAvailabilityHelper", u1.class);
        if (u1Var == null) {
            return new u1(a2);
        }
        if (u1Var.t0.a().d()) {
            u1Var.t0 = new l<>();
        }
        return u1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.c3
    public final void a(ConnectionResult connectionResult, int i) {
        this.t0.a(c.a(new Status(connectionResult.X(), connectionResult.Y(), connectionResult.Z())));
    }

    @Override // com.google.android.gms.common.api.internal.c3
    protected final void f() {
        int d2 = this.s0.d(this.o0.d());
        if (d2 == 0) {
            this.t0.a((l<Void>) null);
        } else if (!this.t0.a().d()) {
            b(new ConnectionResult(d2, null), 0);
        }
    }

    public final k<Void> h() {
        return this.t0.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void b() {
        super.b();
        this.t0.b(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }
}
