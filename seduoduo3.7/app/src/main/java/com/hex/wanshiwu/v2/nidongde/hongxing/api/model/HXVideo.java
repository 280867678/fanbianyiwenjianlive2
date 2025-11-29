package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo */
/* loaded from: classes2.dex */
public final class HXVideo {
    @NotNull
    public final String duration;

    /* renamed from: id */
    public final int f29922id;
    @Nullable
    public final String play_url;
    @NotNull
    public final String score;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    @Nullable
    public final List<String> video_tag;

    public HXVideo(@NotNull String duration, int i, @NotNull String score, @NotNull String title, @NotNull String thumb, @Nullable String str, @Nullable List<String> list) {
        Intrinsics.m3923c(duration, "duration");
        Intrinsics.m3923c(score, "score");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        this.duration = duration;
        this.f29922id = i;
        this.score = score;
        this.title = title;
        this.thumb = thumb;
        this.play_url = str;
        this.video_tag = list;
    }

    public static /* synthetic */ HXVideo copy$default(HXVideo hXVideo, String str, int i, String str2, String str3, String str4, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hXVideo.duration;
        }
        if ((i2 & 2) != 0) {
            i = hXVideo.f29922id;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = hXVideo.score;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = hXVideo.title;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = hXVideo.thumb;
        }
        String str8 = str4;
        if ((i2 & 32) != 0) {
            str5 = hXVideo.play_url;
        }
        String str9 = str5;
        List<String> list2 = list;
        if ((i2 & 64) != 0) {
            list2 = hXVideo.video_tag;
        }
        return hXVideo.copy(str, i3, str6, str7, str8, str9, list2);
    }

    @NotNull
    public final String component1() {
        return this.duration;
    }

    public final int component2() {
        return this.f29922id;
    }

    @NotNull
    public final String component3() {
        return this.score;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    @NotNull
    public final String component5() {
        return this.thumb;
    }

    @Nullable
    public final String component6() {
        return this.play_url;
    }

    @Nullable
    public final List<String> component7() {
        return this.video_tag;
    }

    @NotNull
    public final HXVideo copy(@NotNull String duration, int i, @NotNull String score, @NotNull String title, @NotNull String thumb, @Nullable String str, @Nullable List<String> list) {
        Intrinsics.m3923c(duration, "duration");
        Intrinsics.m3923c(score, "score");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        return new HXVideo(duration, i, score, title, thumb, str, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXVideo)) {
            return false;
        }
        HXVideo hXVideo = (HXVideo) obj;
        return Intrinsics.m3933a((Object) this.duration, (Object) hXVideo.duration) && this.f29922id == hXVideo.f29922id && Intrinsics.m3933a((Object) this.score, (Object) hXVideo.score) && Intrinsics.m3933a((Object) this.title, (Object) hXVideo.title) && Intrinsics.m3933a((Object) this.thumb, (Object) hXVideo.thumb) && Intrinsics.m3933a((Object) this.play_url, (Object) hXVideo.play_url) && Intrinsics.m3933a(this.video_tag, hXVideo.video_tag);
    }

    @NotNull
    public final String getDuration() {
        return this.duration;
    }

    public final int getId() {
        return this.f29922id;
    }

    @Nullable
    public final String getPlay_url() {
        return this.play_url;
    }

    @NotNull
    public final String getScore() {
        return this.score;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<String> getVideo_tag() {
        return this.video_tag;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29922id).hashCode();
        int hashCode2 = ((((((((this.duration.hashCode() * 31) + hashCode) * 31) + this.score.hashCode()) * 31) + this.title.hashCode()) * 31) + this.thumb.hashCode()) * 31;
        String str = this.play_url;
        int i = 0;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.video_tag;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode3 + i;
    }

    @NotNull
    public String toString() {
        return "HXVideo(duration=" + this.duration + ", id=" + this.f29922id + ", score=" + this.score + ", title=" + this.title + ", thumb=" + this.thumb + ", play_url=" + ((Object) this.play_url) + ", video_tag=" + this.video_tag + ')';
    }
}
