package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeRecommendVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeRecommendVideosResponse */
/* loaded from: classes.dex */
public final class TianMeiFakeRecommendVideosResponse {
    private final List<TianMeiFakeVideo> list;

    public TianMeiFakeRecommendVideosResponse(List<TianMeiFakeVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeRecommendVideosResponse copy$default(TianMeiFakeRecommendVideosResponse tianMeiFakeRecommendVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeRecommendVideosResponse.list;
        }
        return tianMeiFakeRecommendVideosResponse.copy(list);
    }

    public final List<TianMeiFakeVideo> component1() {
        return this.list;
    }

    public final TianMeiFakeRecommendVideosResponse copy(List<TianMeiFakeVideo> list) {
        C5964j.m2153e(list, "list");
        return new TianMeiFakeRecommendVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeRecommendVideosResponse) && C5964j.m2157a(this.list, ((TianMeiFakeRecommendVideosResponse) obj).list);
    }

    public final List<TianMeiFakeVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TianMeiFakeRecommendVideosResponse(list="), this.list, ')');
    }
}
