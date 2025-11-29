package com.flurry.sdk;

/* renamed from: com.flurry.sdk.ax */
/* loaded from: classes.dex */
public final class C1033ax extends C1409m<C1032aw> {

    /* renamed from: a */
    public String f2329a;

    /* renamed from: b */
    public boolean f2330b = false;

    /* renamed from: d */
    public AbstractC1416o<C1422r> f2331d = new AbstractC1416o<C1422r>() { // from class: com.flurry.sdk.ax.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1422r rVar) {
            C1033ax axVar = C1033ax.this;
            axVar.notifyObservers(new C1032aw(axVar.f2329a, C1033ax.this.f2330b));
        }
    };

    /* renamed from: e */
    public C1418q f2332e;

    public C1033ax(C1418q qVar) {
        super("NotificationProvider");
        this.f2332e = qVar;
        this.f2332e.subscribe(this.f2331d);
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2332e.unsubscribe(this.f2331d);
    }

    @Override // com.flurry.sdk.C1409m
    public final void subscribe(final AbstractC1416o<C1032aw> oVar) {
        super.subscribe(oVar);
        final C1032aw awVar = new C1032aw(this.f2329a, this.f2330b);
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ax.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                oVar.mo19294a(awVar);
            }
        });
    }
}
