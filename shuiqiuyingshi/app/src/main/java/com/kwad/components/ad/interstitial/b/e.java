package com.kwad.components.ad.interstitial.b;

import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: classes6.dex */
public final class e extends b {

    /* renamed from: a  reason: collision with root package name */
    private c f1728a;

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f1729b;

    public e(AdInfo adInfo) {
        this.f1729b = adInfo;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1728a = (c) t();
        if (!(com.kwad.sdk.core.response.a.a.aT(this.f1729b) || com.kwad.sdk.core.response.a.a.ba(this.f1729b)) || this.f1728a.f1682a.mAdScene == null) {
            return;
        }
        this.f1729b.adConversionInfo.deeplinkUrl = com.kwad.components.core.c.a.c.a(u(), this.f1729b, this.f1728a.f1682a.mAdScene);
    }
}
