package com.qq.ssw.v2.nidongde.wqsq.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: WQSQRelateVideoRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.request.WQSQRelateVideoRequest */
/* loaded from: classes.dex */
public final class WQSQRelateVideoRequest {
    private final String type;
    private final String video_id;

    public WQSQRelateVideoRequest(String str, String str2) {
        C5964j.m2153e(str, "type");
        C5964j.m2153e(str2, "video_id");
        this.type = str;
        this.video_id = str2;
    }

    public static /* synthetic */ WQSQRelateVideoRequest copy$default(WQSQRelateVideoRequest wQSQRelateVideoRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQRelateVideoRequest.type;
        }
        if ((i & 2) != 0) {
            str2 = wQSQRelateVideoRequest.video_id;
        }
        return wQSQRelateVideoRequest.copy(str, str2);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.video_id;
    }

    public final WQSQRelateVideoRequest copy(String str, String str2) {
        C5964j.m2153e(str, "type");
        C5964j.m2153e(str2, "video_id");
        return new WQSQRelateVideoRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQRelateVideoRequest)) {
            return false;
        }
        WQSQRelateVideoRequest wQSQRelateVideoRequest = (WQSQRelateVideoRequest) obj;
        return C5964j.m2157a(this.type, wQSQRelateVideoRequest.type) && C5964j.m2157a(this.video_id, wQSQRelateVideoRequest.video_id);
    }

    public final String getType() {
        return this.type;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public int hashCode() {
        return this.video_id.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQRelateVideoRequest(type=");
        T.append(this.type);
        T.append(", video_id=");
        return outline.m3654L(T, this.video_id, ')');
    }

    public /* synthetic */ WQSQRelateVideoRequest(String str, String str2, int i, DefaultConstructorMarker fVar) {
        this((i & 1) != 0 ? "0" : str, str2);
    }
}
