package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo */
/* loaded from: classes2.dex */
public final class WQSQVideo {
    @NotNull
    public final String gif_url;

    /* renamed from: id */
    public final int f31655id;
    @NotNull
    public final String logo;
    @NotNull
    public final String name;
    @Nullable
    public final String nick_name;
    @NotNull
    public final String video_url;

    public WQSQVideo(int i, @NotNull String name, @NotNull String logo, @NotNull String gif_url, @NotNull String video_url, @Nullable String str) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(logo, "logo");
        Intrinsics.m3923c(gif_url, "gif_url");
        Intrinsics.m3923c(video_url, "video_url");
        this.f31655id = i;
        this.name = name;
        this.logo = logo;
        this.gif_url = gif_url;
        this.video_url = video_url;
        this.nick_name = str;
    }

    public static /* synthetic */ WQSQVideo copy$default(WQSQVideo wQSQVideo, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wQSQVideo.f31655id;
        }
        if ((i2 & 2) != 0) {
            str = wQSQVideo.name;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = wQSQVideo.logo;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = wQSQVideo.gif_url;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            str4 = wQSQVideo.video_url;
        }
        String str9 = str4;
        if ((i2 & 32) != 0) {
            str5 = wQSQVideo.nick_name;
        }
        return wQSQVideo.copy(i, str6, str7, str8, str9, str5);
    }

    public final int component1() {
        return this.f31655id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.logo;
    }

    @NotNull
    public final String component4() {
        return this.gif_url;
    }

    @NotNull
    public final String component5() {
        return this.video_url;
    }

    @Nullable
    public final String component6() {
        return this.nick_name;
    }

    @NotNull
    public final WQSQVideo copy(int i, @NotNull String name, @NotNull String logo, @NotNull String gif_url, @NotNull String video_url, @Nullable String str) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(logo, "logo");
        Intrinsics.m3923c(gif_url, "gif_url");
        Intrinsics.m3923c(video_url, "video_url");
        return new WQSQVideo(i, name, logo, gif_url, video_url, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQVideo)) {
            return false;
        }
        WQSQVideo wQSQVideo = (WQSQVideo) obj;
        return this.f31655id == wQSQVideo.f31655id && Intrinsics.m3933a((Object) this.name, (Object) wQSQVideo.name) && Intrinsics.m3933a((Object) this.logo, (Object) wQSQVideo.logo) && Intrinsics.m3933a((Object) this.gif_url, (Object) wQSQVideo.gif_url) && Intrinsics.m3933a((Object) this.video_url, (Object) wQSQVideo.video_url) && Intrinsics.m3933a((Object) this.nick_name, (Object) wQSQVideo.nick_name);
    }

    @NotNull
    public final String getGif_url() {
        return this.gif_url;
    }

    public final int getId() {
        return this.f31655id;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNick_name() {
        return this.nick_name;
    }

    @NotNull
    public final String getVideo_url() {
        return this.video_url;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31655id).hashCode();
        int hashCode2 = ((((((((hashCode * 31) + this.name.hashCode()) * 31) + this.logo.hashCode()) * 31) + this.gif_url.hashCode()) * 31) + this.video_url.hashCode()) * 31;
        String str = this.nick_name;
        return hashCode2 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "WQSQVideo(id=" + this.f31655id + ", name=" + this.name + ", logo=" + this.logo + ", gif_url=" + this.gif_url + ", video_url=" + this.video_url + ", nick_name=" + ((Object) this.nick_name) + ')';
    }
}
