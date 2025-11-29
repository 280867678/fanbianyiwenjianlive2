package com.hex.wanshiwu.v2.nidongde.engine.lutube.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoUrls.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.detail.VideoUrls */
/* loaded from: classes2.dex */
public final class VideoUrls {
    @NotNull

    /* renamed from: 240  reason: not valid java name */
    public final String f44714240;
    @NotNull

    /* renamed from: 480  reason: not valid java name */
    public final String f44715480;
    @NotNull
    public final String intro;

    public VideoUrls(@NotNull String str, @NotNull String str2, @NotNull String intro) {
        Intrinsics.m3923c(str, "240");
        Intrinsics.m3923c(str2, "480");
        Intrinsics.m3923c(intro, "intro");
        this.f44714240 = str;
        this.f44715480 = str2;
        this.intro = intro;
    }

    public static /* synthetic */ VideoUrls copy$default(VideoUrls videoUrls, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoUrls.f44714240;
        }
        if ((i & 2) != 0) {
            str2 = videoUrls.f44715480;
        }
        if ((i & 4) != 0) {
            str3 = videoUrls.intro;
        }
        return videoUrls.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f44714240;
    }

    @NotNull
    public final String component2() {
        return this.f44715480;
    }

    @NotNull
    public final String component3() {
        return this.intro;
    }

    @NotNull
    public final VideoUrls copy(@NotNull String str, @NotNull String str2, @NotNull String intro) {
        Intrinsics.m3923c(str, "240");
        Intrinsics.m3923c(str2, "480");
        Intrinsics.m3923c(intro, "intro");
        return new VideoUrls(str, str2, intro);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoUrls)) {
            return false;
        }
        VideoUrls videoUrls = (VideoUrls) obj;
        return Intrinsics.m3933a((Object) this.f44714240, (Object) videoUrls.f44714240) && Intrinsics.m3933a((Object) this.f44715480, (Object) videoUrls.f44715480) && Intrinsics.m3933a((Object) this.intro, (Object) videoUrls.intro);
    }

    @NotNull
    public final String get240() {
        return this.f44714240;
    }

    @NotNull
    public final String get480() {
        return this.f44715480;
    }

    @NotNull
    public final String getIntro() {
        return this.intro;
    }

    public int hashCode() {
        return (((this.f44714240.hashCode() * 31) + this.f44715480.hashCode()) * 31) + this.intro.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoUrls(240=" + this.f44714240 + ", 480=" + this.f44715480 + ", intro=" + this.intro + ')';
    }
}
