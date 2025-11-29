package com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsJVM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo */
/* loaded from: classes2.dex */
public final class YTVideo {
    @NotNull
    public final List<YTActress> actress;
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f32051id;
    @NotNull
    public final String length;
    @NotNull
    public final List<YTVideoPlayUrl> play;
    @NotNull
    public final List<YTActress> tags;
    @NotNull
    public final String title;

    public YTVideo(int i, @NotNull String title, @NotNull String cover, @NotNull String length, @NotNull List<YTActress> actress, @NotNull List<YTActress> tags, @NotNull List<YTVideoPlayUrl> play) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(length, "length");
        Intrinsics.m3923c(actress, "actress");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(play, "play");
        this.f32051id = i;
        this.title = title;
        this.cover = cover;
        this.length = length;
        this.actress = actress;
        this.tags = tags;
        this.play = play;
    }

    public static /* synthetic */ YTVideo copy$default(YTVideo yTVideo, int i, String str, String str2, String str3, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yTVideo.f32051id;
        }
        if ((i2 & 2) != 0) {
            str = yTVideo.title;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = yTVideo.cover;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = yTVideo.length;
        }
        String str6 = str3;
        List<YTActress> list4 = list;
        if ((i2 & 16) != 0) {
            list4 = yTVideo.actress;
        }
        List list5 = list4;
        List<YTActress> list6 = list2;
        if ((i2 & 32) != 0) {
            list6 = yTVideo.tags;
        }
        List list7 = list6;
        List<YTVideoPlayUrl> list8 = list3;
        if ((i2 & 64) != 0) {
            list8 = yTVideo.play;
        }
        return yTVideo.copy(i, str4, str5, str6, list5, list7, list8);
    }

    private final String extractVideoUrl(String str) {
        if (StringsJVM.m3703b(str, "http", false, 2, null)) {
            return str;
        }
        return AppConst.YTConfig.f28977f + '/' + str;
    }

    public final int component1() {
        return this.f32051id;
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
    public final String component4() {
        return this.length;
    }

    @NotNull
    public final List<YTActress> component5() {
        return this.actress;
    }

    @NotNull
    public final List<YTActress> component6() {
        return this.tags;
    }

    @NotNull
    public final List<YTVideoPlayUrl> component7() {
        return this.play;
    }

    @NotNull
    public final YTVideo copy(int i, @NotNull String title, @NotNull String cover, @NotNull String length, @NotNull List<YTActress> actress, @NotNull List<YTActress> tags, @NotNull List<YTVideoPlayUrl> play) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(length, "length");
        Intrinsics.m3923c(actress, "actress");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(play, "play");
        return new YTVideo(i, title, cover, length, actress, tags, play);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTVideo)) {
            return false;
        }
        YTVideo yTVideo = (YTVideo) obj;
        return this.f32051id == yTVideo.f32051id && Intrinsics.m3933a((Object) this.title, (Object) yTVideo.title) && Intrinsics.m3933a((Object) this.cover, (Object) yTVideo.cover) && Intrinsics.m3933a((Object) this.length, (Object) yTVideo.length) && Intrinsics.m3933a(this.actress, yTVideo.actress) && Intrinsics.m3933a(this.tags, yTVideo.tags) && Intrinsics.m3933a(this.play, yTVideo.play);
    }

    @NotNull
    public final List<YTActress> getActress() {
        return this.actress;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f32051id;
    }

    @NotNull
    public final String getImg() {
        return AppConst.YTConfig.f28976e + '/' + this.cover;
    }

    @NotNull
    public final String getKw() {
        if (!this.tags.isEmpty()) {
            return ((YTActress) CollectionsJVM.m4216a((Iterable) this.tags).get(0)).getTitle();
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "get()");
        return b;
    }

    @NotNull
    public final String getLength() {
        return this.length;
    }

    @NotNull
    public final List<YTVideoPlayUrl> getPlay() {
        return this.play;
    }

    @NotNull
    public final String getPlayUrl() {
        return this.play.isEmpty() ? "" : extractVideoUrl(this.play.get(0).getUrl());
    }

    @NotNull
    public final List<YTActress> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32051id).hashCode();
        return (((((((((((hashCode * 31) + this.title.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.length.hashCode()) * 31) + this.actress.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.play.hashCode();
    }

    @NotNull
    public String toString() {
        return "YTVideo(id=" + this.f32051id + ", title=" + this.title + ", cover=" + this.cover + ", length=" + this.length + ", actress=" + this.actress + ", tags=" + this.tags + ", play=" + this.play + ')';
    }
}
