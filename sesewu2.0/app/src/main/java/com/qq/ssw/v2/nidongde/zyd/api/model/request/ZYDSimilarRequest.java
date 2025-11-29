package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDSimilarRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDSimilarRequest */
/* loaded from: classes.dex */
public final class ZYDSimilarRequest extends ZYDBaseRequest {
    private final String video_id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDSimilarRequest(String str) {
        super(null, 1, null);
        C5964j.m2153e(str, "video_id");
        this.video_id = str;
    }

    public static /* synthetic */ ZYDSimilarRequest copy$default(ZYDSimilarRequest zYDSimilarRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDSimilarRequest.video_id;
        }
        return zYDSimilarRequest.copy(str);
    }

    public final String component1() {
        return this.video_id;
    }

    public final ZYDSimilarRequest copy(String str) {
        C5964j.m2153e(str, "video_id");
        return new ZYDSimilarRequest(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDSimilarRequest) && C5964j.m2157a(this.video_id, ((ZYDSimilarRequest) obj).video_id);
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public int hashCode() {
        return this.video_id.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDSimilarRequest(video_id="), this.video_id, ')');
    }
}
