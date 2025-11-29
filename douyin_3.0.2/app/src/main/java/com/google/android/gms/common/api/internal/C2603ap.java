package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC2852e;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.ap */
/* loaded from: classes.dex */
final class C2603ap extends AbstractC2621bg {

    /* renamed from: a */
    private final /* synthetic */ AbstractC2852e.AbstractC2855c f18963a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2603ap(C2601an anVar, AbstractC2619be beVar, AbstractC2852e.AbstractC2855c cVar) {
        super(beVar);
        this.f18963a = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2621bg
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19652a() {
        this.f18963a.mo18944a(new ConnectionResult(16, null));
    }
}
