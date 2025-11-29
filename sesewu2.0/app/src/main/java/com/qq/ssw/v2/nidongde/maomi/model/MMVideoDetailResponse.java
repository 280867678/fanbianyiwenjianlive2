package com.qq.ssw.v2.nidongde.maomi.model;

import java.util.List;
import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMVideoDetailResponse */
/* loaded from: classes.dex */
public final class MMVideoDetailResponse {

    /* renamed from: id */
    private final int f2876id;
    private final List<MMLabel> label;
    private final String name;
    private final List<MMVideoUrl> videos;

    public MMVideoDetailResponse(int i, String str, List<MMVideoUrl> list, List<MMLabel> list2) {
        C5964j.m2153e(str, "name");
        this.f2876id = i;
        this.name = str;
        this.videos = list;
        this.label = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MMVideoDetailResponse copy$default(MMVideoDetailResponse mMVideoDetailResponse, int i, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mMVideoDetailResponse.f2876id;
        }
        if ((i2 & 2) != 0) {
            str = mMVideoDetailResponse.name;
        }
        if ((i2 & 4) != 0) {
            list = mMVideoDetailResponse.videos;
        }
        if ((i2 & 8) != 0) {
            list2 = mMVideoDetailResponse.label;
        }
        return mMVideoDetailResponse.copy(i, str, list, list2);
    }

    public final int component1() {
        return this.f2876id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<MMVideoUrl> component3() {
        return this.videos;
    }

    public final List<MMLabel> component4() {
        return this.label;
    }

    public final MMVideoDetailResponse copy(int i, String str, List<MMVideoUrl> list, List<MMLabel> list2) {
        C5964j.m2153e(str, "name");
        return new MMVideoDetailResponse(i, str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMVideoDetailResponse)) {
            return false;
        }
        MMVideoDetailResponse mMVideoDetailResponse = (MMVideoDetailResponse) obj;
        return this.f2876id == mMVideoDetailResponse.f2876id && C5964j.m2157a(this.name, mMVideoDetailResponse.name) && C5964j.m2157a(this.videos, mMVideoDetailResponse.videos) && C5964j.m2157a(this.label, mMVideoDetailResponse.label);
    }

    public final int getId() {
        return this.f2876id;
    }

    public final String getKw() {
        List<MMLabel> list = this.label;
        if (list != null && !list.isEmpty()) {
            return this.label.get(0).getName();
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final List<MMLabel> getLabel() {
        return this.label;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        List<MMVideoUrl> list = this.videos;
        return (list == null || list.isEmpty()) ? "" : this.videos.get(0).getFile();
    }

    public final List<MMVideoUrl> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int S = outline.m3647S(this.name, Integer.hashCode(this.f2876id) * 31, 31);
        List<MMVideoUrl> list = this.videos;
        int i = 0;
        int hashCode = (S + (list == null ? 0 : list.hashCode())) * 31;
        List<MMLabel> list2 = this.label;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MMVideoDetailResponse(id=");
        T.append(this.f2876id);
        T.append(", name=");
        T.append(this.name);
        T.append(", videos=");
        T.append(this.videos);
        T.append(", label=");
        return outline.m3651O(T, this.label, ')');
    }
}
