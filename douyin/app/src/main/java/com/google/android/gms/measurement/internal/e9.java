package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class e9 extends g {
    private final /* synthetic */ b9 e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(b9 b9Var, z5 z5Var) {
        super(z5Var);
        this.e = b9Var;
    }

    @Override // com.google.android.gms.measurement.internal.g
    @WorkerThread
    public final void a() {
        b9 b9Var = this.e;
        b9Var.f6440b.g();
        b9Var.b(b9Var.f6440b.l().b(), false);
    }
}
