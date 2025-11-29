package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDCommonResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCommonResponse */
/* loaded from: classes.dex */
public final class ZYDCommonResponse {
    private final List<ZYDVideo> videoList;

    public ZYDCommonResponse(List<ZYDVideo> list) {
        C5964j.m2153e(list, "videoList");
        this.videoList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZYDCommonResponse copy$default(ZYDCommonResponse zYDCommonResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zYDCommonResponse.videoList;
        }
        return zYDCommonResponse.copy(list);
    }

    public final List<ZYDVideo> component1() {
        return this.videoList;
    }

    public final ZYDCommonResponse copy(List<ZYDVideo> list) {
        C5964j.m2153e(list, "videoList");
        return new ZYDCommonResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDCommonResponse) && C5964j.m2157a(this.videoList, ((ZYDCommonResponse) obj).videoList);
    }

    public final List<ZYDVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        return this.videoList.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("ZYDCommonResponse(videoList="), this.videoList, ')');
    }
}
