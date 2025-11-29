package com.lingrui.app.entity;

import com.stx.xhb.androidx.entity.SimpleBannerInfo;

/* loaded from: classes6.dex */
public class XBannerInfo extends SimpleBannerInfo {
    private String bannerStringUrl;
    private String bannerTitle;

    public XBannerInfo(String str, String str2) {
        this.bannerStringUrl = str;
        this.bannerTitle = str2;
    }

    @Override // com.stx.xhb.androidx.entity.BaseBannerInfo
    /* renamed from: getXBannerUrl  reason: collision with other method in class */
    public String mo2362getXBannerUrl() {
        return this.bannerStringUrl;
    }

    @Override // com.stx.xhb.androidx.entity.SimpleBannerInfo, com.stx.xhb.androidx.entity.BaseBannerInfo
    public String getXBannerTitle() {
        return this.bannerTitle;
    }
}
