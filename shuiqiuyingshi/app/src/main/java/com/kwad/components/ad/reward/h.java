package com.kwad.components.ad.reward;

import android.app.Activity;
import android.content.Context;
import com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy;
import com.kwad.sdk.api.KsInnerAd;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class h implements KsRewardVideoAd {

    /* renamed from: a  reason: collision with root package name */
    public int f1950a = 1;

    /* renamed from: b  reason: collision with root package name */
    private final AdTemplate f1951b;
    private final AdInfo c;
    private KsRewardVideoAd.RewardAdInteractionListener d;
    private KsRewardVideoAd.RewardAdInteractionListener e;
    private com.kwad.components.ad.reward.b.c f;

    public h(AdTemplate adTemplate) {
        this.f1951b = adTemplate;
        this.c = com.kwad.sdk.core.response.a.d.i(adTemplate);
    }

    private void a(Context context, KsVideoPlayConfig ksVideoPlayConfig) {
        if (!isAdEnable()) {
            com.kwad.sdk.core.d.b.c("KsRewardVideoAdControl", "isAdEnable is false");
            return;
        }
        if (ksVideoPlayConfig == null) {
            ksVideoPlayConfig = new KsVideoPlayConfig.Builder().build();
        }
        KsVideoPlayConfig ksVideoPlayConfig2 = ksVideoPlayConfig;
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        if (com.kwad.sdk.core.response.a.a.aB(this.c)) {
            AdRewardPreviewActivityProxy.launch(context, this.f1951b, com.kwad.sdk.core.response.a.a.N(this.c), this.d);
        } else {
            KSRewardVideoActivityProxy.launch(context, this.f1951b, ksVideoPlayConfig2, this.d, this.e, this.f, this.f1950a);
        }
    }

    public final AdTemplate a() {
        return this.f1951b;
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.a.a.M(this.c);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.a.a.L(this.c);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.a.a.Y(this.c);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final boolean isAdEnable() {
        if (com.kwad.sdk.core.config.d.J() >= 0) {
            return true;
        }
        return com.kwad.components.core.video.f.a(this.f1951b);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.report.a.a(this.f1951b, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final void setBidEcpm(int i) {
        this.f1951b.mBidEcpm = i;
        com.kwad.sdk.core.report.a.l(this.f1951b);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final void setInnerAdInteractionListener(KsInnerAd.KsInnerAdInteractionListener ksInnerAdInteractionListener) {
        this.f = new com.kwad.components.ad.reward.b.c(ksInnerAdInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final void setRewardAdInteractionListener(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.d = rewardAdInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final void setRewardPlayAgainInteractionListener(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.e = rewardAdInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsRewardVideoAd
    public final void showRewardVideoAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        a(activity, ksVideoPlayConfig);
    }
}
