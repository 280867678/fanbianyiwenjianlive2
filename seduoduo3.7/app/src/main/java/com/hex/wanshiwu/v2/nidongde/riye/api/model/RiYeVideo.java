package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideo */
/* loaded from: classes2.dex */
public final class RiYeVideo {
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f31178id;
    @NotNull
    public final String title;

    public RiYeVideo(int i, @NotNull String title, @NotNull String cover) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        this.f31178id = i;
        this.title = title;
        this.cover = cover;
    }

    public static /* synthetic */ RiYeVideo copy$default(RiYeVideo riYeVideo, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = riYeVideo.f31178id;
        }
        if ((i2 & 2) != 0) {
            str = riYeVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = riYeVideo.cover;
        }
        return riYeVideo.copy(i, str, str2);
    }

    public final int component1() {
        return this.f31178id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.cover;
    }

    @NotNull
    public final RiYeVideo copy(int i, @NotNull String title, @NotNull String cover) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        return new RiYeVideo(i, title, cover);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeVideo)) {
            return false;
        }
        RiYeVideo riYeVideo = (RiYeVideo) obj;
        return this.f31178id == riYeVideo.f31178id && Intrinsics.m3933a((Object) this.title, (Object) riYeVideo.title) && Intrinsics.m3933a((Object) this.cover, (Object) riYeVideo.cover);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f31178id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31178id).hashCode();
        return (((hashCode * 31) + this.title.hashCode()) * 31) + this.cover.hashCode();
    }

    @NotNull
    public String toString() {
        return "RiYeVideo(id=" + this.f31178id + ", title=" + this.title + ", cover=" + this.cover + ')';
    }
}
