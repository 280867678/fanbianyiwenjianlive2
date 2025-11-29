package com.hex.wanshiwu.v2.nidongde.engine.lutube.detail;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Response.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.detail.Response */
/* loaded from: classes2.dex */
public final class Response {
    @NotNull
    public final List<String> actor;
    @NotNull
    public final String cover;
    public final int release_date;
    @NotNull
    public final String thumb;
    public final int upload_date;
    @NotNull
    public final List<String> video_category;
    @NotNull
    public final String video_description;
    public final int video_duration;
    @NotNull
    public final String video_id;
    public final boolean video_like;
    @NotNull
    public final String video_number;
    @NotNull
    public final String video_publisher;
    @NotNull
    public final List<String> video_tags;
    @NotNull
    public final String video_title;
    @NotNull
    public final VideoUrls video_urls;
    @NotNull
    public final List<Integer> video_views;

    public Response(@NotNull List<String> actor, @NotNull String cover, int i, @NotNull String thumb, int i2, @NotNull List<String> video_category, @NotNull String video_description, int i3, @NotNull String video_id, boolean z, @NotNull String video_number, @NotNull String video_publisher, @NotNull List<String> video_tags, @NotNull String video_title, @NotNull VideoUrls video_urls, @NotNull List<Integer> video_views) {
        Intrinsics.m3923c(actor, "actor");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(video_category, "video_category");
        Intrinsics.m3923c(video_description, "video_description");
        Intrinsics.m3923c(video_id, "video_id");
        Intrinsics.m3923c(video_number, "video_number");
        Intrinsics.m3923c(video_publisher, "video_publisher");
        Intrinsics.m3923c(video_tags, "video_tags");
        Intrinsics.m3923c(video_title, "video_title");
        Intrinsics.m3923c(video_urls, "video_urls");
        Intrinsics.m3923c(video_views, "video_views");
        this.actor = actor;
        this.cover = cover;
        this.release_date = i;
        this.thumb = thumb;
        this.upload_date = i2;
        this.video_category = video_category;
        this.video_description = video_description;
        this.video_duration = i3;
        this.video_id = video_id;
        this.video_like = z;
        this.video_number = video_number;
        this.video_publisher = video_publisher;
        this.video_tags = video_tags;
        this.video_title = video_title;
        this.video_urls = video_urls;
        this.video_views = video_views;
    }

    @NotNull
    public final List<String> component1() {
        return this.actor;
    }

    public final boolean component10() {
        return this.video_like;
    }

    @NotNull
    public final String component11() {
        return this.video_number;
    }

    @NotNull
    public final String component12() {
        return this.video_publisher;
    }

    @NotNull
    public final List<String> component13() {
        return this.video_tags;
    }

    @NotNull
    public final String component14() {
        return this.video_title;
    }

    @NotNull
    public final VideoUrls component15() {
        return this.video_urls;
    }

    @NotNull
    public final List<Integer> component16() {
        return this.video_views;
    }

    @NotNull
    public final String component2() {
        return this.cover;
    }

    public final int component3() {
        return this.release_date;
    }

    @NotNull
    public final String component4() {
        return this.thumb;
    }

    public final int component5() {
        return this.upload_date;
    }

    @NotNull
    public final List<String> component6() {
        return this.video_category;
    }

    @NotNull
    public final String component7() {
        return this.video_description;
    }

    public final int component8() {
        return this.video_duration;
    }

    @NotNull
    public final String component9() {
        return this.video_id;
    }

