package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NMVideoDetailRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMVideoDetailRequest */
/* loaded from: classes.dex */
public final class NMVideoDetailRequest {
    private final String videoId;

    public NMVideoDetailRequest(String str) {
        C5964j.m2153e(str, "videoId");
        this.videoId = str;
    }

    public static /* synthetic */ NMVideoDetailRequest copy$default(NMVideoDetailRequest nMVideoDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nMVideoDetailRequest.videoId;
        }
        return nMVideoDetailRequest.copy(str);
    }

    public final String component1() {
        return this.videoId;
    }

    public final NMVideoDetailRequest copy(String str) {
        C5964j.m2153e(str, "videoId");
        return new NMVideoDetailRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NMVideoDetailRequest) && C5964j.m2157a(this.videoId, ((NMVideoDetailRequest) obj).videoId);
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return this.videoId.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("NMVideoDetailRequest(videoId="), this.videoId, ')');
    }
}
