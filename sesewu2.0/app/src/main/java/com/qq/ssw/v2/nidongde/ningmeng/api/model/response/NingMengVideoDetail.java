package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NingMengVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetail */
/* loaded from: classes.dex */
public final class NingMengVideoDetail {
    private final NingMengVideoDetailInfo videoInfo;

    public NingMengVideoDetail(NingMengVideoDetailInfo ningMengVideoDetailInfo) {
        C5964j.m2153e(ningMengVideoDetailInfo, "videoInfo");
        this.videoInfo = ningMengVideoDetailInfo;
    }

    public static /* synthetic */ NingMengVideoDetail copy$default(NingMengVideoDetail ningMengVideoDetail, NingMengVideoDetailInfo ningMengVideoDetailInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            ningMengVideoDetailInfo = ningMengVideoDetail.videoInfo;
        }
        return ningMengVideoDetail.copy(ningMengVideoDetailInfo);
    }

    public final NingMengVideoDetailInfo component1() {
        return this.videoInfo;
    }

    public final NingMengVideoDetail copy(NingMengVideoDetailInfo ningMengVideoDetailInfo) {
        C5964j.m2153e(ningMengVideoDetailInfo, "videoInfo");
        return new NingMengVideoDetail(ningMengVideoDetailInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NingMengVideoDetail) && C5964j.m2157a(this.videoInfo, ((NingMengVideoDetail) obj).videoInfo);
    }

    public final NingMengVideoDetailInfo getVideoInfo() {
        return this.videoInfo;
    }

    public int hashCode() {
        return this.videoInfo.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NingMengVideoDetail(videoInfo=");
        T.append(this.videoInfo);
        T.append(')');
        return T.toString();
    }
}
