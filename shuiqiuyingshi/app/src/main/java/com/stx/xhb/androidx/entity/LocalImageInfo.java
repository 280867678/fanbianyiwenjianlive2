package com.stx.xhb.androidx.entity;

/* loaded from: classes6.dex */
public class LocalImageInfo extends SimpleBannerInfo {
    private int bannerRes;

    public LocalImageInfo(int i) {
        this.bannerRes = i;
    }

    @Override // com.stx.xhb.androidx.entity.BaseBannerInfo
    /* renamed from: getXBannerUrl */
    public Integer mo2362getXBannerUrl() {
        return Integer.valueOf(this.bannerRes);
    }
}
