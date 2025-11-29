package com.flurry.sdk;

/* loaded from: classes.dex */
public final class fj extends fr implements fm {
    public fj(fm fmVar) {
        super("BufferModule", fmVar);
    }

    @Override // com.flurry.sdk.fr
    public final void a(final jq jqVar) {
        runAsync(new eb() { // from class: com.flurry.sdk.fj.1
            @Override // com.flurry.sdk.eb
            public final void a() {
                fj.this.d(jqVar);
            }
        });
    }
}
