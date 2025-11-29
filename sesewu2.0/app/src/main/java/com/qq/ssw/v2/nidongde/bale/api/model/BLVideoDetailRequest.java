package com.qq.ssw.v2.nidongde.bale.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLVideoDetailRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLVideoDetailRequest */
/* loaded from: classes.dex */
public final class BLVideoDetailRequest {
    private final String videoId;

    public BLVideoDetailRequest(String str) {
        C5964j.m2153e(str, "videoId");
        this.videoId = str;
    }

    public static /* synthetic */ BLVideoDetailRequest copy$default(BLVideoDetailRequest bLVideoDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLVideoDetailRequest.videoId;
        }
        return bLVideoDetailRequest.copy(str);
    }

    public final String component1() {
        return this.videoId;
    }

    public final BLVideoDetailRequest copy(String str) {
        C5964j.m2153e(str, "videoId");
        return new BLVideoDetailRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BLVideoDetailRequest) && C5964j.m2157a(this.videoId, ((BLVideoDetailRequest) obj).videoId);
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return this.videoId.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("BLVideoDetailRequest(videoId="), this.videoId, ')');
    }
}
