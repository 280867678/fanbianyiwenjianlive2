package com.kwad.components.ad.fullscreen;

import android.app.Activity;
import android.content.Context;
import com.kwad.components.core.video.f;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class d implements KsFullScreenVideoAd {

    /* renamed from: a  reason: collision with root package name */
    private AdTemplate f1644a;

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f1645b;
    private KsFullScreenVideoAd.FullScreenVideoAdInteractionListener c;

    public d(AdTemplate adTemplate) {
        this.f1644a = adTemplate;
        this.f1645b = com.kwad.sdk.core.response.a.d.i(adTemplate);
    }

    private void a(Context context, KsVideoPlayConfig ksVideoPlayConfig) {
        if (!isAdEnable()) {
            com.kwad.sdk.core.d.b.c("KsFullScreenVideoAdControl", "isAdEnable is false");
            return;
        }
        if (ksVideoPlayConfig == null) {
            ksVideoPlayConfig = new KsVideoPlayConfig.Builder().build();
        }
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        KsFullScreenVideoActivityProxy.launch(context, this.f1644a, ksVideoPlayConfig, this.c);
    }

    public final AdTemplate a() {
        return this.f1644a;
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.a.a.M(this.f1645b);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.a.a.L(this.f1645b);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.a.a.Y(this.f1645b);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final boolean isAdEnable() {
        if (com.kwad.sdk.core.config.d.J() >= 0) {
            return true;
        }
        return f.a(this.f1644a);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.report.a.a(this.f1644a, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final void setBidEcpm(int i) {
        this.f1644a.mBidEcpm = i;
        com.kwad.sdk.core.report.a.l(this.f1644a);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final void setFullScreenVideoAdInteractionListener(KsFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.c = fullScreenVideoAdInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final void showFullScreenVideoAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        if (activity == null || ksVideoPlayConfig == null) {
            com.kwad.sdk.core.d.b.e("KsFullScreenVideoAdControl", "showFullScreenVideoAd error, activity or config is null.");
        } else {
            a(activity, ksVideoPlayConfig);
        }
    }
}
