package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoResponse */
/* loaded from: classes.dex */
public final class DXJVideoResponse {
    private final List<DXJVideo> videos;

    public DXJVideoResponse(List<DXJVideo> list) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DXJVideoResponse copy$default(DXJVideoResponse dXJVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dXJVideoResponse.videos;
        }
        return dXJVideoResponse.copy(list);
    }

    public final List<DXJVideo> component1() {
        return this.videos;
    }

    public final DXJVideoResponse copy(List<DXJVideo> list) {
        C5964j.m2153e(list, "videos");
        return new DXJVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DXJVideoResponse) && C5964j.m2157a(this.videos, ((DXJVideoResponse) obj).videos);
    }

    public final List<DXJVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("DXJVideoResponse(videos="), this.videos, ')');
    }
}
