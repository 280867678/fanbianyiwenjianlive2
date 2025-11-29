package com.qq.ssw.v2.nidongde.riye.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideo */
/* loaded from: classes.dex */
public final class RiYeVideo {
    private final String cover;

    /* renamed from: id */
    private final int f2939id;
    private final String title;

    public RiYeVideo(int i, String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        this.f2939id = i;
        this.title = str;
        this.cover = str2;
    }

    public static /* synthetic */ RiYeVideo copy$default(RiYeVideo riYeVideo, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = riYeVideo.f2939id;
        }
        if ((i2 & 2) != 0) {
            str = riYeVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = riYeVideo.cover;
        }
        return riYeVideo.copy(i, str, str2);
    }

    public final int component1() {
        return this.f2939id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.cover;
    }

    public final RiYeVideo copy(int i, String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        return new RiYeVideo(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeVideo)) {
            return false;
        }
        RiYeVideo riYeVideo = (RiYeVideo) obj;
        return this.f2939id == riYeVideo.f2939id && C5964j.m2157a(this.title, riYeVideo.title) && C5964j.m2157a(this.cover, riYeVideo.cover);
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f2939id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.cover.hashCode() + outline.m3647S(this.title, Integer.hashCode(this.f2939id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("RiYeVideo(id=");
        T.append(this.f2939id);
        T.append(", title=");
        T.append(this.title);
        T.append(", cover=");
        return outline.m3654L(T, this.cover, ')');
    }
}
