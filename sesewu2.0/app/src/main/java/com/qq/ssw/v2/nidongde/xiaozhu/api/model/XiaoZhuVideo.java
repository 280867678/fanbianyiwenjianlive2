package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import tencent.p127dc.C1558u0;
import tencent.p315jc.Base64ImgUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo */
/* loaded from: classes.dex */
public final class XiaoZhuVideo {
    private final List<XiaoZhuImg> encodingThumbnails;
    private final String grade;

    /* renamed from: id */
    private final int f3055id;
    private final List<XiaoZhuTag> tags;
    private final String thumbnailPath;
    private final String title;
    private final String uploadedPath;

    public XiaoZhuVideo(int i, String str, String str2, String str3, String str4, List<XiaoZhuTag> list, List<XiaoZhuImg> list2) {
        outline.m3608p0(str, "thumbnailPath", str2, "title", str3, "grade", str4, "uploadedPath");
        this.f3055id = i;
        this.thumbnailPath = str;
        this.title = str2;
        this.grade = str3;
        this.uploadedPath = str4;
        this.tags = list;
        this.encodingThumbnails = list2;
    }

    public static /* synthetic */ XiaoZhuVideo copy$default(XiaoZhuVideo xiaoZhuVideo, int i, String str, String str2, String str3, String str4, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiaoZhuVideo.f3055id;
        }
        if ((i2 & 2) != 0) {
            str = xiaoZhuVideo.thumbnailPath;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = xiaoZhuVideo.title;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = xiaoZhuVideo.grade;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = xiaoZhuVideo.uploadedPath;
        }
        String str8 = str4;
        List<XiaoZhuTag> list3 = list;
        if ((i2 & 32) != 0) {
            list3 = xiaoZhuVideo.tags;
        }
        List list4 = list3;
        List<XiaoZhuImg> list5 = list2;
        if ((i2 & 64) != 0) {
            list5 = xiaoZhuVideo.encodingThumbnails;
        }
        return xiaoZhuVideo.copy(i, str5, str6, str7, str8, list4, list5);
    }

    public final int component1() {
        return this.f3055id;
    }

    public final String component2() {
        return this.thumbnailPath;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.grade;
    }

    public final String component5() {
        return this.uploadedPath;
    }

    public final List<XiaoZhuTag> component6() {
        return this.tags;
    }

    public final List<XiaoZhuImg> component7() {
        return this.encodingThumbnails;
    }

    public final XiaoZhuVideo copy(int i, String str, String str2, String str3, String str4, List<XiaoZhuTag> list, List<XiaoZhuImg> list2) {
        C5964j.m2153e(str, "thumbnailPath");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "grade");
        C5964j.m2153e(str4, "uploadedPath");
        return new XiaoZhuVideo(i, str, str2, str3, str4, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuVideo)) {
            return false;
        }
        XiaoZhuVideo xiaoZhuVideo = (XiaoZhuVideo) obj;
        return this.f3055id == xiaoZhuVideo.f3055id && C5964j.m2157a(this.thumbnailPath, xiaoZhuVideo.thumbnailPath) && C5964j.m2157a(this.title, xiaoZhuVideo.title) && C5964j.m2157a(this.grade, xiaoZhuVideo.grade) && C5964j.m2157a(this.uploadedPath, xiaoZhuVideo.uploadedPath) && C5964j.m2157a(this.tags, xiaoZhuVideo.tags) && C5964j.m2157a(this.encodingThumbnails, xiaoZhuVideo.encodingThumbnails);
    }

    public final List<XiaoZhuImg> getEncodingThumbnails() {
        return this.encodingThumbnails;
    }

    public final String getGrade() {
        return this.grade;
    }

    public final int getId() {
        return this.f3055id;
    }

    public final String getImgUrl_3_4() {
        String substring;
        List<XiaoZhuImg> list = this.encodingThumbnails;
        if (list == null) {
            return "";
        }
        if (!list.isEmpty()) {
            try {
                substring = this.encodingThumbnails.get(0).getData_url().substring(0, this.encodingThumbnails.get(0).getData_url().length() - 4);
                C5964j.m2154d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                try {
                    String a = Base64ImgUtil.m7723a(C1558u0.f7742d + substring + "_3_4");
                    C5964j.m2154d(a, "pack(\n                  … \"_3_4\"\n                )");
                    return a;
                } catch (Exception unused) {
                    return substring;
                }
            } catch (Exception unused2) {
                return "";
            }
        }
        return substring;
    }

    public final String getImgUrl_4_3() {
        String substring;
        List<XiaoZhuImg> list = this.encodingThumbnails;
        if (list == null) {
            return "";
        }
        if (!list.isEmpty()) {
            try {
                substring = this.encodingThumbnails.get(0).getData_url().substring(0, this.encodingThumbnails.get(0).getData_url().length() - 4);
                C5964j.m2154d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                try {
                    String a = Base64ImgUtil.m7723a(C1558u0.f7742d + substring + "_4_3");
                    C5964j.m2154d(a, "pack(\n                  … \"_4_3\"\n                )");
                    return a;
                } catch (Exception unused) {
                    return substring;
                }
            } catch (Exception unused2) {
                return "";
            }
        }
        return substring;
    }

    public final List<XiaoZhuTag> getTags() {
        return this.tags;
    }

    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUploadedPath() {
        return this.uploadedPath;
    }

    public int hashCode() {
        int S = outline.m3647S(this.uploadedPath, outline.m3647S(this.grade, outline.m3647S(this.title, outline.m3647S(this.thumbnailPath, Integer.hashCode(this.f3055id) * 31, 31), 31), 31), 31);
        List<XiaoZhuTag> list = this.tags;
        int i = 0;
        int hashCode = (S + (list == null ? 0 : list.hashCode())) * 31;
        List<XiaoZhuImg> list2 = this.encodingThumbnails;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoZhuVideo(id=");
        T.append(this.f3055id);
        T.append(", thumbnailPath=");
        T.append(this.thumbnailPath);
        T.append(", title=");
        T.append(this.title);
        T.append(", grade=");
        T.append(this.grade);
        T.append(", uploadedPath=");
        T.append(this.uploadedPath);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", encodingThumbnails=");
        return outline.m3651O(T, this.encodingThumbnails, ')');
    }
}
