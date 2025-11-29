package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.collections._Collections;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo */
/* loaded from: classes2.dex */
public final class LSJVideo {
    @NotNull
    public final List<String> coverImg;
    public final int fakeLikes;
    @NotNull

    /* renamed from: id */
    public final String f30453id;
    @Nullable
    public final List<String> tagTitles;
    @NotNull
    public final List<Integer> tags;
    @NotNull
    public final String title;
    public final int videoId;
    @NotNull
    public final String videoUrl;

    public LSJVideo(@NotNull String id, int i, @NotNull String title, @NotNull String videoUrl, int i2, @NotNull List<String> coverImg, @Nullable List<String> list, @NotNull List<Integer> tags) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(coverImg, "coverImg");
        Intrinsics.m3923c(tags, "tags");
        this.f30453id = id;
        this.videoId = i;
        this.title = title;
        this.videoUrl = videoUrl;
        this.fakeLikes = i2;
        this.coverImg = coverImg;
        this.tagTitles = list;
        this.tags = tags;
    }

    @NotNull
    public final String component1() {
        return this.f30453id;
    }

    public final int component2() {
        return this.videoId;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.videoUrl;
    }

    public final int component5() {
        return this.fakeLikes;
    }

    @NotNull
    public final List<String> component6() {
        return this.coverImg;
    }

    @Nullable
    public final List<String> component7() {
        return this.tagTitles;
    }

    @NotNull
    public final List<Integer> component8() {
        return this.tags;
    }

    @NotNull
    public final LSJVideo copy(@NotNull String id, int i, @NotNull String title, @NotNull String videoUrl, int i2, @NotNull List<String> coverImg, @Nullable List<String> list, @NotNull List<Integer> tags) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(coverImg, "coverImg");
        Intrinsics.m3923c(tags, "tags");
        return new LSJVideo(id, i, title, videoUrl, i2, coverImg, list, tags);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJVideo)) {
            return false;
        }
        LSJVideo lSJVideo = (LSJVideo) obj;
        return Intrinsics.m3933a((Object) this.f30453id, (Object) lSJVideo.f30453id) && this.videoId == lSJVideo.videoId && Intrinsics.m3933a((Object) this.title, (Object) lSJVideo.title) && Intrinsics.m3933a((Object) this.videoUrl, (Object) lSJVideo.videoUrl) && this.fakeLikes == lSJVideo.fakeLikes && Intrinsics.m3933a(this.coverImg, lSJVideo.coverImg) && Intrinsics.m3933a(this.tagTitles, lSJVideo.tagTitles) && Intrinsics.m3933a(this.tags, lSJVideo.tags);
    }

    @NotNull
    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final int getFakeLikes() {
        return this.fakeLikes;
    }

    @NotNull
    public final String getId() {
        return this.f30453id;
    }

    @NotNull
    public final String getKw() {
        List<String> list = this.tagTitles;
        if (list != null && (!list.isEmpty())) {
            return (String) CollectionsJVM.m4216a((Iterable) this.tagTitles).get(0);
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "get()");
        return b;
    }

    @NotNull
    public final String getPlayUrl() {
        return AppConst.LSJConfig.m14670a() + "/api/m3u8/decode?path=" + this.videoUrl;
    }

    @Nullable
    public final List<String> getTagTitles() {
        return this.tagTitles;
    }

    @NotNull
    public final List<Integer> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    @NotNull
    public final String getVideoImg() {
        return "LSJ_IMG:" + ((Object) AppConst.LSJConfig.f28820e) + '/' + _Collections.m4186e((List<? extends Object>) this.coverImg) + "?m=1&w=600";
    }

    @NotNull
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.videoId).hashCode();
        hashCode2 = Integer.valueOf(this.fakeLikes).hashCode();
        int hashCode3 = ((((((((((this.f30453id.hashCode() * 31) + hashCode) * 31) + this.title.hashCode()) * 31) + this.videoUrl.hashCode()) * 31) + hashCode2) * 31) + this.coverImg.hashCode()) * 31;
        List<String> list = this.tagTitles;
        return ((hashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.tags.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJVideo(id=" + this.f30453id + ", videoId=" + this.videoId + ", title=" + this.title + ", videoUrl=" + this.videoUrl + ", fakeLikes=" + this.fakeLikes + ", coverImg=" + this.coverImg + ", tagTitles=" + this.tagTitles + ", tags=" + this.tags + ')';
    }
}
