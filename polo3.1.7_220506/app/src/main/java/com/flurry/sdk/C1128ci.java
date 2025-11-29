package com.flurry.sdk;

import com.flurry.sdk.AbstractC1103bx;

/* renamed from: com.flurry.sdk.ci */
/* loaded from: classes.dex */
public final class C1128ci extends AbstractC1103bx {

    /* renamed from: a */
    public final AbstractC1416o<C1003ak> f2576a = new AbstractC1416o<C1003ak>() { // from class: com.flurry.sdk.ci.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1003ak akVar) {
            C1415n.m19299a().f3190g.unsubscribe(C1128ci.this.f2576a);
            C1128ci.this.m19731d();
        }
    };

    public C1128ci(AbstractRunnableC1136cp cpVar, AbstractC1103bx.AbstractC1106a aVar, C1118ca caVar, C1131ck ckVar) {
        super(cpVar, aVar, caVar, ckVar);
    }

    @Override // com.flurry.sdk.AbstractC1103bx
    /* renamed from: b */
    public final void mo19672b() {
        if (C1415n.m19299a().f3190g.m19876c()) {
            m19731d();
            return;
        }
        C1150cy.m19607a("StreamingConfigFetcher", "Waiting for ID provider.");
        C1415n.m19299a().f3190g.subscribe(this.f2576a);
    }

    @Override // com.flurry.sdk.AbstractC1103bx
    /* renamed from: c */
    public final String mo19671c() {
        return C1415n.m19299a().f3191h.f2168a;
    }
}
