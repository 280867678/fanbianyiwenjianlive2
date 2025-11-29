package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDSearchHotResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse */
/* loaded from: classes.dex */
public final class ZYDSearchHotResponse {
    private final List<ZYDHotWord> hot;
    private final List<ZYDVideo> videoList;

    public ZYDSearchHotResponse(List<ZYDHotWord> list, List<ZYDVideo> list2) {
        C5964j.m2153e(list, "hot");
        C5964j.m2153e(list2, "videoList");
        this.hot = list;
        this.videoList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZYDSearchHotResponse copy$default(ZYDSearchHotResponse zYDSearchHotResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zYDSearchHotResponse.hot;
        }
        if ((i & 2) != 0) {
            list2 = zYDSearchHotResponse.videoList;
        }
        return zYDSearchHotResponse.copy(list, list2);
    }

    public final List<ZYDHotWord> component1() {
        return this.hot;
    }

    public final List<ZYDVideo> component2() {
        return this.videoList;
    }

    public final ZYDSearchHotResponse copy(List<ZYDHotWord> list, List<ZYDVideo> list2) {
        C5964j.m2153e(list, "hot");
        C5964j.m2153e(list2, "videoList");
        return new ZYDSearchHotResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDSearchHotResponse)) {
            return false;
        }
        ZYDSearchHotResponse zYDSearchHotResponse = (ZYDSearchHotResponse) obj;
        return C5964j.m2157a(this.hot, zYDSearchHotResponse.hot) && C5964j.m2157a(this.videoList, zYDSearchHotResponse.videoList);
    }

    public final List<ZYDHotWord> getHot() {
        return this.hot;
    }

    public final List<ZYDVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        return this.videoList.hashCode() + (this.hot.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDSearchHotResponse(hot=");
        T.append(this.hot);
        T.append(", videoList=");
        return outline.m3651O(T, this.videoList, ')');
    }
}
