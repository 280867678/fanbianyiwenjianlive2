package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTVideoListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoListModel */
/* loaded from: classes.dex */
public final class LTVideoListModel {
    private final List<LTVideoModel> videos;

    public LTVideoListModel(List<LTVideoModel> list) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTVideoListModel copy$default(LTVideoListModel lTVideoListModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTVideoListModel.videos;
        }
        return lTVideoListModel.copy(list);
    }

    public final List<LTVideoModel> component1() {
        return this.videos;
    }

    public final LTVideoListModel copy(List<LTVideoModel> list) {
        C5964j.m2153e(list, "videos");
        return new LTVideoListModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTVideoListModel) && C5964j.m2157a(this.videos, ((LTVideoListModel) obj).videos);
    }

    public final List<LTVideoModel> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LTVideoListModel(videos="), this.videos, ')');
    }
}
