package com.hex.wanshiwu.v2.nidongde.xiangyao.api.model;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiangYaoVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoVideo */
/* loaded from: classes2.dex */
public final class XiangYaoVideo {
    @NotNull
    public final String avatar;
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f31782id;
    @NotNull
    public final String nickname;
    @NotNull
    public final String play_url;
    @NotNull
    public final List<XiangYaoTag> tags;
    @NotNull
    public final String title;
    public final int user_id;
    public int videoPage;

    public XiangYaoVideo(int i, int i2, @NotNull String title, @NotNull String cover, @NotNull String play_url, @NotNull List<XiangYaoTag> tags, @NotNull String avatar, int i3, @NotNull String nickname) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(play_url, "play_url");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(nickname, "nickname");
        this.f31782id = i;
        this.user_id = i2;
        this.title = title;
        this.cover = cover;
        this.play_url = play_url;
        this.tags = tags;
        this.avatar = avatar;
        this.videoPage = i3;
        this.nickname = nickname;
    }

    public final int component1() {
        return this.f31782id;
    }

    public final int component2() {
        return this.user_id;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.cover;
    }

    @NotNull
    public final String component5() {
        return this.play_url;
    }

    @NotNull
    public final List<XiangYaoTag> component6() {
        return this.tags;
    }

    @NotNull
    public final String component7() {
        return this.avatar;
    }

    public final int component8() {
        return this.videoPage;
    }

    @NotNull
    public final String component9() {
        return this.nickname;
    }

    @NotNull
    public final XiangYaoVideo copy(int i, int i2, @NotNull String title, @NotNull String cover, @NotNull String play_url, @NotNull List<XiangYaoTag> tags, @NotNull String avatar, int i3, @NotNull String nickname) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(play_url, "play_url");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(nickname, "nickname");
        return new XiangYaoVideo(i, i2, title, cover, play_url, tags, avatar, i3, nickname);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiangYaoVideo)) {
            return false;
        }
        XiangYaoVideo xiangYaoVideo = (XiangYaoVideo) obj;
        return this.f31782id == xiangYaoVideo.f31782id && this.user_id == xiangYaoVideo.user_id && Intrinsics.m3933a((Object) this.title, (Object) xiangYaoVideo.title) && Intrinsics.m3933a((Object) this.cover, (Object) xiangYaoVideo.cover) && Intrinsics.m3933a((Object) this.play_url, (Object) xiangYaoVideo.play_url) && Intrinsics.m3933a(this.tags, xiangYaoVideo.tags) && Intrinsics.m3933a((Object) this.avatar, (Object) xiangYaoVideo.avatar) && this.videoPage == xiangYaoVideo.videoPage && Intrinsics.m3933a((Object) this.nickname, (Object) xiangYaoVideo.nickname);
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f31782id;
    }

    @NotNull
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getPlay_url() {
        return this.play_url;
    }

    @NotNull
    public final List<XiangYaoTag> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.f31782id).hashCode();
        hashCode2 = Integer.valueOf(this.user_id).hashCode();
        hashCode3 = Integer.valueOf(this.videoPage).hashCode();
        return (((((((((((((((hashCode * 31) + hashCode2) * 31) + this.title.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.play_url.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.avatar.hashCode()) * 31) + hashCode3) * 31) + this.nickname.hashCode();
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    @NotNull
    public String toString() {
        return "XiangYaoVideo(id=" + this.f31782id + ", user_id=" + this.user_id + ", title=" + this.title + ", cover=" + this.cover + ", play_url=" + this.play_url + ", tags=" + this.tags + ", avatar=" + this.avatar + ", videoPage=" + this.videoPage + ", nickname=" + this.nickname + ')';
    }

    public /* synthetic */ XiangYaoVideo(int i, int i2, String str, String str2, String str3, List list, String str4, int i3, String str5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, str3, list, str4, (i4 & 128) != 0 ? -1 : i3, str5);
    }
}
