package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideo */
/* loaded from: classes2.dex */
public final class BLVideo {
    @NotNull
    public final BLImage coverbase64;

    /* renamed from: id */
    public final int f29478id;
    @NotNull
    public final String image;
    public final boolean isAd;
    public final int status;
    @NotNull
    public final String tag;
    @NotNull
    public final String title;
    @NotNull
    public final String url;
    public final int views;
    public final int vip_only;

    public BLVideo(int i, @NotNull String title, @NotNull String url, @NotNull String image, @NotNull String tag, int i2, int i3, int i4, boolean z, @NotNull BLImage coverbase64) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(tag, "tag");
        Intrinsics.m3923c(coverbase64, "coverbase64");
        this.f29478id = i;
        this.title = title;
        this.url = url;
        this.image = image;
        this.tag = tag;
        this.views = i2;
        this.vip_only = i3;
        this.status = i4;
        this.isAd = z;
        this.coverbase64 = coverbase64;
    }

    public final int component1() {
        return this.f29478id;
    }

    @NotNull
    public final BLImage component10() {
        return this.coverbase64;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.url;
    }

    @NotNull
    public final String component4() {
        return this.image;
    }

    @NotNull
    public final String component5() {
        return this.tag;
    }

    public final int component6() {
        return this.views;
    }

    public final int component7() {
        return this.vip_only;
    }

    public final int component8() {
        return this.status;
    }

    public final boolean component9() {
        return this.isAd;
    }

    @NotNull
    public final BLVideo copy(int i, @NotNull String title, @NotNull String url, @NotNull String image, @NotNull String tag, int i2, int i3, int i4, boolean z, @NotNull BLImage coverbase64) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(tag, "tag");
        Intrinsics.m3923c(coverbase64, "coverbase64");
        return new BLVideo(i, title, url, image, tag, i2, i3, i4, z, coverbase64);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLVideo)) {
            return false;
        }
        BLVideo bLVideo = (BLVideo) obj;
        return this.f29478id == bLVideo.f29478id && Intrinsics.m3933a((Object) this.title, (Object) bLVideo.title) && Intrinsics.m3933a((Object) this.url, (Object) bLVideo.url) && Intrinsics.m3933a((Object) this.image, (Object) bLVideo.image) && Intrinsics.m3933a((Object) this.tag, (Object) bLVideo.tag) && this.views == bLVideo.views && this.vip_only == bLVideo.vip_only && this.status == bLVideo.status && this.isAd == bLVideo.isAd && Intrinsics.m3933a(this.coverbase64, bLVideo.coverbase64);
    }

    @NotNull
    public final BLImage getCoverbase64() {
        return this.coverbase64;
    }

    public final int getId() {
        return this.f29478id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getViews() {
        return this.views;
    }

    public final int getVip_only() {
        return this.vip_only;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.f29478id).hashCode();
        hashCode2 = Integer.valueOf(this.views).hashCode();
        hashCode3 = Integer.valueOf(this.vip_only).hashCode();
        hashCode4 = Integer.valueOf(this.status).hashCode();
        int hashCode5 = ((((((((((((((hashCode * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.image.hashCode()) * 31) + this.tag.hashCode()) * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31;
        boolean z = this.isAd;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((hashCode5 + i) * 31) + this.coverbase64.hashCode();
    }

    public final boolean isAd() {
        return this.isAd;
    }

    @NotNull
    public String toString() {
        return "BLVideo(id=" + this.f29478id + ", title=" + this.title + ", url=" + this.url + ", image=" + this.image + ", tag=" + this.tag + ", views=" + this.views + ", vip_only=" + this.vip_only + ", status=" + this.status + ", isAd=" + this.isAd + ", coverbase64=" + this.coverbase64 + ')';
    }

    public /* synthetic */ BLVideo(int i, String str, String str2, String str3, String str4, int i2, int i3, int i4, boolean z, BLImage bLImage, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, str4, i2, i3, i4, (i5 & 256) != 0 ? false : z, bLImage);
    }
}
