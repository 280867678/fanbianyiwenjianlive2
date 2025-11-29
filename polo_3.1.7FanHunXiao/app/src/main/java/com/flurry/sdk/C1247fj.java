package com.flurry.sdk;

/* renamed from: com.flurry.sdk.fj */
/* loaded from: classes.dex */
public final class C1247fj extends AbstractC1264fr implements AbstractC1254fm {
    public C1247fj(AbstractC1254fm fmVar) {
        super("BufferModule", fmVar);
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: a */
    public final void mo19415a(final AbstractC1397jq jqVar) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fj.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1247fj.this.m19407d(jqVar);
            }
        });
    }
}
