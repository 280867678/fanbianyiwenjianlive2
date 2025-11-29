package com.hex.wanshiwu.v2.nidongde.lailiao.api.model;

import com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoDecryptPlayUrlUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoVideo */
/* loaded from: classes2.dex */
public final class LaiLiaoVideo {
    @Nullable
    public final String classname;
    @NotNull
    public final String href;
    @NotNull

    /* renamed from: id */
    public final String f30363id;
    @NotNull
    public final String is_ad;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    public int videoPage;

    public LaiLiaoVideo(int i, @NotNull String id, @NotNull String title, @NotNull String thumb, @NotNull String href, @Nullable String str, @NotNull String is_ad) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(href, "href");
        Intrinsics.m3923c(is_ad, "is_ad");
        this.videoPage = i;
        this.f30363id = id;
        this.title = title;
        this.thumb = thumb;
        this.href = href;
        this.classname = str;
        this.is_ad = is_ad;
    }

    public static /* synthetic */ LaiLiaoVideo copy$default(LaiLiaoVideo laiLiaoVideo, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = laiLiaoVideo.videoPage;
        }
        if ((i2 & 2) != 0) {
            str = laiLiaoVideo.f30363id;
        }
        String str7 = str;
        if ((i2 & 4) != 0) {
            str2 = laiLiaoVideo.title;
        }
        String str8 = str2;
        if ((i2 & 8) != 0) {
            str3 = laiLiaoVideo.thumb;
        }
        String str9 = str3;
        if ((i2 & 16) != 0) {
            str4 = laiLiaoVideo.href;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            str5 = laiLiaoVideo.classname;
        }
        String str11 = str5;
        if ((i2 & 64) != 0) {
            str6 = laiLiaoVideo.is_ad;
        }
        return laiLiaoVideo.copy(i, str7, str8, str9, str10, str11, str6);
    }

    public final int component1() {
        return this.videoPage;
    }

    @NotNull
    public final String component2() {
        return this.f30363id;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.thumb;
    }

    @NotNull
    public final String component5() {
        return this.href;
    }

    @Nullable
    public final String component6() {
        return this.classname;
    }

    @NotNull
    public final String component7() {
        return this.is_ad;
    }

    @NotNull
    public final LaiLiaoVideo copy(int i, @NotNull String id, @NotNull String title, @NotNull String thumb, @NotNull String href, @Nullable String str, @NotNull String is_ad) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(href, "href");
        Intrinsics.m3923c(is_ad, "is_ad");
        return new LaiLiaoVideo(i, id, title, thumb, href, str, is_ad);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaiLiaoVideo)) {
            return false;
        }
        LaiLiaoVideo laiLiaoVideo = (LaiLiaoVideo) obj;
        return this.videoPage == laiLiaoVideo.videoPage && Intrinsics.m3933a((Object) this.f30363id, (Object) laiLiaoVideo.f30363id) && Intrinsics.m3933a((Object) this.title, (Object) laiLiaoVideo.title) && Intrinsics.m3933a((Object) this.thumb, (Object) laiLiaoVideo.thumb) && Intrinsics.m3933a((Object) this.href, (Object) laiLiaoVideo.href) && Intrinsics.m3933a((Object) this.classname, (Object) laiLiaoVideo.classname) && Intrinsics.m3933a((Object) this.is_ad, (Object) laiLiaoVideo.is_ad);
    }

    @Nullable
    public final String getClassname() {
        return this.classname;
    }

    @NotNull
    public final String getHref() {
        return this.href;
    }

    @NotNull
    public final String getId() {
        return this.f30363id;
    }

    @NotNull
    public final String getPlayUrl() {
        if (this.href.length() == 0) {
            return "";
        }
        String a = LaiLiaoDecryptPlayUrlUtil.m12674a(this.href);
        Intrinsics.m3926b(a, "decrypt(href)");
        return a;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.videoPage).hashCode();
        int hashCode2 = ((((((((hashCode * 31) + this.f30363id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.thumb.hashCode()) * 31) + this.href.hashCode()) * 31;
        String str = this.classname;
        return ((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.is_ad.hashCode();
    }

    @NotNull
    public final String is_ad() {
        return this.is_ad;
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    @NotNull
    public String toString() {
        return "LaiLiaoVideo(videoPage=" + this.videoPage + ", id=" + this.f30363id + ", title=" + this.title + ", thumb=" + this.thumb + ", href=" + this.href + ", classname=" + ((Object) this.classname) + ", is_ad=" + this.is_ad + ')';
    }

    public /* synthetic */ LaiLiaoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, str3, str4, str5, str6);
    }
}
