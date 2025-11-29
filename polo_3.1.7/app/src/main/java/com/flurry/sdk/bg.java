package com.flurry.sdk;

/* loaded from: classes.dex */
public final class bg extends m<bf> {

    /* renamed from: a  reason: collision with root package name */
    public am f1627a;

    /* renamed from: b  reason: collision with root package name */
    public bb f1628b;

    /* renamed from: d  reason: collision with root package name */
    public an f1629d;

    /* renamed from: e  reason: collision with root package name */
    public o<ba> f1630e = new o<ba>() { // from class: com.flurry.sdk.bg.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(ba baVar) {
            final ba baVar2 = baVar;
            bg.this.runAsync(new eb() { // from class: com.flurry.sdk.bg.1.1
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    bf bfVar;
                    if (baVar2.f1578e.equals(bc.SESSION_START)) {
                        bfVar = new bf(true, bg.this.f1627a);
                    } else {
                        bfVar = new bf(false, bg.this.f1627a);
                    }
                    bg.this.notifyObservers(bfVar);
                }
            });
        }
    };

    /* renamed from: f  reason: collision with root package name */
    public o<am> f1631f = new o<am>() { // from class: com.flurry.sdk.bg.2
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(am amVar) {
            final am amVar2 = amVar;
            bg.this.runAsync(new eb() { // from class: com.flurry.sdk.bg.2.1
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    cy.a(3, "SessionPropertyProvider", "Receive instant app data");
                    bg.this.f1627a = amVar2;
                }
            });
        }
    };

    public bg(bb bbVar, an anVar) {
        super("SessionPropertyProvider");
        this.f1628b = bbVar;
        this.f1628b.subscribe(this.f1630e);
        this.f1629d = anVar;
        this.f1629d.subscribe(this.f1631f);
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1628b.unsubscribe(this.f1630e);
        this.f1629d.unsubscribe(this.f1631f);
    }
}
