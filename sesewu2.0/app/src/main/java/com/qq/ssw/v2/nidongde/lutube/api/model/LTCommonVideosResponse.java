package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTCommonVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTCommonVideosResponse */
/* loaded from: classes.dex */
public final class LTCommonVideosResponse {
    private final List<LTVideoModel> videos;

    public LTCommonVideosResponse(List<LTVideoModel> list) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTCommonVideosResponse copy$default(LTCommonVideosResponse lTCommonVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTCommonVideosResponse.videos;
        }
        return lTCommonVideosResponse.copy(list);
    }

    public final List<LTVideoModel> component1() {
        return this.videos;
    }

    public final LTCommonVideosResponse copy(List<LTVideoModel> list) {
        C5964j.m2153e(list, "videos");
        return new LTCommonVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTCommonVideosResponse) && C5964j.m2157a(this.videos, ((LTCommonVideosResponse) obj).videos);
    }

    public final List<LTVideoModel> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LTCommonVideosResponse(videos="), this.videos, ')');
    }
}
