package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class c9 extends g {
    private final /* synthetic */ z8 e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(z8 z8Var, z5 z5Var) {
        super(z5Var);
        this.e = z8Var;
    }

    @Override // com.google.android.gms.measurement.internal.g
    @WorkerThread
    public final void a() {
        this.e.c();
    }
}
