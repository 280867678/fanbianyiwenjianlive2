package com.flurry.sdk;

/* renamed from: com.flurry.sdk.bg */
/* loaded from: classes.dex */
public final class C1055bg extends C1409m<C1054bf> {

    /* renamed from: a */
    public C1005am f2399a;

    /* renamed from: b */
    public C1040bb f2400b;

    /* renamed from: d */
    public C1006an f2401d;

    /* renamed from: e */
    public AbstractC1416o<C1039ba> f2402e = new AbstractC1416o<C1039ba>() { // from class: com.flurry.sdk.bg.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1039ba baVar) {
            final C1039ba baVar2 = baVar;
            C1055bg.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bg.1.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1054bf bfVar;
                    if (baVar2.f2346e.equals(EnumC1048bc.SESSION_START)) {
                        bfVar = new C1054bf(true, C1055bg.this.f2399a);
                    } else {
                        bfVar = new C1054bf(false, C1055bg.this.f2399a);
                    }
                    C1055bg.this.notifyObservers(bfVar);
                }
            });
        }
    };

    /* renamed from: f */
    public AbstractC1416o<C1005am> f2403f = new AbstractC1416o<C1005am>() { // from class: com.flurry.sdk.bg.2
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1005am amVar) {
            final C1005am amVar2 = amVar;
            C1055bg.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bg.2.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1150cy.m19609a(3, "SessionPropertyProvider", "Receive instant app data");
                    C1055bg.this.f2399a = amVar2;
                }
            });
        }
    };

    public C1055bg(C1040bb bbVar, C1006an anVar) {
        super("SessionPropertyProvider");
        this.f2400b = bbVar;
        this.f2400b.subscribe(this.f2402e);
        this.f2401d = anVar;
        this.f2401d.subscribe(this.f2403f);
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2400b.unsubscribe(this.f2402e);
        this.f2401d.unsubscribe(this.f2403f);
    }
}
