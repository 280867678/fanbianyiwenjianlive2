package com.qq.ssw.v2.nidongde.yaojing.api.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideo */
/* loaded from: classes.dex */
public final class YJVideo {
    private final String cover;
    private final String param;
    private final String title;

    public YJVideo(String str, String str2, String str3) {
        outline.m3612n0(str, "title", str2, "cover", str3, "param");
        this.title = str;
        this.cover = str2;
        this.param = str3;
    }

    public static /* synthetic */ YJVideo copy$default(YJVideo yJVideo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yJVideo.title;
        }
        if ((i & 2) != 0) {
            str2 = yJVideo.cover;
        }
        if ((i & 4) != 0) {
            str3 = yJVideo.param;
        }
        return yJVideo.copy(str, str2, str3);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.cover;
    }

    public final String component3() {
        return this.param;
    }

    public final YJVideo copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "cover");
        C5964j.m2153e(str3, "param");
        return new YJVideo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJVideo)) {
            return false;
        }
        YJVideo yJVideo = (YJVideo) obj;
        return C5964j.m2157a(this.title, yJVideo.title) && C5964j.m2157a(this.cover, yJVideo.cover) && C5964j.m2157a(this.param, yJVideo.param);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getParam() {
        return this.param;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.param.hashCode() + outline.m3647S(this.cover, this.title.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJVideo(title=");
        T.append(this.title);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", param=");
        return outline.m3654L(T, this.param, ')');
    }
}
