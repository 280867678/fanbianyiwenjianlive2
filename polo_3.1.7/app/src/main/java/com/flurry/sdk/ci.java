package com.flurry.sdk;

import com.flurry.sdk.bx;

/* loaded from: classes.dex */
public final class ci extends bx {

    /* renamed from: a  reason: collision with root package name */
    public final o<ak> f1797a = new o<ak>() { // from class: com.flurry.sdk.ci.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(ak akVar) {
            n.a().f2329g.unsubscribe(ci.this.f1797a);
            ci.this.d();
        }
    };

    public ci(cp cpVar, bx.a aVar, ca caVar, ck ckVar) {
        super(cpVar, aVar, caVar, ckVar);
    }

    @Override // com.flurry.sdk.bx
    public final void b() {
        if (n.a().f2329g.c()) {
            d();
            return;
        }
        cy.a("StreamingConfigFetcher", "Waiting for ID provider.");
        n.a().f2329g.subscribe(this.f1797a);
    }

    @Override // com.flurry.sdk.bx
    public final String c() {
        return n.a().f2330h.f1411a;
    }
}
