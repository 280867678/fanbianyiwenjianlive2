package com.kwad.components.ad.reward.b;

import com.kwad.sdk.api.KsInnerAd;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class a implements KsInnerAd {

    /* renamed from: a */
    private final AdTemplate f1874a;

    /* renamed from: b */
    private final int f1875b;

    public a(AdTemplate adTemplate, int i) {
        this.f1874a = adTemplate;
        this.f1875b = i;
    }

    public final AdTemplate a() {
        return this.f1874a;
    }

    @Override // com.kwad.sdk.api.KsInnerAd
    public final int getType() {
        return this.f1875b;
    }
}
