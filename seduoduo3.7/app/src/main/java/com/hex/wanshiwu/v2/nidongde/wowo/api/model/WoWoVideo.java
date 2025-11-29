package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoVideo */
/* loaded from: classes2.dex */
public final class WoWoVideo {

    /* renamed from: id */
    public final int f31620id;
    @NotNull
    public final String videoCover;
    @NotNull
    public final String videoName;
    @NotNull
    public final String videoUrl;

    public WoWoVideo(@NotNull String videoUrl, @NotNull String videoName, @NotNull String videoCover, int i) {
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(videoCover, "videoCover");
        this.videoUrl = videoUrl;
        this.videoName = videoName;
        this.videoCover = videoCover;
        this.f31620id = i;
    }

    public static /* synthetic */ WoWoVideo copy$default(WoWoVideo woWoVideo, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = woWoVideo.videoUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = woWoVideo.videoName;
        }
        if ((i2 & 4) != 0) {
            str3 = woWoVideo.videoCover;
        }
        if ((i2 & 8) != 0) {
            i = woWoVideo.f31620id;
        }
        return woWoVideo.copy(str, str2, str3, i);
    }

    @NotNull
    public final String component1() {
        return this.videoUrl;
    }

    @NotNull
    public final String component2() {
        return this.videoName;
    }

    @NotNull
    public final String component3() {
        return this.videoCover;
    }

    public final int component4() {
        return this.f31620id;
    }

    @NotNull
    public final WoWoVideo copy(@NotNull String videoUrl, @NotNull String videoName, @NotNull String videoCover, int i) {
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(videoCover, "videoCover");
        return new WoWoVideo(videoUrl, videoName, videoCover, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoVideo)) {
            return false;
        }
        WoWoVideo woWoVideo = (WoWoVideo) obj;
        return Intrinsics.m3933a((Object) this.videoUrl, (Object) woWoVideo.videoUrl) && Intrinsics.m3933a((Object) this.videoName, (Object) woWoVideo.videoName) && Intrinsics.m3933a((Object) this.videoCover, (Object) woWoVideo.videoCover) && this.f31620id == woWoVideo.f31620id;
    }

    public final int getId() {
        return this.f31620id;
    }

    @NotNull
    public final String getVideoCover() {
        return this.videoCover;
    }

    @NotNull
    public final String getVideoName() {
        return this.videoName;
    }

    @NotNull
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31620id).hashCode();
        return (((((this.videoUrl.hashCode() * 31) + this.videoName.hashCode()) * 31) + this.videoCover.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "WoWoVideo(videoUrl='" + this.videoUrl + "', videoName='" + this.videoName + "', videoCover='" + this.videoCover + "', id=" + this.f31620id + ')';
    }
}
