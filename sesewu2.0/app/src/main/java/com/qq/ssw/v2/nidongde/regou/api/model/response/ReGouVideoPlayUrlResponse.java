package com.qq.ssw.v2.nidongde.regou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouVideoPlayUrlResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouVideoPlayUrlResponse */
/* loaded from: classes.dex */
public final class ReGouVideoPlayUrlResponse {
    private final List<ReGouPlayUrl> videoRouteVoList;

    public ReGouVideoPlayUrlResponse(List<ReGouPlayUrl> list) {
        C5964j.m2153e(list, "videoRouteVoList");
        this.videoRouteVoList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReGouVideoPlayUrlResponse copy$default(ReGouVideoPlayUrlResponse reGouVideoPlayUrlResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = reGouVideoPlayUrlResponse.videoRouteVoList;
        }
        return reGouVideoPlayUrlResponse.copy(list);
    }

    public final List<ReGouPlayUrl> component1() {
        return this.videoRouteVoList;
    }

    public final ReGouVideoPlayUrlResponse copy(List<ReGouPlayUrl> list) {
        C5964j.m2153e(list, "videoRouteVoList");
        return new ReGouVideoPlayUrlResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReGouVideoPlayUrlResponse) && C5964j.m2157a(this.videoRouteVoList, ((ReGouVideoPlayUrlResponse) obj).videoRouteVoList);
    }

    public final List<ReGouPlayUrl> getVideoRouteVoList() {
        return this.videoRouteVoList;
    }

    public int hashCode() {
        return this.videoRouteVoList.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ReGouVideoPlayUrlResponse(videoRouteVoList="), this.videoRouteVoList, ')');
    }
}
