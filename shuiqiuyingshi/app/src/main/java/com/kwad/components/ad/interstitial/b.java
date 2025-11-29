package com.kwad.components.ad.interstitial;

import android.app.Activity;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b implements KsInterstitialAd {

    /* renamed from: a  reason: collision with root package name */
    private KsScene f1674a;

    /* renamed from: b  reason: collision with root package name */
    private final AdTemplate f1675b;
    private KsInterstitialAd.AdInteractionListener c;
    private d d;

    public b(KsScene ksScene, AdTemplate adTemplate) {
        this.f1674a = ksScene;
        this.f1675b = adTemplate;
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.a.a.M(com.kwad.sdk.core.response.a.d.i(this.f1675b));
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.a.a.L(com.kwad.sdk.core.response.a.d.i(this.f1675b));
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.a.a.Y(com.kwad.sdk.core.response.a.d.i(this.f1675b));
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final boolean isVideo() {
        return com.kwad.sdk.core.response.a.a.W(com.kwad.sdk.core.response.a.d.i(this.f1675b));
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.report.a.a(this.f1675b, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.c = adInteractionListener;
        d dVar = this.d;
        if (dVar != null) {
            dVar.a(adInteractionListener);
        }
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void setBidEcpm(int i) {
        this.f1675b.mBidEcpm = i;
        com.kwad.sdk.core.report.a.l(this.f1675b);
    }

    @Override // com.kwad.sdk.api.KsInterstitialAd
    public final void showInterstitialAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        AdTemplate adTemplate;
        int i;
        if (activity == null) {
            com.kwad.sdk.core.d.b.e("StayAdHelper", "showInterstitialAd activity must not be null");
            return;
        }
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        if (ksVideoPlayConfig.isVideoSoundEnable()) {
            adTemplate = this.f1675b;
            i = 2;
        } else {
            adTemplate = this.f1675b;
            i = 1;
        }
        adTemplate.mInitVoiceStatus = i;
        if (this.d != null) {
            return;
        }
        d dVar = new d(activity, this.f1675b, ksVideoPlayConfig, this.c);
        this.d = dVar;
        dVar.a();
    }
}
