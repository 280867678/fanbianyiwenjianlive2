package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.ao */
/* loaded from: classes.dex */
final class C2965ao extends AbstractC2984bg {

    /* renamed from: a */
    private final /* synthetic */ ConnectionResult f20987a;

    /* renamed from: b */
    private final /* synthetic */ C2964an f20988b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2965ao(C2964an anVar, AbstractC2982be beVar, ConnectionResult connectionResult) {
        super(beVar);
        this.f20988b = anVar;
        this.f20987a = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2984bg
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22237a() {
        this.f20988b.f20985a.m22315b(this.f20987a);
    }
}
