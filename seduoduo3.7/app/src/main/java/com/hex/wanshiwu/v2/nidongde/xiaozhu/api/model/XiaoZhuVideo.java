package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.base64.Base64ImgUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuVideo */
/* loaded from: classes2.dex */
public final class XiaoZhuVideo {
    @Nullable
    public final List<XiaoZhuImg> encodingThumbnails;
    @NotNull
    public final String grade;

    /* renamed from: id */
    public final int f31842id;
    @NotNull
    public final List<XiaoZhuTag> tags;
    @NotNull
    public final String thumbnailPath;
    @NotNull
    public final String title;
    @NotNull
    public final String uploadedPath;

    public XiaoZhuVideo(int i, @NotNull String thumbnailPath, @NotNull String title, @NotNull String grade, @NotNull String uploadedPath, @NotNull List<XiaoZhuTag> tags, @Nullable List<XiaoZhuImg> list) {
        Intrinsics.m3923c(thumbnailPath, "thumbnailPath");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(grade, "grade");
        Intrinsics.m3923c(uploadedPath, "uploadedPath");
        Intrinsics.m3923c(tags, "tags");
        this.f31842id = i;
        this.thumbnailPath = thumbnailPath;
        this.title = title;
        this.grade = grade;
        this.uploadedPath = uploadedPath;
        this.tags = tags;
        this.encodingThumbnails = list;
    }

    public static /* synthetic */ XiaoZhuVideo copy$default(XiaoZhuVideo xiaoZhuVideo, int i, String str, String str2, String str3, String str4, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiaoZhuVideo.f31842id;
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
        return this.f31842id;
    }

    @NotNull
    public final String component2() {
        return this.thumbnailPath;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.grade;
    }

    @NotNull
    public final String component5() {
        return this.uploadedPath;
    }

    @NotNull
    public final List<XiaoZhuTag> component6() {
        return this.tags;
    }

    @Nullable
    public final List<XiaoZhuImg> component7() {
        return this.encodingThumbnails;
    }

    @NotNull
    public final XiaoZhuVideo copy(int i, @NotNull String thumbnailPath, @NotNull String title, @NotNull String grade, @NotNull String uploadedPath, @NotNull List<XiaoZhuTag> tags, @Nullable List<XiaoZhuImg> list) {
        Intrinsics.m3923c(thumbnailPath, "thumbnailPath");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(grade, "grade");
        Intrinsics.m3923c(uploadedPath, "uploadedPath");
        Intrinsics.m3923c(tags, "tags");
        return new XiaoZhuVideo(i, thumbnailPath, title, grade, uploadedPath, tags, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuVideo)) {
            return false;
        }
        XiaoZhuVideo xiaoZhuVideo = (XiaoZhuVideo) obj;
        return this.f31842id == xiaoZhuVideo.f31842id && Intrinsics.m3933a((Object) this.thumbnailPath, (Object) xiaoZhuVideo.thumbnailPath) && Intrinsics.m3933a((Object) this.title, (Object) xiaoZhuVideo.title) && Intrinsics.m3933a((Object) this.grade, (Object) xiaoZhuVideo.grade) && Intrinsics.m3933a((Object) this.uploadedPath, (Object) xiaoZhuVideo.uploadedPath) && Intrinsics.m3933a(this.tags, xiaoZhuVideo.tags) && Intrinsics.m3933a(this.encodingThumbnails, xiaoZhuVideo.encodingThumbnails);
    }

    @Nullable
    public final List<XiaoZhuImg> getEncodingThumbnails() {
        return this.encodingThumbnails;
    }

    @NotNull
    public final String getGrade() {
        return this.grade;
    }

    public final int getId() {
        return this.f31842id;
    }

    @NotNull
    public final String getImgUrl_3_4() {
        List<XiaoZhuImg> list = this.encodingThumbnails;
        if (list == null || list.isEmpty()) {
            return "";
        }
        try {
            String data_url = this.encodingThumbnails.get(0).getData_url();
            int length = this.encodingThumbnails.get(0).getData_url().length() - 4;
            if (data_url != null) {
                String substring = data_url.substring(0, length);
                Intrinsics.m3926b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                try {
                    String b = Base64ImgUtil.m14598b(AppConst.XiaoZhuConfig.f28949c + substring + "_3_4");
                    Intrinsics.m3926b(b, "pack(\n                    AppConst.XiaoZhuConfig.PIC_BASE_URL + tempUrl + \"_3_4\"\n                )");
                    return b;
                } catch (Exception unused) {
                    return substring;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        } catch (Exception unused2) {
            return "";
        }
    }

    @NotNull
    public final String getImgUrl_4_3() {
        List<XiaoZhuImg> list = this.encodingThumbnails;
        if (list == null || list.isEmpty()) {
            return "";
        }
        try {
            String data_url = this.encodingThumbnails.get(0).getData_url();
            int length = this.encodingThumbnails.get(0).getData_url().length() - 4;
            if (data_url != null) {
                String substring = data_url.substring(0, length);
                Intrinsics.m3926b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                try {
                    String b = Base64ImgUtil.m14598b(AppConst.XiaoZhuConfig.f28949c + substring + "_4_3");
                    Intrinsics.m3926b(b, "pack(\n                    AppConst.XiaoZhuConfig.PIC_BASE_URL + tempUrl + \"_4_3\"\n                )");
                    return b;
                } catch (Exception unused) {
                    return substring;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        } catch (Exception unused2) {
            return "";
        }
    }

    @NotNull
    public final List<XiaoZhuTag> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUploadedPath() {
        return this.uploadedPath;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31842id).hashCode();
        int hashCode2 = ((((((((((hashCode * 31) + this.thumbnailPath.hashCode()) * 31) + this.title.hashCode()) * 31) + this.grade.hashCode()) * 31) + this.uploadedPath.hashCode()) * 31) + this.tags.hashCode()) * 31;
        List<XiaoZhuImg> list = this.encodingThumbnails;
        return hashCode2 + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "XiaoZhuVideo(id=" + this.f31842id + ", thumbnailPath=" + this.thumbnailPath + ", title=" + this.title + ", grade=" + this.grade + ", uploadedPath=" + this.uploadedPath + ", tags=" + this.tags + ", encodingThumbnails=" + this.encodingThumbnails + ')';
    }
}
