package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.ao */
/* loaded from: classes.dex */
final class C2602ao extends AbstractC2621bg {

    /* renamed from: a */
    private final /* synthetic */ ConnectionResult f18961a;

    /* renamed from: b */
    private final /* synthetic */ C2601an f18962b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2602ao(C2601an anVar, AbstractC2619be beVar, ConnectionResult connectionResult) {
        super(beVar);
        this.f18962b = anVar;
        this.f18961a = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2621bg
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19652a() {
        this.f18962b.f18959a.m19730b(this.f18961a);
    }
}
