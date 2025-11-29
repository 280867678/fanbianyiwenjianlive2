package com.hex.wanshiwu.v2.nidongde.shanque.api.model;

import com.hex.wanshiwu.v2.nidongde.shanque.util.ShanQueDecrypt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoInfo */
/* loaded from: classes2.dex */
public final class ShanQueVideoInfo {
    @NotNull
    public final String href;
    @NotNull
    public final String is_ad;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    @NotNull
    public final ShanQueUserInfo userinfo;
    @NotNull
    public final String views;

    public ShanQueVideoInfo(@NotNull String title, @NotNull String thumb, @NotNull String href, @NotNull String views, @NotNull String is_ad, @NotNull ShanQueUserInfo userinfo) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(href, "href");
        Intrinsics.m3923c(views, "views");
        Intrinsics.m3923c(is_ad, "is_ad");
        Intrinsics.m3923c(userinfo, "userinfo");
        this.title = title;
        this.thumb = thumb;
        this.href = href;
        this.views = views;
        this.is_ad = is_ad;
        this.userinfo = userinfo;
    }

    public static /* synthetic */ ShanQueVideoInfo copy$default(ShanQueVideoInfo shanQueVideoInfo, String str, String str2, String str3, String str4, String str5, ShanQueUserInfo shanQueUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shanQueVideoInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = shanQueVideoInfo.thumb;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = shanQueVideoInfo.href;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = shanQueVideoInfo.views;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = shanQueVideoInfo.is_ad;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            shanQueUserInfo = shanQueVideoInfo.userinfo;
        }
        return shanQueVideoInfo.copy(str, str6, str7, str8, str9, shanQueUserInfo);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.thumb;
    }

    @NotNull
    public final String component3() {
        return this.href;
    }

    @NotNull
    public final String component4() {
        return this.views;
    }

    @NotNull
    public final String component5() {
        return this.is_ad;
    }

    @NotNull
    public final ShanQueUserInfo component6() {
        return this.userinfo;
    }

    @NotNull
    public final ShanQueVideoInfo copy(@NotNull String title, @NotNull String thumb, @NotNull String href, @NotNull String views, @NotNull String is_ad, @NotNull ShanQueUserInfo userinfo) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(href, "href");
        Intrinsics.m3923c(views, "views");
        Intrinsics.m3923c(is_ad, "is_ad");
        Intrinsics.m3923c(userinfo, "userinfo");
        return new ShanQueVideoInfo(title, thumb, href, views, is_ad, userinfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShanQueVideoInfo)) {
            return false;
        }
        ShanQueVideoInfo shanQueVideoInfo = (ShanQueVideoInfo) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) shanQueVideoInfo.title) && Intrinsics.m3933a((Object) this.thumb, (Object) shanQueVideoInfo.thumb) && Intrinsics.m3933a((Object) this.href, (Object) shanQueVideoInfo.href) && Intrinsics.m3933a((Object) this.views, (Object) shanQueVideoInfo.views) && Intrinsics.m3933a((Object) this.is_ad, (Object) shanQueVideoInfo.is_ad) && Intrinsics.m3933a(this.userinfo, shanQueVideoInfo.userinfo);
    }

    @NotNull
    public final String getHref() {
        return this.href;
    }

    @NotNull
    public final String getPlayUrl() {
        String a = ShanQueDecrypt.m11200a(this.href);
        Intrinsics.m3926b(a, "decryptUrl(href)");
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

    @NotNull
    public final ShanQueUserInfo getUserinfo() {
        return this.userinfo;
    }

    @NotNull
    public final String getViews() {
        return this.views;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.thumb.hashCode()) * 31) + this.href.hashCode()) * 31) + this.views.hashCode()) * 31) + this.is_ad.hashCode()) * 31) + this.userinfo.hashCode();
    }

    @NotNull
    public final String is_ad() {
        return this.is_ad;
    }

    @NotNull
    public String toString() {
        return "ShanQueVideoInfo(title=" + this.title + ", thumb=" + this.thumb + ", href=" + this.href + ", views=" + this.views + ", is_ad=" + this.is_ad + ", userinfo=" + this.userinfo + ')';
    }
}
