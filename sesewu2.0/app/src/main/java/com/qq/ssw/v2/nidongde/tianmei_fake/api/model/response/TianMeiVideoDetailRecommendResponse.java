package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiVideoDetailRecommendResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse */
/* loaded from: classes.dex */
public final class TianMeiVideoDetailRecommendResponse {
    private final List<TianMeiFakeVideo> videos;

    public TianMeiVideoDetailRecommendResponse(List<TianMeiFakeVideo> list) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiVideoDetailRecommendResponse copy$default(TianMeiVideoDetailRecommendResponse tianMeiVideoDetailRecommendResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiVideoDetailRecommendResponse.videos;
        }
        return tianMeiVideoDetailRecommendResponse.copy(list);
    }

    public final List<TianMeiFakeVideo> component1() {
        return this.videos;
    }

    public final TianMeiVideoDetailRecommendResponse copy(List<TianMeiFakeVideo> list) {
        C5964j.m2153e(list, "videos");
        return new TianMeiVideoDetailRecommendResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiVideoDetailRecommendResponse) && C5964j.m2157a(this.videos, ((TianMeiVideoDetailRecommendResponse) obj).videos);
    }

    public final List<TianMeiFakeVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TianMeiVideoDetailRecommendResponse(videos="), this.videos, ')');
    }
}
