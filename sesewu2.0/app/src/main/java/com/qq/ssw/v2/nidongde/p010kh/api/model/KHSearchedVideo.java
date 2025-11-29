package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHSearchedVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHSearchedVideo */
/* loaded from: classes.dex */
public final class KHSearchedVideo {
    private final String productCover;
    private final String productId;
    private final String productTitle;
    private final String times;
    private final int visits;

    public KHSearchedVideo(String str, String str2, String str3, int i, String str4) {
        outline.m3608p0(str, "productId", str2, "productTitle", str3, "productCover", str4, "times");
        this.productId = str;
        this.productTitle = str2;
        this.productCover = str3;
        this.visits = i;
        this.times = str4;
    }

    public static /* synthetic */ KHSearchedVideo copy$default(KHSearchedVideo kHSearchedVideo, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = kHSearchedVideo.productId;
        }
        if ((i2 & 2) != 0) {
            str2 = kHSearchedVideo.productTitle;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = kHSearchedVideo.productCover;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            i = kHSearchedVideo.visits;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = kHSearchedVideo.times;
        }
        return kHSearchedVideo.copy(str, str5, str6, i3, str4);
    }

    public final String component1() {
        return this.productId;
    }

    public final String component2() {
        return this.productTitle;
    }

    public final String component3() {
        return this.productCover;
    }

    public final int component4() {
        return this.visits;
    }

    public final String component5() {
        return this.times;
    }

    public final KHSearchedVideo copy(String str, String str2, String str3, int i, String str4) {
        C5964j.m2153e(str, "productId");
        C5964j.m2153e(str2, "productTitle");
        C5964j.m2153e(str3, "productCover");
        C5964j.m2153e(str4, "times");
        return new KHSearchedVideo(str, str2, str3, i, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHSearchedVideo)) {
            return false;
        }
        KHSearchedVideo kHSearchedVideo = (KHSearchedVideo) obj;
        return C5964j.m2157a(this.productId, kHSearchedVideo.productId) && C5964j.m2157a(this.productTitle, kHSearchedVideo.productTitle) && C5964j.m2157a(this.productCover, kHSearchedVideo.productCover) && this.visits == kHSearchedVideo.visits && C5964j.m2157a(this.times, kHSearchedVideo.times);
    }

    public final String getProductCover() {
        return this.productCover;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductTitle() {
        return this.productTitle;
    }

    public final String getTimes() {
        return this.times;
    }

    public final int getVisits() {
        return this.visits;
    }

    public int hashCode() {
        return this.times.hashCode() + outline.m3637b(this.visits, outline.m3647S(this.productCover, outline.m3647S(this.productTitle, this.productId.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHSearchedVideo(productId=");
        T.append(this.productId);
        T.append(", productTitle=");
        T.append(this.productTitle);
        T.append(", productCover=");
        T.append(this.productCover);
        T.append(", visits=");
        T.append(this.visits);
        T.append(", times=");
        return outline.m3654L(T, this.times, ')');
    }
}
