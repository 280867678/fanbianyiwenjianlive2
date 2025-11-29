package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
final class o0 extends g1 {

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ ConnectionResult f5860b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ n0 f5861c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(n0 n0Var, e1 e1Var, ConnectionResult connectionResult) {
        super(e1Var);
        this.f5861c = n0Var;
        this.f5860b = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.g1
    @GuardedBy("mLock")
    public final void a() {
        this.f5861c.q0.b(this.f5860b);
    }
}
