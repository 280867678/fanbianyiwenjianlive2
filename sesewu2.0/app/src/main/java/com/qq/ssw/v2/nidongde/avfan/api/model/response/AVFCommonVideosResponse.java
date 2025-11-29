package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFCommonVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponse */
/* loaded from: classes.dex */
public final class AVFCommonVideosResponse {
    private final List<AVFVideo> data;
    private final String domain;

    public AVFCommonVideosResponse(List<AVFVideo> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFCommonVideosResponse copy$default(AVFCommonVideosResponse aVFCommonVideosResponse, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFCommonVideosResponse.data;
        }
        if ((i & 2) != 0) {
            str = aVFCommonVideosResponse.domain;
        }
        return aVFCommonVideosResponse.copy(list, str);
    }

    public final List<AVFVideo> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final AVFCommonVideosResponse copy(List<AVFVideo> list, String str) {
        C5964j.m2153e(list, "data");
        C5964j.m2153e(str, "domain");
        return new AVFCommonVideosResponse(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFCommonVideosResponse)) {
            return false;
        }
        AVFCommonVideosResponse aVFCommonVideosResponse = (AVFCommonVideosResponse) obj;
        return C5964j.m2157a(this.data, aVFCommonVideosResponse.data) && C5964j.m2157a(this.domain, aVFCommonVideosResponse.domain);
    }

    public final List<AVFVideo> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        return this.domain.hashCode() + (this.data.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFCommonVideosResponse(data=");
        T.append(this.data);
        T.append(", domain=");
        return outline.m3654L(T, this.domain, ')');
    }
}
