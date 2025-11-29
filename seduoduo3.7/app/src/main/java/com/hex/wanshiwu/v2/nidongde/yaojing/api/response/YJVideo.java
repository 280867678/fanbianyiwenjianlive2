package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJVideo */
/* loaded from: classes2.dex */
public final class YJVideo {
    @NotNull
    public final String cover;
    @NotNull
    public final String param;
    @NotNull
    public final String title;

    public YJVideo(@NotNull String title, @NotNull String cover, @NotNull String param) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(param, "param");
        this.title = title;
        this.cover = cover;
        this.param = param;
    }

    public static /* synthetic */ YJVideo copy$default(YJVideo yJVideo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yJVideo.title;
        }
        if ((i & 2) != 0) {
            str2 = yJVideo.cover;
        }
        if ((i & 4) != 0) {
            str3 = yJVideo.param;
        }
        return yJVideo.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.cover;
    }

    @NotNull
    public final String component3() {
        return this.param;
    }

    @NotNull
    public final YJVideo copy(@NotNull String title, @NotNull String cover, @NotNull String param) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(param, "param");
        return new YJVideo(title, cover, param);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJVideo)) {
            return false;
        }
        YJVideo yJVideo = (YJVideo) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) yJVideo.title) && Intrinsics.m3933a((Object) this.cover, (Object) yJVideo.cover) && Intrinsics.m3933a((Object) this.param, (Object) yJVideo.param);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final String getParam() {
        return this.param;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.cover.hashCode()) * 31) + this.param.hashCode();
    }

    @NotNull
    public String toString() {
        return "YJVideo(title=" + this.title + ", cover=" + this.cover + ", param=" + this.param + ')';
    }
}
