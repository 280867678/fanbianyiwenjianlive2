package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AVFYuanChuangVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponse */
/* loaded from: classes.dex */
public final class AVFYuanChuangVideosResponse {
    private final List<AVFVideo> list;

    public AVFYuanChuangVideosResponse(List<AVFVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFYuanChuangVideosResponse copy$default(AVFYuanChuangVideosResponse aVFYuanChuangVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFYuanChuangVideosResponse.list;
        }
        return aVFYuanChuangVideosResponse.copy(list);
    }

    public final List<AVFVideo> component1() {
        return this.list;
    }

    public final AVFYuanChuangVideosResponse copy(List<AVFVideo> list) {
        C5964j.m2153e(list, "list");
        return new AVFYuanChuangVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFYuanChuangVideosResponse) && C5964j.m2157a(this.list, ((AVFYuanChuangVideosResponse) obj).list);
    }

    public final List<AVFVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("AVFYuanChuangVideosResponse(list="), this.list, ')');
    }
}
