package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuChannelContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse */
/* loaded from: classes.dex */
public final class XiaoZhuChannelContentResponse {
    private final List<XiaoZhuVideo> videos;

    public XiaoZhuChannelContentResponse(List<XiaoZhuVideo> list) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuChannelContentResponse copy$default(XiaoZhuChannelContentResponse xiaoZhuChannelContentResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoZhuChannelContentResponse.videos;
        }
        return xiaoZhuChannelContentResponse.copy(list);
    }

    public final List<XiaoZhuVideo> component1() {
        return this.videos;
    }

    public final XiaoZhuChannelContentResponse copy(List<XiaoZhuVideo> list) {
        C5964j.m2153e(list, "videos");
        return new XiaoZhuChannelContentResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuChannelContentResponse) && C5964j.m2157a(this.videos, ((XiaoZhuChannelContentResponse) obj).videos);
    }

    public final List<XiaoZhuVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoZhuChannelContentResponse(videos="), this.videos, ')');
    }
}
