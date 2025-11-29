package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideo */
/* loaded from: classes2.dex */
public final class NingMengVideo {
    @NotNull
    public final String cover;
    @Nullable

    /* renamed from: id */
    public final String f31056id;
    public final int playSum;
    public final int timeLen;
    @NotNull
    public final String title;

    public NingMengVideo(@NotNull String cover, @Nullable String str, @NotNull String title, int i, int i2) {
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(title, "title");
        this.cover = cover;
        this.f31056id = str;
        this.title = title;
        this.timeLen = i;
        this.playSum = i2;
    }

    public static /* synthetic */ NingMengVideo copy$default(NingMengVideo ningMengVideo, String str, String str2, String str3, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = ningMengVideo.cover;
        }
        if ((i3 & 2) != 0) {
            str2 = ningMengVideo.f31056id;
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

    @NotNull
    public final String component1() {
        return this.cover;
    }

    @Nullable
    public final String component2() {
        return this.f31056id;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.timeLen;
    }

    public final int component5() {
        return this.playSum;
    }

    @NotNull
    public final NingMengVideo copy(@NotNull String cover, @Nullable String str, @NotNull String title, int i, int i2) {
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(title, "title");
        return new NingMengVideo(cover, str, title, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengVideo)) {
            return false;
        }
        NingMengVideo ningMengVideo = (NingMengVideo) obj;
        return Intrinsics.m3933a((Object) this.cover, (Object) ningMengVideo.cover) && Intrinsics.m3933a((Object) this.f31056id, (Object) ningMengVideo.f31056id) && Intrinsics.m3933a((Object) this.title, (Object) ningMengVideo.title) && this.timeLen == ningMengVideo.timeLen && this.playSum == ningMengVideo.playSum;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @Nullable
    public final String getId() {
        return this.f31056id;
    }

    public final int getPlaySum() {
        return this.playSum;
    }

    public final int getTimeLen() {
        return this.timeLen;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.cover.hashCode() * 31;
        String str = this.f31056id;
        int hashCode4 = str == null ? 0 : str.hashCode();
        hashCode = Integer.valueOf(this.timeLen).hashCode();
        hashCode2 = Integer.valueOf(this.playSum).hashCode();
        return ((((((hashCode3 + hashCode4) * 31) + this.title.hashCode()) * 31) + hashCode) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "NingMengVideo(cover=" + this.cover + ", id=" + ((Object) this.f31056id) + ", title=" + this.title + ", timeLen=" + this.timeLen + ", playSum=" + this.playSum + ')';
    }
}
