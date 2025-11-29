package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.common.internal.AbstractC3215e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.bn */
/* loaded from: classes.dex */
public final class C2991bn implements AbstractC3215e.AbstractC3220e {

    /* renamed from: a */
    final /* synthetic */ C3058g.C3059a f21058a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2991bn(C3058g.C3059a aVar) {
        this.f21058a = aVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3220e
    /* renamed from: a */
    public final void mo21528a() {
        C3058g.this.f21220q.post(new RunnableC2992bo(this));
    }
}
