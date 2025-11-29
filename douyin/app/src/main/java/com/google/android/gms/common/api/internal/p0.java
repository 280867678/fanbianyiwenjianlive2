package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.e;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
final class p0 extends g1 {

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ e.c f5867b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(n0 n0Var, e1 e1Var, e.c cVar) {
        super(e1Var);
        this.f5867b = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.g1
    @GuardedBy("mLock")
    public final void a() {
        this.f5867b.a(new ConnectionResult(16, null));
    }
}
