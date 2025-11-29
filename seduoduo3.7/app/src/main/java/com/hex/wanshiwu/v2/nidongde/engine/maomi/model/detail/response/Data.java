package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response.Data */
/* loaded from: classes2.dex */
public final class Data {
    @NotNull
    public final String author;
    public final int comments;
    @NotNull
    public final String create_at;
    @NotNull
    public final String description;

    /* renamed from: id */
    public final int f29636id;
    @NotNull
    public final List<Label> label;
    @NotNull
    public final String label_id;
    @NotNull
    public final String name;
    public final int plays;
    public final double rate;
    public final int rate_num;
    @NotNull
    public final List<VideoItem> video_item;
    @NotNull
    public final List<Video> videos;
    public final int vip_free;
    @NotNull
    public final String ximage;
    public final int year;

    public Data(@NotNull String author, int i, @NotNull String create_at, @NotNull String description, int i2, @NotNull List<Label> label, @NotNull String label_id, @NotNull String name, int i3, double d, int i4, @NotNull List<VideoItem> video_item, @NotNull List<Video> videos, int i5, @NotNull String ximage, int i6) {
        Intrinsics.m3923c(author, "author");
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(description, "description");
        Intrinsics.m3923c(label, "label");
        Intrinsics.m3923c(label_id, "label_id");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(video_item, "video_item");
        Intrinsics.m3923c(videos, "videos");
        Intrinsics.m3923c(ximage, "ximage");
        this.author = author;
        this.comments = i;
        this.create_at = create_at;
        this.description = description;
        this.f29636id = i2;
        this.label = label;
        this.label_id = label_id;
        this.name = name;
        this.plays = i3;
        this.rate = d;
        this.rate_num = i4;
        this.video_item = video_item;
        this.videos = videos;
        this.vip_free = i5;
        this.ximage = ximage;
        this.year = i6;
    }

    @NotNull
    public final String component1() {
        return this.author;
    }

    public final double component10() {
        return this.rate;
    }

    public final int component11() {
        return this.rate_num;
    }

    @NotNull
    public final List<VideoItem> component12() {
        return this.video_item;
    }

    @NotNull
    public final List<Video> component13() {
        return this.videos;
    }

    public final int component14() {
        return this.vip_free;
    }

    @NotNull
    public final String component15() {
        return this.ximage;
    }

    public final int component16() {
        return this.year;
    }

    public final int component2() {
        return this.comments;
    }

    @NotNull
    public final String component3() {
        return this.create_at;
    }

    @NotNull
    public final String component4() {
        return this.description;
    }

    public final int component5() {
        return this.f29636id;
    }

    @NotNull
    public final List<Label> component6() {
        return this.label;
    }

    @NotNull
    public final String component7() {
        return this.label_id;
    }

    @NotNull
    public final String component8() {
        return this.name;
    }

    public final int component9() {
        return this.plays;
    }

    @NotNull
    public final Data copy(@NotNull String author, int i, @NotNull String create_at, @NotNull String description, int i2, @NotNull List<Label> label, @NotNull String label_id, @NotNull String name, int i3, double d, int i4, @NotNull List<VideoItem> video_item, @NotNull List<Video> videos, int i5, @NotNull String ximage, int i6) {
        Intrinsics.m3923c(author, "author");
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(description, "description");
        Intrinsics.m3923c(label, "label");
        Intrinsics.m3923c(label_id, "label_id");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(video_item, "video_item");
        Intrinsics.m3923c(videos, "videos");
        Intrinsics.m3923c(ximage, "ximage");
        return new Data(author, i, create_at, description, i2, label, label_id, name, i3, d, i4, video_item, videos, i5, ximage, i6);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.m3933a((Object) this.author, (Object) data.author) && this.comments == data.comments && Intrinsics.m3933a((Object) this.create_at, (Object) data.create_at) && Intrinsics.m3933a((Object) this.description, (Object) data.description) && this.f29636id == data.f29636id && Intrinsics.m3933a(this.label, data.label) && Intrinsics.m3933a((Object) this.label_id, (Object) data.label_id) && Intrinsics.m3933a((Object) this.name, (Object) data.name) && this.plays == data.plays && Intrinsics.m3933a(Double.valueOf(this.rate), Double.valueOf(data.rate)) && this.rate_num == data.rate_num && Intrinsics.m3933a(this.video_item, data.video_item) && Intrinsics.m3933a(this.videos, data.videos) && this.vip_free == data.vip_free && Intrinsics.m3933a((Object) this.ximage, (Object) data.ximage) && this.year == data.year;
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    public final int getComments() {
        return this.comments;
    }

    @NotNull
    public final String getCreate_at() {
        return this.create_at;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.f29636id;
    }

    @NotNull
    public final List<Label> getLabel() {
        return this.label;
    }

    @NotNull
    public final String getLabel_id() {
        return this.label_id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPlays() {
        return this.plays;
    }

    public final double getRate() {
        return this.rate;
    }

    public final int getRate_num() {
        return this.rate_num;
    }

    @NotNull
    public final List<VideoItem> getVideo_item() {
        return this.video_item;
    }

    @NotNull
    public final List<Video> getVideos() {
        return this.videos;
    }

    public final int getVip_free() {
        return this.vip_free;
    }

    @NotNull
    public final String getXimage() {
        return this.ximage;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        hashCode = Integer.valueOf(this.comments).hashCode();
        hashCode2 = Integer.valueOf(this.f29636id).hashCode();
        hashCode3 = Integer.valueOf(this.plays).hashCode();
        hashCode4 = Double.valueOf(this.rate).hashCode();
        hashCode5 = Integer.valueOf(this.rate_num).hashCode();
        hashCode6 = Integer.valueOf(this.vip_free).hashCode();
        hashCode7 = Integer.valueOf(this.year).hashCode();
        return (((((((((((((((((((((((((((((this.author.hashCode() * 31) + hashCode) * 31) + this.create_at.hashCode()) * 31) + this.description.hashCode()) * 31) + hashCode2) * 31) + this.label.hashCode()) * 31) + this.label_id.hashCode()) * 31) + this.name.hashCode()) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + this.video_item.hashCode()) * 31) + this.videos.hashCode()) * 31) + hashCode6) * 31) + this.ximage.hashCode()) * 31) + hashCode7;
    }

    @NotNull
    public String toString() {
        return "Data(author=" + this.author + ", comments=" + this.comments + ", create_at=" + this.create_at + ", description=" + this.description + ", id=" + this.f29636id + ", label=" + this.label + ", label_id=" + this.label_id + ", name=" + this.name + ", plays=" + this.plays + ", rate=" + this.rate + ", rate_num=" + this.rate_num + ", video_item=" + this.video_item + ", videos=" + this.videos + ", vip_free=" + this.vip_free + ", ximage=" + this.ximage + ", year=" + this.year + ')';
    }
}
