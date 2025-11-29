package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFSearchVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFSearchVideosResponse */
/* loaded from: classes.dex */
public final class AVFSearchVideosResponse {
    private final List<AVFVideo> list;

    public AVFSearchVideosResponse(List<AVFVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFSearchVideosResponse copy$default(AVFSearchVideosResponse aVFSearchVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFSearchVideosResponse.list;
        }
        return aVFSearchVideosResponse.copy(list);
    }

    public final List<AVFVideo> component1() {
        return this.list;
    }

    public final AVFSearchVideosResponse copy(List<AVFVideo> list) {
        C5964j.m2153e(list, "list");
        return new AVFSearchVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFSearchVideosResponse) && C5964j.m2157a(this.list, ((AVFSearchVideosResponse) obj).list);
    }

    public final List<AVFVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("AVFSearchVideosResponse(list="), this.list, ')');
    }
}
