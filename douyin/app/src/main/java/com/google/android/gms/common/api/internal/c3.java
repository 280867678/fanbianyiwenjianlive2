package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.d;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.o;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class c3 extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean p0;
    protected final AtomicReference<d3> q0;
    private final Handler r0;
    protected final d s0;

    /* JADX INFO: Access modifiers changed from: protected */
    public c3(k kVar) {
        this(kVar, d.a());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.q0.set(bundle.getBoolean("resolving_error", false) ? new d3(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a(ConnectionResult connectionResult, int i);

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void b(Bundle bundle) {
        super.b(bundle);
        d3 d3Var = this.q0.get();
        if (d3Var != null) {
            bundle.putBoolean("resolving_error", true);
            bundle.putInt("failed_client_id", d3Var.b());
            bundle.putInt("failed_status", d3Var.a().X());
            bundle.putParcelable("failed_resolution", d3Var.a().Z());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void d() {
        super.d();
        this.p0 = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void e() {
        super.e();
        this.p0 = false;
    }

    protected abstract void f();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void g() {
        this.q0.set(null);
        f();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a(new ConnectionResult(13, null), a(this.q0.get()));
        g();
    }

    @VisibleForTesting
    private c3(k kVar, d dVar) {
        super(kVar);
        this.q0 = new AtomicReference<>(null);
        this.r0 = new o(Looper.getMainLooper());
        this.s0 = dVar;
    }

    public final void b(ConnectionResult connectionResult, int i) {
        d3 d3Var = new d3(connectionResult, i);
        if (this.q0.compareAndSet(null, d3Var)) {
            this.r0.post(new e3(this, d3Var));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<com.google.android.gms.common.api.internal.d3> r0 = r3.q0
            java.lang.Object r0 = r0.get()
            com.google.android.gms.common.api.internal.d3 r0 = (com.google.android.gms.common.api.internal.d3) r0
            r1 = 1
            r2 = 0
            if (r4 == r1) goto L_0x0030
            r5 = 2
            if (r4 == r5) goto L_0x0010
            goto L_0x0055
        L_0x0010:
            com.google.android.gms.common.d r4 = r3.s0
            android.app.Activity r5 = r3.a()
            int r4 = r4.d(r5)
            if (r4 != 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r1 = 0
        L_0x001e:
            if (r0 != 0) goto L_0x0021
            return
        L_0x0021:
            com.google.android.gms.common.ConnectionResult r5 = r0.a()
            int r5 = r5.X()
            r6 = 18
            if (r5 != r6) goto L_0x0056
            if (r4 != r6) goto L_0x0056
            return
        L_0x0030:
            r4 = -1
            if (r5 != r4) goto L_0x0034
            goto L_0x0056
        L_0x0034:
            if (r5 != 0) goto L_0x0055
            r4 = 13
            if (r6 == 0) goto L_0x0040
            java.lang.String r5 = "<<ResolutionFailureErrorDetail>>"
            int r4 = r6.getIntExtra(r5, r4)
        L_0x0040:
            com.google.android.gms.common.api.internal.d3 r5 = new com.google.android.gms.common.api.internal.d3
            com.google.android.gms.common.ConnectionResult r6 = new com.google.android.gms.common.ConnectionResult
            r1 = 0
            r6.<init>(r4, r1)
            int r4 = a(r0)
            r5.<init>(r6, r4)
            java.util.concurrent.atomic.AtomicReference<com.google.android.gms.common.api.internal.d3> r4 = r3.q0
            r4.set(r5)
            r0 = r5
        L_0x0055:
            r1 = 0
        L_0x0056:
            if (r1 == 0) goto L_0x005c
            r3.g()
            return
        L_0x005c:
            if (r0 == 0) goto L_0x0069
            com.google.android.gms.common.ConnectionResult r4 = r0.a()
            int r5 = r0.b()
            r3.a(r4, r5)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.c3.a(int, int, android.content.Intent):void");
    }

    private static int a(@Nullable d3 d3Var) {
        if (d3Var == null) {
            return -1;
        }
        return d3Var.b();
    }
}
