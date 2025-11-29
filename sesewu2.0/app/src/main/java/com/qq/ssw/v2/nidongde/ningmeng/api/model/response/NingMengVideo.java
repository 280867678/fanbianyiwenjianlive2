package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NingMengVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo */
/* loaded from: classes.dex */
public final class NingMengVideo {
    private final String cover;

    /* renamed from: id */
    private final String f2900id;
    private final int playSum;
    private final int timeLen;
    private final String title;

    public NingMengVideo(String str, String str2, String str3, int i, int i2) {
        C5964j.m2153e(str, "cover");
        C5964j.m2153e(str3, "title");
        this.cover = str;
        this.f2900id = str2;
        this.title = str3;
        this.timeLen = i;
        this.playSum = i2;
    }

    public static /* synthetic */ NingMengVideo copy$default(NingMengVideo ningMengVideo, String str, String str2, String str3, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = ningMengVideo.cover;
        }
        if ((i3 & 2) != 0) {
            str2 = ningMengVideo.f2900id;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            str3 = ningMengVideo.title;
        }
        String str5 = str3;
        if ((i3 & 8) != 0) {
            i = ningMengVideo.timeLen;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = ningMengVideo.playSum;
        }
        return ningMengVideo.copy(str, str4, str5, i4, i2);
    }

    public final String component1() {
        return this.cover;
    }

    public final String component2() {
        return this.f2900id;
    }

    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.timeLen;
    }

    public final int component5() {
        return this.playSum;
    }

    public final NingMengVideo copy(String str, String str2, String str3, int i, int i2) {
        C5964j.m2153e(str, "cover");
        C5964j.m2153e(str3, "title");
        return new NingMengVideo(str, str2, str3, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengVideo)) {
            return false;
        }
        NingMengVideo ningMengVideo = (NingMengVideo) obj;
        return C5964j.m2157a(this.cover, ningMengVideo.cover) && C5964j.m2157a(this.f2900id, ningMengVideo.f2900id) && C5964j.m2157a(this.title, ningMengVideo.title) && this.timeLen == ningMengVideo.timeLen && this.playSum == ningMengVideo.playSum;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getId() {
        return this.f2900id;
    }

    public final int getPlaySum() {
        return this.playSum;
    }

    public final int getTimeLen() {
        return this.timeLen;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = this.cover.hashCode() * 31;
        String str = this.f2900id;
        return Integer.hashCode(this.playSum) + outline.m3637b(this.timeLen, outline.m3647S(this.title, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NingMengVideo(cover=");
        T.append(this.cover);
        T.append(", id=");
        T.append((Object) this.f2900id);
        T.append(", title=");
        T.append(this.title);
        T.append(", timeLen=");
        T.append(this.timeLen);
        T.append(", playSum=");
        return outline.m3658H(T, this.playSum, ')');
    }
}
