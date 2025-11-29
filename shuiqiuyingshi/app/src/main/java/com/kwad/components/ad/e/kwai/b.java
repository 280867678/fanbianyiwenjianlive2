package com.kwad.components.ad.e.kwai;

import com.kwad.components.ad.e.c;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;

/* loaded from: classes6.dex */
public final class b extends com.kwad.sdk.mvp.a {

    /* renamed from: a  reason: collision with root package name */
    public c.a f1508a;

    /* renamed from: b  reason: collision with root package name */
    public KsNativeAd.VideoPlayListener f1509b;
    public AdBasePvFrameLayout c;
    public AdTemplate d;
    public com.kwad.components.core.c.a.b e;
    public com.kwad.components.ad.e.b.a f;

    @Override // com.kwad.sdk.mvp.a
    public final void a() {
        com.kwad.components.core.c.a.b bVar = this.e;
        if (bVar != null) {
            bVar.i();
        }
        this.f.e();
    }
}
