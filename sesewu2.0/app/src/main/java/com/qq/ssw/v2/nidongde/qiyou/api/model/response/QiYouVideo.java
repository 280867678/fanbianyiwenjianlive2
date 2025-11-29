package com.qq.ssw.v2.nidongde.qiyou.api.model.response;

import tencent.p049at.C0969e;
import tencent.p127dc.C1520c0;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiYouVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo */
/* loaded from: classes.dex */
public final class QiYouVideo {
    private final String durationStr;

    /* renamed from: id */
    private final int f2919id;
    private final int isfree;
    private final String playUrl;
    private final String thumbImg;
    private final String title;
    private final String type;

    public QiYouVideo(int i, String str, String str2, String str3, String str4, String str5, int i2) {
        C5964j.m2153e(str, "type");
        C5964j.m2153e(str2, "playUrl");
        C5964j.m2153e(str3, "thumbImg");
        C5964j.m2153e(str4, "durationStr");
        C5964j.m2153e(str5, "title");
        this.f2919id = i;
        this.type = str;
        this.playUrl = str2;
        this.thumbImg = str3;
        this.durationStr = str4;
        this.title = str5;
        this.isfree = i2;
    }

    public static /* synthetic */ QiYouVideo copy$default(QiYouVideo qiYouVideo, int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = qiYouVideo.f2919id;
        }
        if ((i3 & 2) != 0) {
            str = qiYouVideo.type;
        }
        String str6 = str;
        if ((i3 & 4) != 0) {
            str2 = qiYouVideo.playUrl;
        }
        String str7 = str2;
        if ((i3 & 8) != 0) {
            str3 = qiYouVideo.thumbImg;
        }
        String str8 = str3;
        if ((i3 & 16) != 0) {
            str4 = qiYouVideo.durationStr;
        }
        String str9 = str4;
        if ((i3 & 32) != 0) {
            str5 = qiYouVideo.title;
        }
        String str10 = str5;
        if ((i3 & 64) != 0) {
            i2 = qiYouVideo.isfree;
        }
        return qiYouVideo.copy(i, str6, str7, str8, str9, str10, i2);
    }

    public final int component1() {
        return this.f2919id;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.playUrl;
    }

    public final String component4() {
        return this.thumbImg;
    }

    public final String component5() {
        return this.durationStr;
    }

    public final String component6() {
        return this.title;
    }

    public final int component7() {
        return this.isfree;
    }

    public final QiYouVideo copy(int i, String str, String str2, String str3, String str4, String str5, int i2) {
        C5964j.m2153e(str, "type");
        C5964j.m2153e(str2, "playUrl");
        C5964j.m2153e(str3, "thumbImg");
        C5964j.m2153e(str4, "durationStr");
        C5964j.m2153e(str5, "title");
        return new QiYouVideo(i, str, str2, str3, str4, str5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiYouVideo)) {
            return false;
        }
        QiYouVideo qiYouVideo = (QiYouVideo) obj;
        return this.f2919id == qiYouVideo.f2919id && C5964j.m2157a(this.type, qiYouVideo.type) && C5964j.m2157a(this.playUrl, qiYouVideo.playUrl) && C5964j.m2157a(this.thumbImg, qiYouVideo.thumbImg) && C5964j.m2157a(this.durationStr, qiYouVideo.durationStr) && C5964j.m2157a(this.title, qiYouVideo.title) && this.isfree == qiYouVideo.isfree;
    }

    public final boolean getCanPlay() {
        return this.isfree != 0;
    }

    public final String getDurationStr() {
        return this.durationStr;
    }

    public final int getId() {
        return this.f2919id;
    }

    public final String getImgUrl() {
        String str = C1520c0.f7538e;
        String str2 = this.thumbImg;
        String substring = str2.substring(C0969e.m9844h(str2, "/", 10, false, 4));
        C5964j.m2154d(substring, "this as java.lang.String).substring(startIndex)");
        return C5964j.m2149i(str, substring);
    }

    public final int getIsfree() {
        return this.isfree;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getThumbImg() {
        return this.thumbImg;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.isfree) + outline.m3647S(this.title, outline.m3647S(this.durationStr, outline.m3647S(this.thumbImg, outline.m3647S(this.playUrl, outline.m3647S(this.type, Integer.hashCode(this.f2919id) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiYouVideo(id=");
        T.append(this.f2919id);
        T.append(", type=");
        T.append(this.type);
        T.append(", playUrl=");
        T.append(this.playUrl);
        T.append(", thumbImg=");
        T.append(this.thumbImg);
        T.append(", durationStr=");
        T.append(this.durationStr);
        T.append(", title=");
        T.append(this.title);
        T.append(", isfree=");
        return outline.m3658H(T, this.isfree, ')');
    }
}
