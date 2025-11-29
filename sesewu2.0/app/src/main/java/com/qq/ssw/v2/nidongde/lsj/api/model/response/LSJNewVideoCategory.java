package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJNewVideoCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJNewVideoCategory */
/* loaded from: classes.dex */
public final class LSJNewVideoCategory {
    private final String recommendDate;
    private final List<LSJVideo> videos;

    public LSJNewVideoCategory(String str, List<LSJVideo> list) {
        C5964j.m2153e(str, "recommendDate");
        C5964j.m2153e(list, "videos");
        this.recommendDate = str;
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJNewVideoCategory copy$default(LSJNewVideoCategory lSJNewVideoCategory, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJNewVideoCategory.recommendDate;
        }
        if ((i & 2) != 0) {
            list = lSJNewVideoCategory.videos;
        }
        return lSJNewVideoCategory.copy(str, list);
    }

    public final String component1() {
        return this.recommendDate;
    }

    public final List<LSJVideo> component2() {
        return this.videos;
    }

    public final LSJNewVideoCategory copy(String str, List<LSJVideo> list) {
        C5964j.m2153e(str, "recommendDate");
        C5964j.m2153e(list, "videos");
        return new LSJNewVideoCategory(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJNewVideoCategory)) {
            return false;
        }
        LSJNewVideoCategory lSJNewVideoCategory = (LSJNewVideoCategory) obj;
        return C5964j.m2157a(this.recommendDate, lSJNewVideoCategory.recommendDate) && C5964j.m2157a(this.videos, lSJNewVideoCategory.videos);
    }

    public final String getRecommendDate() {
        return this.recommendDate;
    }

    public final List<LSJVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode() + (this.recommendDate.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJNewVideoCategory(recommendDate=");
        T.append(this.recommendDate);
        T.append(", videos=");
        return outline.m3651O(T, this.videos, ')');
    }
}
