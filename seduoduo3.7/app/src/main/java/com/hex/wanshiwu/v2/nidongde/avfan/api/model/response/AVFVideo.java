package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.collections._Collections;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo */
/* loaded from: classes2.dex */
public final class AVFVideo {
    @NotNull
    public final List<String> coverImg;
    @NotNull

    /* renamed from: id */
    public final String f29320id;
    @Nullable
    public final List<AVFTag> tags;
    @NotNull
    public final String title;
    public final int videoId;
    @NotNull
    public final String videoUrl;

    public AVFVideo(@NotNull String id, int i, @NotNull String title, @NotNull String videoUrl, @NotNull List<String> coverImg, @Nullable List<AVFTag> list) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(coverImg, "coverImg");
        this.f29320id = id;
        this.videoId = i;
        this.title = title;
        this.videoUrl = videoUrl;
        this.coverImg = coverImg;
        this.tags = list;
    }

    public static /* synthetic */ AVFVideo copy$default(AVFVideo aVFVideo, String str, int i, String str2, String str3, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aVFVideo.f29320id;
        }
        if ((i2 & 2) != 0) {
            i = aVFVideo.videoId;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = aVFVideo.title;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = aVFVideo.videoUrl;
        }
        String str5 = str3;
        List<String> list3 = list;
        if ((i2 & 16) != 0) {
            list3 = aVFVideo.coverImg;
        }
        List list4 = list3;
        List<AVFTag> list5 = list2;
        if ((i2 & 32) != 0) {
            list5 = aVFVideo.tags;
        }
        return aVFVideo.copy(str, i3, str4, str5, list4, list5);
    }

    @NotNull
    public final String component1() {
        return this.f29320id;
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

    @NotNull
    public final List<String> component5() {
        return this.coverImg;
    }

    @Nullable
    public final List<AVFTag> component6() {
        return this.tags;
    }

    @NotNull
    public final AVFVideo copy(@NotNull String id, int i, @NotNull String title, @NotNull String videoUrl, @NotNull List<String> coverImg, @Nullable List<AVFTag> list) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(videoUrl, "videoUrl");
        Intrinsics.m3923c(coverImg, "coverImg");
        return new AVFVideo(id, i, title, videoUrl, coverImg, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFVideo)) {
            return false;
        }
        AVFVideo aVFVideo = (AVFVideo) obj;
        return Intrinsics.m3933a((Object) this.f29320id, (Object) aVFVideo.f29320id) && this.videoId == aVFVideo.videoId && Intrinsics.m3933a((Object) this.title, (Object) aVFVideo.title) && Intrinsics.m3933a((Object) this.videoUrl, (Object) aVFVideo.videoUrl) && Intrinsics.m3933a(this.coverImg, aVFVideo.coverImg) && Intrinsics.m3933a(this.tags, aVFVideo.tags);
    }

    @NotNull
    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    @NotNull
    public final String getId() {
        return this.f29320id;
    }

    @NotNull
    public final String getKw() {
        List<AVFTag> list = this.tags;
        if (list != null && (!list.isEmpty())) {
            return ((AVFTag) CollectionsJVM.m4216a((Iterable) this.tags).get(0)).getTagsTitle();
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "get()");
        return b;
    }

    @NotNull
    public final String getPlayUrl() {
        return AppConst.AVFConfig.f28755c + '/' + this.videoUrl;
    }

    @Nullable
    public final List<AVFTag> getTags() {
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
        return "LSJ_IMG:" + ((Object) AppConst.AVFConfig.f28758f) + '/' + _Collections.m4186e((List<? extends Object>) this.coverImg) + "?m=1&w=600";
    }

    @NotNull
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.videoId).hashCode();
        int hashCode2 = ((((((((this.f29320id.hashCode() * 31) + hashCode) * 31) + this.title.hashCode()) * 31) + this.videoUrl.hashCode()) * 31) + this.coverImg.hashCode()) * 31;
        List<AVFTag> list = this.tags;
        return hashCode2 + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "AVFVideo(id=" + this.f29320id + ", videoId=" + this.videoId + ", title=" + this.title + ", videoUrl=" + this.videoUrl + ", coverImg=" + this.coverImg + ", tags=" + this.tags + ')';
    }
}
