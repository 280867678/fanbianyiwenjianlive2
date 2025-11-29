package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC3215e;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.ap */
/* loaded from: classes.dex */
final class C2966ap extends AbstractC2984bg {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3215e.AbstractC3218c f20989a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2966ap(C2964an anVar, AbstractC2982be beVar, AbstractC3215e.AbstractC3218c cVar) {
        super(beVar);
        this.f20989a = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2984bg
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22237a() {
        this.f20989a.mo21529a(new ConnectionResult(16, null));
    }
}