    @NotNull
    public final Response copy(@NotNull List<String> actor, @NotNull String cover, int i, @NotNull String thumb, int i2, @NotNull List<String> video_category, @NotNull String video_description, int i3, @NotNull String video_id, boolean z, @NotNull String video_number, @NotNull String video_publisher, @NotNull List<String> video_tags, @NotNull String video_title, @NotNull VideoUrls video_urls, @NotNull List<Integer> video_views) {
        Intrinsics.m3923c(actor, "actor");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(video_category, "video_category");
        Intrinsics.m3923c(video_description, "video_description");
        Intrinsics.m3923c(video_id, "video_id");
        Intrinsics.m3923c(video_number, "video_number");
        Intrinsics.m3923c(video_publisher, "video_publisher");
        Intrinsics.m3923c(video_tags, "video_tags");
        Intrinsics.m3923c(video_title, "video_title");
        Intrinsics.m3923c(video_urls, "video_urls");
        Intrinsics.m3923c(video_views, "video_views");
        return new Response(actor, cover, i, thumb, i2, video_category, video_description, i3, video_id, z, video_number, video_publisher, video_tags, video_title, video_urls, video_views);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Response)) {
            return false;
        }
        Response response = (Response) obj;
        return Intrinsics.m3933a(this.actor, response.actor) && Intrinsics.m3933a((Object) this.cover, (Object) response.cover) && this.release_date == response.release_date && Intrinsics.m3933a((Object) this.thumb, (Object) response.thumb) && this.upload_date == response.upload_date && Intrinsics.m3933a(this.video_category, response.video_category) && Intrinsics.m3933a((Object) this.video_description, (Object) response.video_description) && this.video_duration == response.video_duration && Intrinsics.m3933a((Object) this.video_id, (Object) response.video_id) && this.video_like == response.video_like && Intrinsics.m3933a((Object) this.video_number, (Object) response.video_number) && Intrinsics.m3933a((Object) this.video_publisher, (Object) response.video_publisher) && Intrinsics.m3933a(this.video_tags, response.video_tags) && Intrinsics.m3933a((Object) this.video_title, (Object) response.video_title) && Intrinsics.m3933a(this.video_urls, response.video_urls) && Intrinsics.m3933a(this.video_views, response.video_views);
    }

    @NotNull
    public final List<String> getActor() {
        return this.actor;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getRelease_date() {
        return this.release_date;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    public final int getUpload_date() {
        return this.upload_date;
    }

    @NotNull
    public final List<String> getVideo_category() {
        return this.video_category;
    }

    @NotNull
    public final String getVideo_description() {
        return this.video_description;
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
    public final String getVideo_number() {
        return this.video_number;
    }

    @NotNull
    public final String getVideo_publisher() {
        return this.video_publisher;
    }

    @NotNull
    public final List<String> getVideo_tags() {
        return this.video_tags;
    }

    @NotNull
    public final String getVideo_title() {
        return this.video_title;
    }

    @NotNull
    public final VideoUrls getVideo_urls() {
        return this.video_urls;
    }

    @NotNull
    public final List<Integer> getVideo_views() {
        return this.video_views;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.release_date).hashCode();
        hashCode2 = Integer.valueOf(this.upload_date).hashCode();
        hashCode3 = Integer.valueOf(this.video_duration).hashCode();
        int hashCode4 = ((((((((((((((((this.actor.hashCode() * 31) + this.cover.hashCode()) * 31) + hashCode) * 31) + this.thumb.hashCode()) * 31) + hashCode2) * 31) + this.video_category.hashCode()) * 31) + this.video_description.hashCode()) * 31) + hashCode3) * 31) + this.video_id.hashCode()) * 31;
        boolean z = this.video_like;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((((((((((((hashCode4 + i) * 31) + this.video_number.hashCode()) * 31) + this.video_publisher.hashCode()) * 31) + this.video_tags.hashCode()) * 31) + this.video_title.hashCode()) * 31) + this.video_urls.hashCode()) * 31) + this.video_views.hashCode();
    }

    @NotNull
    public String toString() {
        return "Response(actor=" + this.actor + ", cover=" + this.cover + ", release_date=" + this.release_date + ", thumb=" + this.thumb + ", upload_date=" + this.upload_date + ", video_category=" + this.video_category + ", video_description=" + this.video_description + ", video_duration=" + this.video_duration + ", video_id=" + this.video_id + ", video_like=" + this.video_like + ", video_number=" + this.video_number + ", video_publisher=" + this.video_publisher + ", video_tags=" + this.video_tags + ", video_title=" + this.video_title + ", video_urls=" + this.video_urls + ", video_views=" + this.video_views + ')';
    }
}
