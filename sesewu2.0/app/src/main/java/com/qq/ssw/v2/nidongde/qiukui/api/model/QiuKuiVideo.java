package com.qq.ssw.v2.nidongde.qiukui.api.model;

import java.util.List;
import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: QiuKuiVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo */
/* loaded from: classes.dex */
public final class QiuKuiVideo {
    private final QiuKuiVideoImg coverbase64;

    /* renamed from: id */
    private final int f2913id;
    private final QiuKuiVideoImg imgbase64;
    private final int is_ad;
    private final List<QiuKuiLabel> labls;
    private final String title;
    private final String videopath;

    public QiuKuiVideo(int i, String str, int i2, QiuKuiVideoImg qiuKuiVideoImg, QiuKuiVideoImg qiuKuiVideoImg2, String str2, List<QiuKuiLabel> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "videopath");
        this.f2913id = i;
        this.title = str;
        this.is_ad = i2;
        this.coverbase64 = qiuKuiVideoImg;
        this.imgbase64 = qiuKuiVideoImg2;
        this.videopath = str2;
        this.labls = list;
    }

    public static /* synthetic */ QiuKuiVideo copy$default(QiuKuiVideo qiuKuiVideo, int i, String str, int i2, QiuKuiVideoImg qiuKuiVideoImg, QiuKuiVideoImg qiuKuiVideoImg2, String str2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = qiuKuiVideo.f2913id;
        }
        if ((i3 & 2) != 0) {
            str = qiuKuiVideo.title;
        }
        String str3 = str;
        if ((i3 & 4) != 0) {
            i2 = qiuKuiVideo.is_ad;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            qiuKuiVideoImg = qiuKuiVideo.coverbase64;
        }
        QiuKuiVideoImg qiuKuiVideoImg3 = qiuKuiVideoImg;
        if ((i3 & 16) != 0) {
            qiuKuiVideoImg2 = qiuKuiVideo.imgbase64;
        }
        QiuKuiVideoImg qiuKuiVideoImg4 = qiuKuiVideoImg2;
        if ((i3 & 32) != 0) {
            str2 = qiuKuiVideo.videopath;
        }
        String str4 = str2;
        List<QiuKuiLabel> list2 = list;
        if ((i3 & 64) != 0) {
            list2 = qiuKuiVideo.labls;
        }
        return qiuKuiVideo.copy(i, str3, i4, qiuKuiVideoImg3, qiuKuiVideoImg4, str4, list2);
    }

    public final int component1() {
        return this.f2913id;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.is_ad;
    }

    public final QiuKuiVideoImg component4() {
        return this.coverbase64;
    }

    public final QiuKuiVideoImg component5() {
        return this.imgbase64;
    }

    public final String component6() {
        return this.videopath;
    }

    public final List<QiuKuiLabel> component7() {
        return this.labls;
    }

    public final QiuKuiVideo copy(int i, String str, int i2, QiuKuiVideoImg qiuKuiVideoImg, QiuKuiVideoImg qiuKuiVideoImg2, String str2, List<QiuKuiLabel> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "videopath");
        return new QiuKuiVideo(i, str, i2, qiuKuiVideoImg, qiuKuiVideoImg2, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiVideo)) {
            return false;
        }
        QiuKuiVideo qiuKuiVideo = (QiuKuiVideo) obj;
        return this.f2913id == qiuKuiVideo.f2913id && C5964j.m2157a(this.title, qiuKuiVideo.title) && this.is_ad == qiuKuiVideo.is_ad && C5964j.m2157a(this.coverbase64, qiuKuiVideo.coverbase64) && C5964j.m2157a(this.imgbase64, qiuKuiVideo.imgbase64) && C5964j.m2157a(this.videopath, qiuKuiVideo.videopath) && C5964j.m2157a(this.labls, qiuKuiVideo.labls);
    }

    public final QiuKuiVideoImg getCoverbase64() {
        return this.coverbase64;
    }

    public final int getId() {
        return this.f2913id;
    }

    public final String getImg() {
        QiuKuiVideoImg qiuKuiVideoImg = this.coverbase64;
        if (qiuKuiVideoImg != null) {
            return qiuKuiVideoImg.getUrl();
        }
        QiuKuiVideoImg qiuKuiVideoImg2 = this.imgbase64;
        return qiuKuiVideoImg2 == null ? "" : qiuKuiVideoImg2.getUrl();
    }

    public final QiuKuiVideoImg getImgbase64() {
        return this.imgbase64;
    }

    public final String getKw() {
        List<QiuKuiLabel> list = this.labls;
        if (list != null && !list.isEmpty()) {
            return this.labls.get(0).getName();
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final List<QiuKuiLabel> getLabls() {
        return this.labls;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideopath() {
        return this.videopath;
    }

    public int hashCode() {
        int b = outline.m3637b(this.is_ad, outline.m3647S(this.title, Integer.hashCode(this.f2913id) * 31, 31), 31);
        QiuKuiVideoImg qiuKuiVideoImg = this.coverbase64;
        int i = 0;
        int hashCode = (b + (qiuKuiVideoImg == null ? 0 : qiuKuiVideoImg.hashCode())) * 31;
        QiuKuiVideoImg qiuKuiVideoImg2 = this.imgbase64;
        int S = outline.m3647S(this.videopath, (hashCode + (qiuKuiVideoImg2 == null ? 0 : qiuKuiVideoImg2.hashCode())) * 31, 31);
        List<QiuKuiLabel> list = this.labls;
        if (list != null) {
            i = list.hashCode();
        }
        return S + i;
    }

    public final int is_ad() {
        return this.is_ad;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiuKuiVideo(id=");
        T.append(this.f2913id);
        T.append(", title=");
        T.append(this.title);
        T.append(", is_ad=");
        T.append(this.is_ad);
        T.append(", coverbase64=");
        T.append(this.coverbase64);
        T.append(", imgbase64=");
        T.append(this.imgbase64);
        T.append(", videopath=");
        T.append(this.videopath);
        T.append(", labls=");
        return outline.m3651O(T, this.labls, ')');
    }

    public /* synthetic */ QiuKuiVideo(int i, String str, int i2, QiuKuiVideoImg qiuKuiVideoImg, QiuKuiVideoImg qiuKuiVideoImg2, String str2, List list, int i3, DefaultConstructorMarker fVar) {
        this(i, str, (i3 & 4) != 0 ? 0 : i2, qiuKuiVideoImg, qiuKuiVideoImg2, str2, list);
    }
}
