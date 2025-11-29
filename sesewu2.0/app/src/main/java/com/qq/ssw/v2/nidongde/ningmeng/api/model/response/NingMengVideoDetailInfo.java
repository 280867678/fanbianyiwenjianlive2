package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NingMengVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetailInfo */
/* loaded from: classes.dex */
public final class NingMengVideoDetailInfo {
    private final String playUrl;
    private final String vId;
    private final String vTitle;

    public NingMengVideoDetailInfo(String str, String str2, String str3) {
        outline.m3612n0(str, "playUrl", str2, "vId", str3, "vTitle");
        this.playUrl = str;
        this.vId = str2;
        this.vTitle = str3;
    }

    public static /* synthetic */ NingMengVideoDetailInfo copy$default(NingMengVideoDetailInfo ningMengVideoDetailInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ningMengVideoDetailInfo.playUrl;
        }
        if ((i & 2) != 0) {
            str2 = ningMengVideoDetailInfo.vId;
        }
        if ((i & 4) != 0) {
            str3 = ningMengVideoDetailInfo.vTitle;
        }
        return ningMengVideoDetailInfo.copy(str, str2, str3);
    }

    public final String component1() {
        return this.playUrl;
    }

    public final String component2() {
        return this.vId;
    }

    public final String component3() {
        return this.vTitle;
    }

    public final NingMengVideoDetailInfo copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "playUrl");
        C5964j.m2153e(str2, "vId");
        C5964j.m2153e(str3, "vTitle");
        return new NingMengVideoDetailInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengVideoDetailInfo)) {
            return false;
        }
        NingMengVideoDetailInfo ningMengVideoDetailInfo = (NingMengVideoDetailInfo) obj;
        return C5964j.m2157a(this.playUrl, ningMengVideoDetailInfo.playUrl) && C5964j.m2157a(this.vId, ningMengVideoDetailInfo.vId) && C5964j.m2157a(this.vTitle, ningMengVideoDetailInfo.vTitle);
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getVId() {
        return this.vId;
    }

    public final String getVTitle() {
        return this.vTitle;
    }

    public int hashCode() {
        return this.vTitle.hashCode() + outline.m3647S(this.vId, this.playUrl.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NingMengVideoDetailInfo(playUrl=");
        T.append(this.playUrl);
        T.append(", vId=");
        T.append(this.vId);
        T.append(", vTitle=");
        return outline.m3654L(T, this.vTitle, ')');
    }
}
