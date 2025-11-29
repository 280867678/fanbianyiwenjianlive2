package com.kwad.components.ad.fullscreen;

import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private AdTemplate f1595a;

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f1596b;

    public b(AdTemplate adTemplate) {
        this.f1595a = adTemplate;
        this.f1596b = com.kwad.sdk.core.response.a.d.i(adTemplate);
    }

    public final AdTemplate a() {
        return this.f1595a;
    }

    public final AdInfo b() {
        return this.f1596b;
    }

    public final boolean c() {
        return com.kwad.sdk.core.response.a.d.w(this.f1595a);
    }
}
