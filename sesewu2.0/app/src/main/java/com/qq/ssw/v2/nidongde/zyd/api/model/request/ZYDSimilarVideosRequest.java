package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDSimilarVideosRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDSimilarVideosRequest */
/* loaded from: classes.dex */
public final class ZYDSimilarVideosRequest {
    private final String video_id;

    public ZYDSimilarVideosRequest(String str) {
        C5964j.m2153e(str, "video_id");
        this.video_id = str;
    }

    public static /* synthetic */ ZYDSimilarVideosRequest copy$default(ZYDSimilarVideosRequest zYDSimilarVideosRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDSimilarVideosRequest.video_id;
        }
        return zYDSimilarVideosRequest.copy(str);
    }

    public final String component1() {
        return this.video_id;
    }

    public final ZYDSimilarVideosRequest copy(String str) {
        C5964j.m2153e(str, "video_id");
        return new ZYDSimilarVideosRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDSimilarVideosRequest) && C5964j.m2157a(this.video_id, ((ZYDSimilarVideosRequest) obj).video_id);
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public int hashCode() {
        return this.video_id.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDSimilarVideosRequest(video_id="), this.video_id, ')');
    }
}
