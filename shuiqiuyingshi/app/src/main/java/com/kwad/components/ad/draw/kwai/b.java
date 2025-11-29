package com.kwad.components.ad.draw.kwai;

import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* loaded from: classes6.dex */
public final class b extends com.kwad.sdk.mvp.a {

    /* renamed from: a  reason: collision with root package name */
    public KsDrawAd.AdInteractionListener f1440a;

    /* renamed from: b  reason: collision with root package name */
    public AdBaseFrameLayout f1441b;
    public AdTemplate c;
    public com.kwad.components.core.c.a.b d;
    public com.kwad.components.ad.draw.b.a e;
    public com.kwad.components.ad.draw.a.a.a f;
    public com.kwad.components.ad.h.b g;

    @Override // com.kwad.sdk.mvp.a
    public final void a() {
        com.kwad.components.core.c.a.b bVar = this.d;
        if (bVar != null) {
            bVar.i();
        }
        this.e.e();
    }
}
