package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.signin.internal.c;
import com.google.android.gms.signin.internal.zaj;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class r0 extends c {

    /* renamed from: d  reason: collision with root package name */
    private final WeakReference<k0> f5880d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r0(k0 k0Var) {
        this.f5880d = new WeakReference<>(k0Var);
    }

    @Override // com.google.android.gms.signin.internal.c, com.google.android.gms.signin.internal.d
    @BinderThread
    public final void a(zaj zajVar) {
        f1 f1Var;
        k0 k0Var = this.f5880d.get();
        if (k0Var != null) {
            f1Var = k0Var.f5836a;
            f1Var.a(new s0(this, k0Var, k0Var, zajVar));
        }
    }
}
