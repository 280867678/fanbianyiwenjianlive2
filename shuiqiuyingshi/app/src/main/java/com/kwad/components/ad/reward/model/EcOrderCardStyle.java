package com.kwad.components.ad.reward.model;

import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;

/* loaded from: classes6.dex */
public enum EcOrderCardStyle {
    SPIKE_AND_COUPON(1),
    SPIKE(2),
    COUPON(3),
    NO_SPIKE_AND_NO_COUPON(4),
    DEFAULT(5);
    
    private int value;

    EcOrderCardStyle(int i) {
        this.value = i;
    }

    public static EcOrderCardStyle createFromAdInfo(AdInfo adInfo) {
        if (!(com.kwad.components.ad.reward.kwai.b.d(adInfo) || com.kwad.components.ad.reward.kwai.b.c(adInfo))) {
            return null;
        }
        AdProductInfo bd = com.kwad.sdk.core.response.a.a.bd(adInfo);
        boolean hasSpike = bd.hasSpike();
        boolean hasCoupon = bd.hasCoupon();
        return (!hasSpike || !hasCoupon) ? hasSpike ? SPIKE : hasCoupon ? COUPON : bd.hasOriginalPrice() ? NO_SPIKE_AND_NO_COUPON : DEFAULT : SPIKE_AND_COUPON;
    }

    public final int getValue() {
        return this.value;
    }
}
