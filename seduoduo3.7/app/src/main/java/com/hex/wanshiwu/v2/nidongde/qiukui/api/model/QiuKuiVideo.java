package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo */
/* loaded from: classes2.dex */
public final class QiuKuiVideo {
    @Nullable
    public final QiuKuiVideoImg coverbase64;

    /* renamed from: id */
    public final int f31093id;
    @Nullable
    public final QiuKuiVideoImg imgbase64;
    public final int is_ad;
    @NotNull
    public final String title;

    public QiuKuiVideo(int i, @NotNull String title, int i2, @Nullable QiuKuiVideoImg qiuKuiVideoImg, @Nullable QiuKuiVideoImg qiuKuiVideoImg2) {
        Intrinsics.m3923c(title, "title");
        this.f31093id = i;
        this.title = title;
        this.is_ad = i2;
        this.coverbase64 = qiuKuiVideoImg;
        this.imgbase64 = qiuKuiVideoImg2;
    }

    public static /* synthetic */ QiuKuiVideo copy$default(QiuKuiVideo qiuKuiVideo, int i, String str, int i2, QiuKuiVideoImg qiuKuiVideoImg, QiuKuiVideoImg qiuKuiVideoImg2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = qiuKuiVideo.f31093id;
        }
        if ((i3 & 2) != 0) {
            str = qiuKuiVideo.title;
        }
        String str2 = str;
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
        return qiuKuiVideo.copy(i, str2, i4, qiuKuiVideoImg3, qiuKuiVideoImg2);
    }

    public final int component1() {
        return this.f31093id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.is_ad;
    }

    @Nullable
    public final QiuKuiVideoImg component4() {
        return this.coverbase64;
    }

    @Nullable
    public final QiuKuiVideoImg component5() {
        return this.imgbase64;
    }

    @NotNull
    public final QiuKuiVideo copy(int i, @NotNull String title, int i2, @Nullable QiuKuiVideoImg qiuKuiVideoImg, @Nullable QiuKuiVideoImg qiuKuiVideoImg2) {
        Intrinsics.m3923c(title, "title");
        return new QiuKuiVideo(i, title, i2, qiuKuiVideoImg, qiuKuiVideoImg2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiVideo)) {
            return false;
        }
        QiuKuiVideo qiuKuiVideo = (QiuKuiVideo) obj;
        return this.f31093id == qiuKuiVideo.f31093id && Intrinsics.m3933a((Object) this.title, (Object) qiuKuiVideo.title) && this.is_ad == qiuKuiVideo.is_ad && Intrinsics.m3933a(this.coverbase64, qiuKuiVideo.coverbase64) && Intrinsics.m3933a(this.imgbase64, qiuKuiVideo.imgbase64);
    }

    @Nullable
    public final QiuKuiVideoImg getCoverbase64() {
        return this.coverbase64;
    }

    public final int getId() {
        return this.f31093id;
    }

    @NotNull
    public final String getImg() {
        QiuKuiVideoImg qiuKuiVideoImg = this.coverbase64;
        if (qiuKuiVideoImg != null) {
            return qiuKuiVideoImg.getUrl();
        }
        QiuKuiVideoImg qiuKuiVideoImg2 = this.imgbase64;
        return qiuKuiVideoImg2 == null ? "" : qiuKuiVideoImg2.getUrl();
    }

    @Nullable
    public final QiuKuiVideoImg getImgbase64() {
        return this.imgbase64;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31093id).hashCode();
        hashCode2 = Integer.valueOf(this.is_ad).hashCode();
        int hashCode3 = ((((hashCode * 31) + this.title.hashCode()) * 31) + hashCode2) * 31;
        QiuKuiVideoImg qiuKuiVideoImg = this.coverbase64;
        int i = 0;
        int hashCode4 = (hashCode3 + (qiuKuiVideoImg == null ? 0 : qiuKuiVideoImg.hashCode())) * 31;
        QiuKuiVideoImg qiuKuiVideoImg2 = this.imgbase64;
        if (qiuKuiVideoImg2 != null) {
            i = qiuKuiVideoImg2.hashCode();
        }
        return hashCode4 + i;
    }

    public final int is_ad() {
        return this.is_ad;
    }

    @NotNull
    public String toString() {
        return "QiuKuiVideo(id=" + this.f31093id + ", title=" + this.title + ", is_ad=" + this.is_ad + ", coverbase64=" + this.coverbase64 + ", imgbase64=" + this.imgbase64 + ')';
    }

    public /* synthetic */ QiuKuiVideo(int i, String str, int i2, QiuKuiVideoImg qiuKuiVideoImg, QiuKuiVideoImg qiuKuiVideoImg2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i3 & 4) != 0 ? 0 : i2, qiuKuiVideoImg, qiuKuiVideoImg2);
    }
}
