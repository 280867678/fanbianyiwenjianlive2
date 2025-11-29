package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFTagResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFTagResponse */
/* loaded from: classes.dex */
public final class AVFTagResponse {
    private final List<AVFTag> data;

    public AVFTagResponse(List<AVFTag> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFTagResponse copy$default(AVFTagResponse aVFTagResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFTagResponse.data;
        }
        return aVFTagResponse.copy(list);
    }

    public final List<AVFTag> component1() {
        return this.data;
    }

    public final AVFTagResponse copy(List<AVFTag> list) {
        C5964j.m2153e(list, "data");
        return new AVFTagResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFTagResponse) && C5964j.m2157a(this.data, ((AVFTagResponse) obj).data);
    }

    public final List<AVFTag> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("AVFTagResponse(data="), this.data, ')');
    }
}
