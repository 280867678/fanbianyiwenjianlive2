package com.hex.wanshiwu.v2.nidongde.engine.lutube.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Video.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.home.Video */
/* loaded from: classes2.dex */
public final class Video {
    @NotNull
    public final String actor;
    @NotNull
    public final String cover;
    @NotNull
    public final List<String> main_tag;
    public final int release_date;
    @NotNull
    public final List<String> second_tag;
    @NotNull
    public final String thumb;
    public final int upload_date;
    public final int video_duration;
    @NotNull
    public final String video_id;
    public final boolean video_like;
    @NotNull
    public final String video_title;

    public Video(@NotNull String actor, @NotNull String cover, @NotNull List<String> main_tag, int i, @NotNull List<String> second_tag, @NotNull String thumb, int i2, int i3, @NotNull String video_id, boolean z, @NotNull String video_title) {
        Intrinsics.m3923c(actor, "actor");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(main_tag, "main_tag");
        Intrinsics.m3923c(second_tag, "second_tag");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(video_id, "video_id");
        Intrinsics.m3923c(video_title, "video_title");
        this.actor = actor;
        this.cover = cover;
        this.main_tag = main_tag;
        this.release_date = i;
        this.second_tag = second_tag;
        this.thumb = thumb;
        this.upload_date = i2;
        this.video_duration = i3;
        this.video_id = video_id;
        this.video_like = z;
        this.video_title = video_title;
    }

    @NotNull
    public final String component1() {
        return this.actor;
    }

    public final boolean component10() {
        return this.video_like;
    }

    @NotNull
    public final String component11() {
        return this.video_title;
    }

    @NotNull
    public final String component2() {
        return this.cover;
    }

    @NotNull
    public final List<String> component3() {
        return this.main_tag;
    }

    public final int component4() {
        return this.release_date;
    }

    @NotNull
    public final List<String> component5() {
        return this.second_tag;
    }

    @NotNull
    public final String component6() {
        return this.thumb;
    }

    public final int component7() {
        return this.upload_date;
    }

    public final int component8() {
        return this.video_duration;
    }

    @NotNull
    public final String component9() {
        return this.video_id;
    }

    @NotNull
    public final Video copy(@NotNull String actor, @NotNull String cover, @NotNull List<String> main_tag, int i, @NotNull List<String> second_tag, @NotNull String thumb, int i2, int i3, @NotNull String video_id, boolean z, @NotNull String video_title) {
        Intrinsics.m3923c(actor, "actor");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(main_tag, "main_tag");
        Intrinsics.m3923c(second_tag, "second_tag");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(video_id, "video_id");
        Intrinsics.m3923c(video_title, "video_title");
        return new Video(actor, cover, main_tag, i, second_tag, thumb, i2, i3, video_id, z, video_title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return Intrinsics.m3933a((Object) this.actor, (Object) video.actor) && Intrinsics.m3933a((Object) this.cover, (Object) video.cover) && Intrinsics.m3933a(this.main_tag, video.main_tag) && this.release_date == video.release_date && Intrinsics.m3933a(this.second_tag, video.second_tag) && Intrinsics.m3933a((Object) this.thumb, (Object) video.thumb) && this.upload_date == video.upload_date && this.video_duration == video.video_duration && Intrinsics.m3933a((Object) this.video_id, (Object) video.video_id) && this.video_like == video.video_like && Intrinsics.m3933a((Object) this.video_title, (Object) video.video_title);
    }

    @NotNull
    public final String getActor() {
        return this.actor;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final List<String> getMain_tag() {
        return this.main_tag;
    }

    public final int getRelease_date() {
        return this.release_date;
    }

    @NotNull
    public final List<String> getSecond_tag() {
        return this.second_tag;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    public final int getUpload_date() {
        return this.upload_date;
    }

    public final int getVideo_duration() {
        return this.video_duration;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    public final boolean getVideo_like() {
        return this.video_like;
    }

    @NotNull
    public final String getVideo_title() {
        return this.video_title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.release_date).hashCode();
        hashCode2 = Integer.valueOf(this.upload_date).hashCode();
        hashCode3 = Integer.valueOf(this.video_duration).hashCode();
        int hashCode4 = ((((((((((((((((this.actor.hashCode() * 31) + this.cover.hashCode()) * 31) + this.main_tag.hashCode()) * 31) + hashCode) * 31) + this.second_tag.hashCode()) * 31) + this.thumb.hashCode()) * 31) + hashCode2) * 31) + hashCode3) * 31) + this.video_id.hashCode()) * 31;
        boolean z = this.video_like;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((hashCode4 + i) * 31) + this.video_title.hashCode();
    }

    @NotNull
    public String toString() {
        return "Video(actor=" + this.actor + ", cover=" + this.cover + ", main_tag=" + this.main_tag + ", release_date=" + this.release_date + ", second_tag=" + this.second_tag + ", thumb=" + this.thumb + ", upload_date=" + this.upload_date + ", video_duration=" + this.video_duration + ", video_id=" + this.video_id + ", video_like=" + this.video_like + ", video_title=" + this.video_title + ')';
    }
}
