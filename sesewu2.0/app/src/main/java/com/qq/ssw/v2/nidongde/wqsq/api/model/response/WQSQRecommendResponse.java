package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQRecommendResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQRecommendResponse */
/* loaded from: classes.dex */
public final class WQSQRecommendResponse {
    private final List<WQSQRecommendSection> recommend_list;

    public WQSQRecommendResponse(List<WQSQRecommendSection> list) {
        C5964j.m2153e(list, "recommend_list");
        this.recommend_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQRecommendResponse copy$default(WQSQRecommendResponse wQSQRecommendResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wQSQRecommendResponse.recommend_list;
        }
        return wQSQRecommendResponse.copy(list);
    }

    public final List<WQSQRecommendSection> component1() {
        return this.recommend_list;
    }

    public final WQSQRecommendResponse copy(List<WQSQRecommendSection> list) {
        C5964j.m2153e(list, "recommend_list");
        return new WQSQRecommendResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQRecommendResponse) && C5964j.m2157a(this.recommend_list, ((WQSQRecommendResponse) obj).recommend_list);
    }

    public final List<WQSQRecommendSection> getRecommend_list() {
        return this.recommend_list;
    }

    public int hashCode() {
        return this.recommend_list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("WQSQRecommendResponse(recommend_list="), this.recommend_list, ')');
    }
}
