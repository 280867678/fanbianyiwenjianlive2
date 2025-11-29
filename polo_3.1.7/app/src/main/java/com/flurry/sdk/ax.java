package com.flurry.sdk;

/* loaded from: classes.dex */
public final class ax extends m<aw> {

    /* renamed from: a  reason: collision with root package name */
    public String f1561a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1562b = false;

    /* renamed from: d  reason: collision with root package name */
    public o<r> f1563d = new o<r>() { // from class: com.flurry.sdk.ax.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(r rVar) {
            ax axVar = ax.this;
            axVar.notifyObservers(new aw(axVar.f1561a, ax.this.f1562b));
        }
    };

    /* renamed from: e  reason: collision with root package name */
    public q f1564e;

    public ax(q qVar) {
        super("NotificationProvider");
        this.f1564e = qVar;
        this.f1564e.subscribe(this.f1563d);
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1564e.unsubscribe(this.f1563d);
    }

    @Override // com.flurry.sdk.m
    public final void subscribe(final o<aw> oVar) {
        super.subscribe(oVar);
        final aw awVar = new aw(this.f1561a, this.f1562b);
        runAsync(new eb() { // from class: com.flurry.sdk.ax.2
            @Override // com.flurry.sdk.eb
            public final void a() {
                oVar.a(awVar);
            }
        });
    }
}
