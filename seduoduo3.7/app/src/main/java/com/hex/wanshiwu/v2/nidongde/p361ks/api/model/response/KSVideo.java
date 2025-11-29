package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response;

import com.hex.wanshiwu.v2.config.RandomKeywords;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSVideo */
/* loaded from: classes2.dex */
public final class KSVideo {
    @NotNull
    public final String durationStr;
    public final boolean hasLongVideo;

    /* renamed from: id */
    public final int f30168id;
    public int is_ad;
    public final int like;
    @NotNull
    public final String playURL;
    @NotNull
    public final List<String> tags;
    @NotNull
    public final String thumbImg;
    @NotNull
    public final String title;
    @Nullable
    public final KSUser user;
    public int videoPage;

    public KSVideo(int i, @NotNull String title, int i2, @NotNull String durationStr, @NotNull List<String> tags, @NotNull String thumbImg, @NotNull String playURL, boolean z, @Nullable KSUser kSUser, int i3, int i4) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(durationStr, "durationStr");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(thumbImg, "thumbImg");
        Intrinsics.m3923c(playURL, "playURL");
        this.f30168id = i;
        this.title = title;
        this.like = i2;
        this.durationStr = durationStr;
        this.tags = tags;
        this.thumbImg = thumbImg;
        this.playURL = playURL;
        this.hasLongVideo = z;
        this.user = kSUser;
        this.videoPage = i3;
        this.is_ad = i4;
    }

    public final int component1() {
        return this.f30168id;
    }

    public final int component10() {
        return this.videoPage;
    }

    public final int component11() {
        return this.is_ad;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.like;
    }

    @NotNull
    public final String component4() {
        return this.durationStr;
    }

    @NotNull
    public final List<String> component5() {
        return this.tags;
    }

    @NotNull
    public final String component6() {
        return this.thumbImg;
    }

    @NotNull
    public final String component7() {
        return this.playURL;
    }

    public final boolean component8() {
        return this.hasLongVideo;
    }

    @Nullable
    public final KSUser component9() {
        return this.user;
    }

    @NotNull
    public final KSVideo copy(int i, @NotNull String title, int i2, @NotNull String durationStr, @NotNull List<String> tags, @NotNull String thumbImg, @NotNull String playURL, boolean z, @Nullable KSUser kSUser, int i3, int i4) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(durationStr, "durationStr");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(thumbImg, "thumbImg");
        Intrinsics.m3923c(playURL, "playURL");
        return new KSVideo(i, title, i2, durationStr, tags, thumbImg, playURL, z, kSUser, i3, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSVideo)) {
            return false;
        }
        KSVideo kSVideo = (KSVideo) obj;
        return this.f30168id == kSVideo.f30168id && Intrinsics.m3933a((Object) this.title, (Object) kSVideo.title) && this.like == kSVideo.like && Intrinsics.m3933a((Object) this.durationStr, (Object) kSVideo.durationStr) && Intrinsics.m3933a(this.tags, kSVideo.tags) && Intrinsics.m3933a((Object) this.thumbImg, (Object) kSVideo.thumbImg) && Intrinsics.m3933a((Object) this.playURL, (Object) kSVideo.playURL) && this.hasLongVideo == kSVideo.hasLongVideo && Intrinsics.m3933a(this.user, kSVideo.user) && this.videoPage == kSVideo.videoPage && this.is_ad == kSVideo.is_ad;
    }

    @NotNull
    public final String getDurationStr() {
        return this.durationStr;
    }

    public final boolean getHasLongVideo() {
        return this.hasLongVideo;
    }

    public final int getId() {
        return this.f30168id;
    }

    @NotNull
    public final String getKw() {
        if (!this.tags.isEmpty()) {
            return (String) CollectionsJVM.m4216a((Iterable) this.tags).get(0);
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "get()");
        return b;
    }

    public final int getLike() {
        return this.like;
    }

    @NotNull
    public final String getPlayURL() {
        return this.playURL;
    }

    @NotNull
    public final List<String> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getThumbImg() {
        return this.thumbImg;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final KSUser getUser() {
        return this.user;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.f30168id).hashCode();
        hashCode2 = Integer.valueOf(this.like).hashCode();
        int hashCode5 = ((((((((((((hashCode * 31) + this.title.hashCode()) * 31) + hashCode2) * 31) + this.durationStr.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.thumbImg.hashCode()) * 31) + this.playURL.hashCode()) * 31;
        boolean z = this.hasLongVideo;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = (hashCode5 + i) * 31;
        KSUser kSUser = this.user;
        int hashCode6 = kSUser == null ? 0 : kSUser.hashCode();
        hashCode3 = Integer.valueOf(this.videoPage).hashCode();
        hashCode4 = Integer.valueOf(this.is_ad).hashCode();
        return ((((i3 + hashCode6) * 31) + hashCode3) * 31) + hashCode4;
    }

    public final int is_ad() {
        return this.is_ad;
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public final void set_ad(int i) {
        this.is_ad = i;
    }

    @NotNull
    public String toString() {
        return "KSVideo(id=" + this.f30168id + ", title=" + this.title + ", like=" + this.like + ", durationStr=" + this.durationStr + ", tags=" + this.tags + ", thumbImg=" + this.thumbImg + ", playURL=" + this.playURL + ", hasLongVideo=" + this.hasLongVideo + ", user=" + this.user + ", videoPage=" + this.videoPage + ", is_ad=" + this.is_ad + ')';
    }

    public /* synthetic */ KSVideo(int i, String str, int i2, String str2, List list, String str3, String str4, boolean z, KSUser kSUser, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, str2, list, str3, str4, z, kSUser, (i5 & 512) != 0 ? -1 : i3, (i5 & 1024) != 0 ? 0 : i4);
    }
}
