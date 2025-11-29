package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoDailyVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse */
/* loaded from: classes.dex */
public final class XiongMaoDailyVideoResponse {
    private final List<XiongMaoVideo> video_list;

    public XiongMaoDailyVideoResponse(List<XiongMaoVideo> list) {
        C5964j.m2153e(list, "video_list");
        this.video_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoDailyVideoResponse copy$default(XiongMaoDailyVideoResponse xiongMaoDailyVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoDailyVideoResponse.video_list;
        }
        return xiongMaoDailyVideoResponse.copy(list);
    }

    public final List<XiongMaoVideo> component1() {
        return this.video_list;
    }

    public final XiongMaoDailyVideoResponse copy(List<XiongMaoVideo> list) {
        C5964j.m2153e(list, "video_list");
        return new XiongMaoDailyVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoDailyVideoResponse) && C5964j.m2157a(this.video_list, ((XiongMaoDailyVideoResponse) obj).video_list);
    }

    public final List<XiongMaoVideo> getVideo_list() {
        return this.video_list;
    }

    public int hashCode() {
        return this.video_list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XiongMaoDailyVideoResponse(video_list="), this.video_list, ')');
    }
}
