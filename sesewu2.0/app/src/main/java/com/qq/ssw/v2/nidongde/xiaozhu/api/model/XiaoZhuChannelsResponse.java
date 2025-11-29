package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuChannelsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelsResponse */
/* loaded from: classes.dex */
public final class XiaoZhuChannelsResponse {
    private final List<XiaoZhuChannel> channels;

    public XiaoZhuChannelsResponse(List<XiaoZhuChannel> list) {
        C5964j.m2153e(list, "channels");
        this.channels = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuChannelsResponse copy$default(XiaoZhuChannelsResponse xiaoZhuChannelsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoZhuChannelsResponse.channels;
        }
        return xiaoZhuChannelsResponse.copy(list);
    }

    public final List<XiaoZhuChannel> component1() {
        return this.channels;
    }

    public final XiaoZhuChannelsResponse copy(List<XiaoZhuChannel> list) {
        C5964j.m2153e(list, "channels");
        return new XiaoZhuChannelsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuChannelsResponse) && C5964j.m2157a(this.channels, ((XiaoZhuChannelsResponse) obj).channels);
    }

    public final List<XiaoZhuChannel> getChannels() {
        return this.channels;
    }

    public int hashCode() {
        return this.channels.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiaoZhuChannelsResponse(channels="), this.channels, ')');
    }
}
