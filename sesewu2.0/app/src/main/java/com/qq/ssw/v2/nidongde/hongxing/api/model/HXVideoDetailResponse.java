package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideoDetailResponse */
/* loaded from: classes.dex */
public final class HXVideoDetailResponse {
    private final HXVideo video_info;

    public HXVideoDetailResponse(HXVideo hXVideo) {
        C5964j.m2153e(hXVideo, "video_info");
        this.video_info = hXVideo;
    }

    public static /* synthetic */ HXVideoDetailResponse copy$default(HXVideoDetailResponse hXVideoDetailResponse, HXVideo hXVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            hXVideo = hXVideoDetailResponse.video_info;
        }
        return hXVideoDetailResponse.copy(hXVideo);
    }

    public final HXVideo component1() {
        return this.video_info;
    }

    public final HXVideoDetailResponse copy(HXVideo hXVideo) {
        C5964j.m2153e(hXVideo, "video_info");
        return new HXVideoDetailResponse(hXVideo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HXVideoDetailResponse) && C5964j.m2157a(this.video_info, ((HXVideoDetailResponse) obj).video_info);
    }

    public final HXVideo getVideo_info() {
        return this.video_info;
    }

    public int hashCode() {
        return this.video_info.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXVideoDetailResponse(video_info=");
        T.append(this.video_info);
        T.append(')');
        return T.toString();
    }
}
