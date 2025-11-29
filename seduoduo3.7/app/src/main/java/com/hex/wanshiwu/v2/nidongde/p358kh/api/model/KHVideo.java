package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHVideo */
/* loaded from: classes2.dex */
public final class KHVideo {
    @NotNull
    public final String channelId;
    @NotNull
    public final String cover;
    @NotNull
    public final String createTime;
    @NotNull

    /* renamed from: id */
    public final String f30012id;
    @Nullable
    public final List<KHVideoLabel> lableList;
    @NotNull
    public final String times;
    @NotNull
    public final String title;
    @NotNull
    public final String url;
    @NotNull
    public final String visits;

    public KHVideo(@NotNull String channelId, @NotNull String cover, @NotNull String createTime, @NotNull String id, @NotNull String times, @NotNull String title, @NotNull String visits, @NotNull String url, @Nullable List<KHVideoLabel> list) {
        Intrinsics.m3923c(channelId, "channelId");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(createTime, "createTime");
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(times, "times");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(visits, "visits");
        Intrinsics.m3923c(url, "url");
        this.channelId = channelId;
        this.cover = cover;
        this.createTime = createTime;
        this.f30012id = id;
        this.times = times;
        this.title = title;
        this.visits = visits;
        this.url = url;
        this.lableList = list;
    }

    @NotNull
    public final String component1() {
        return this.channelId;
    }

    @NotNull
    public final String component2() {
        return this.cover;
    }

    @NotNull
    public final String component3() {
        return this.createTime;
    }

    @NotNull
    public final String component4() {
        return this.f30012id;
    }

    @NotNull
    public final String component5() {
        return this.times;
    }

    @NotNull
    public final String component6() {
        return this.title;
    }

    @NotNull
    public final String component7() {
        return this.visits;
    }

    @NotNull
    public final String component8() {
        return this.url;
    }

    @Nullable
    public final List<KHVideoLabel> component9() {
        return this.lableList;
    }

    @NotNull
    public final KHVideo copy(@NotNull String channelId, @NotNull String cover, @NotNull String createTime, @NotNull String id, @NotNull String times, @NotNull String title, @NotNull String visits, @NotNull String url, @Nullable List<KHVideoLabel> list) {
        Intrinsics.m3923c(channelId, "channelId");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(createTime, "createTime");
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(times, "times");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(visits, "visits");
        Intrinsics.m3923c(url, "url");
        return new KHVideo(channelId, cover, createTime, id, times, title, visits, url, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHVideo)) {
            return false;
        }
        KHVideo kHVideo = (KHVideo) obj;
        return Intrinsics.m3933a((Object) this.channelId, (Object) kHVideo.channelId) && Intrinsics.m3933a((Object) this.cover, (Object) kHVideo.cover) && Intrinsics.m3933a((Object) this.createTime, (Object) kHVideo.createTime) && Intrinsics.m3933a((Object) this.f30012id, (Object) kHVideo.f30012id) && Intrinsics.m3933a((Object) this.times, (Object) kHVideo.times) && Intrinsics.m3933a((Object) this.title, (Object) kHVideo.title) && Intrinsics.m3933a((Object) this.visits, (Object) kHVideo.visits) && Intrinsics.m3933a((Object) this.url, (Object) kHVideo.url) && Intrinsics.m3933a(this.lableList, kHVideo.lableList);
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final String getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getId() {
        return this.f30012id;
    }

    @Nullable
    public final List<KHVideoLabel> getLableList() {
        return this.lableList;
    }

    @NotNull
    public final String getTimes() {
        return this.times;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVisits() {
        return this.visits;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.channelId.hashCode() * 31) + this.cover.hashCode()) * 31) + this.createTime.hashCode()) * 31) + this.f30012id.hashCode()) * 31) + this.times.hashCode()) * 31) + this.title.hashCode()) * 31) + this.visits.hashCode()) * 31) + this.url.hashCode()) * 31;
        List<KHVideoLabel> list = this.lableList;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "KHVideo(channelId=" + this.channelId + ", cover=" + this.cover + ", createTime=" + this.createTime + ", id=" + this.f30012id + ", times=" + this.times + ", title=" + this.title + ", visits=" + this.visits + ", url=" + this.url + ", lableList=" + this.lableList + ')';
    }
}
