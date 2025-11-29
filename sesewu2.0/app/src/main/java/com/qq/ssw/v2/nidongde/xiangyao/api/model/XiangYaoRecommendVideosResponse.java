package com.qq.ssw.v2.nidongde.xiangyao.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiangYaoRecommendVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse */
/* loaded from: classes.dex */
public final class XiangYaoRecommendVideosResponse {
    private final List<XiangYaoVideo> data;

    public XiangYaoRecommendVideosResponse(List<XiangYaoVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiangYaoRecommendVideosResponse copy$default(XiangYaoRecommendVideosResponse xiangYaoRecommendVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiangYaoRecommendVideosResponse.data;
        }
        return xiangYaoRecommendVideosResponse.copy(list);
    }

    public final List<XiangYaoVideo> component1() {
        return this.data;
    }

    public final XiangYaoRecommendVideosResponse copy(List<XiangYaoVideo> list) {
        C5964j.m2153e(list, "data");
        return new XiangYaoRecommendVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiangYaoRecommendVideosResponse) && C5964j.m2157a(this.data, ((XiangYaoRecommendVideosResponse) obj).data);
    }

    public final List<XiangYaoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiangYaoRecommendVideosResponse(data="), this.data, ')');
    }
}
