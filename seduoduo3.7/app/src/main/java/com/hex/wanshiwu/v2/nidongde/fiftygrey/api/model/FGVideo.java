package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGVideo */
/* loaded from: classes2.dex */
public final class FGVideo {
    @NotNull
    public final String count_play_str;
    @NotNull
    public final String duration_str;

    /* renamed from: id */
    public final int f29716id;
    public final int isfree;
    public final int mv_type;
    @NotNull
    public final String source_240;
    @NotNull
    public final List<String> tags;
    @NotNull
    public final String thumb_cover;
    @NotNull
    public final String title;

    public FGVideo(int i, @NotNull String title, int i2, @NotNull List<String> tags, @NotNull String thumb_cover, int i3, @NotNull String duration_str, @NotNull String count_play_str, @NotNull String source_240) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(thumb_cover, "thumb_cover");
        Intrinsics.m3923c(duration_str, "duration_str");
        Intrinsics.m3923c(count_play_str, "count_play_str");
        Intrinsics.m3923c(source_240, "source_240");
        this.f29716id = i;
        this.title = title;
        this.mv_type = i2;
        this.tags = tags;
        this.thumb_cover = thumb_cover;
        this.isfree = i3;
        this.duration_str = duration_str;
        this.count_play_str = count_play_str;
        this.source_240 = source_240;
    }

    public final int component1() {
        return this.f29716id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.mv_type;
    }

    @NotNull
    public final List<String> component4() {
        return this.tags;
    }

    @NotNull
    public final String component5() {
        return this.thumb_cover;
    }

    public final int component6() {
        return this.isfree;
    }

    @NotNull
    public final String component7() {
        return this.duration_str;
    }

    @NotNull
    public final String component8() {
        return this.count_play_str;
    }

    @NotNull
    public final String component9() {
        return this.source_240;
    }

    @NotNull
    public final FGVideo copy(int i, @NotNull String title, int i2, @NotNull List<String> tags, @NotNull String thumb_cover, int i3, @NotNull String duration_str, @NotNull String count_play_str, @NotNull String source_240) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(thumb_cover, "thumb_cover");
        Intrinsics.m3923c(duration_str, "duration_str");
        Intrinsics.m3923c(count_play_str, "count_play_str");
        Intrinsics.m3923c(source_240, "source_240");
        return new FGVideo(i, title, i2, tags, thumb_cover, i3, duration_str, count_play_str, source_240);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGVideo)) {
            return false;
        }
        FGVideo fGVideo = (FGVideo) obj;
        return this.f29716id == fGVideo.f29716id && Intrinsics.m3933a((Object) this.title, (Object) fGVideo.title) && this.mv_type == fGVideo.mv_type && Intrinsics.m3933a(this.tags, fGVideo.tags) && Intrinsics.m3933a((Object) this.thumb_cover, (Object) fGVideo.thumb_cover) && this.isfree == fGVideo.isfree && Intrinsics.m3933a((Object) this.duration_str, (Object) fGVideo.duration_str) && Intrinsics.m3933a((Object) this.count_play_str, (Object) fGVideo.count_play_str) && Intrinsics.m3933a((Object) this.source_240, (Object) fGVideo.source_240);
    }

    @NotNull
    public final String fetchKw() {
        return this.tags.isEmpty() ? "" : this.tags.get(0);
    }

    @NotNull
    public final String getCount_play_str() {
        return this.count_play_str;
    }

    @NotNull
    public final String getDuration_str() {
        return this.duration_str;
    }

    public final int getId() {
        return this.f29716id;
    }

    public final int getIsfree() {
        return this.isfree;
    }

    public final int getMv_type() {
        return this.mv_type;
    }

    @NotNull
    public final String getSource_240() {
        return this.source_240;
    }

    @NotNull
    public final List<String> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getThumb_cover() {
        return this.thumb_cover;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.f29716id).hashCode();
        hashCode2 = Integer.valueOf(this.mv_type).hashCode();
        hashCode3 = Integer.valueOf(this.isfree).hashCode();
        return (((((((((((((((hashCode * 31) + this.title.hashCode()) * 31) + hashCode2) * 31) + this.tags.hashCode()) * 31) + this.thumb_cover.hashCode()) * 31) + hashCode3) * 31) + this.duration_str.hashCode()) * 31) + this.count_play_str.hashCode()) * 31) + this.source_240.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGVideo(id=" + this.f29716id + ", title=" + this.title + ", mv_type=" + this.mv_type + ", tags=" + this.tags + ", thumb_cover=" + this.thumb_cover + ", isfree=" + this.isfree + ", duration_str=" + this.duration_str + ", count_play_str=" + this.count_play_str + ", source_240=" + this.source_240 + ')';
    }
}
