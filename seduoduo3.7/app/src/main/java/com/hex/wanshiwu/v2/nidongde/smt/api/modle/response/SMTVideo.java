package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import com.hex.wanshiwu.v2.config.RandomKeywords;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo */
/* loaded from: classes2.dex */
public final class SMTVideo {
    public final int coins;
    @NotNull
    public final String cover;
    @NotNull
    public final String cover_thumb_full;
    @NotNull
    public final String duration_str;

    /* renamed from: id */
    public final int f31320id;
    @NotNull
    public final String play_url;
    @NotNull
    public final String score;
    @NotNull
    public final String source_m3u8;
    @NotNull
    public final List<String> tags_list;
    @NotNull
    public final String title;

    public SMTVideo(int i, @NotNull String title, @NotNull String duration_str, @NotNull String cover, @NotNull String cover_thumb_full, @NotNull List<String> tags_list, @NotNull String score, @NotNull String source_m3u8, @NotNull String play_url, int i2) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(duration_str, "duration_str");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(cover_thumb_full, "cover_thumb_full");
        Intrinsics.m3923c(tags_list, "tags_list");
        Intrinsics.m3923c(score, "score");
        Intrinsics.m3923c(source_m3u8, "source_m3u8");
        Intrinsics.m3923c(play_url, "play_url");
        this.f31320id = i;
        this.title = title;
        this.duration_str = duration_str;
        this.cover = cover;
        this.cover_thumb_full = cover_thumb_full;
        this.tags_list = tags_list;
        this.score = score;
        this.source_m3u8 = source_m3u8;
        this.play_url = play_url;
        this.coins = i2;
    }

    public final int component1() {
        return this.f31320id;
    }

    public final int component10() {
        return this.coins;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.duration_str;
    }

    @NotNull
    public final String component4() {
        return this.cover;
    }

    @NotNull
    public final String component5() {
        return this.cover_thumb_full;
    }

    @NotNull
    public final List<String> component6() {
        return this.tags_list;
    }

    @NotNull
    public final String component7() {
        return this.score;
    }

    @NotNull
    public final String component8() {
        return this.source_m3u8;
    }

    @NotNull
    public final String component9() {
        return this.play_url;
    }

    @NotNull
    public final SMTVideo copy(int i, @NotNull String title, @NotNull String duration_str, @NotNull String cover, @NotNull String cover_thumb_full, @NotNull List<String> tags_list, @NotNull String score, @NotNull String source_m3u8, @NotNull String play_url, int i2) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(duration_str, "duration_str");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(cover_thumb_full, "cover_thumb_full");
        Intrinsics.m3923c(tags_list, "tags_list");
        Intrinsics.m3923c(score, "score");
        Intrinsics.m3923c(source_m3u8, "source_m3u8");
        Intrinsics.m3923c(play_url, "play_url");
        return new SMTVideo(i, title, duration_str, cover, cover_thumb_full, tags_list, score, source_m3u8, play_url, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTVideo)) {
            return false;
        }
        SMTVideo sMTVideo = (SMTVideo) obj;
        return this.f31320id == sMTVideo.f31320id && Intrinsics.m3933a((Object) this.title, (Object) sMTVideo.title) && Intrinsics.m3933a((Object) this.duration_str, (Object) sMTVideo.duration_str) && Intrinsics.m3933a((Object) this.cover, (Object) sMTVideo.cover) && Intrinsics.m3933a((Object) this.cover_thumb_full, (Object) sMTVideo.cover_thumb_full) && Intrinsics.m3933a(this.tags_list, sMTVideo.tags_list) && Intrinsics.m3933a((Object) this.score, (Object) sMTVideo.score) && Intrinsics.m3933a((Object) this.source_m3u8, (Object) sMTVideo.source_m3u8) && Intrinsics.m3933a((Object) this.play_url, (Object) sMTVideo.play_url) && this.coins == sMTVideo.coins;
    }

    public final boolean getCanPlay() {
        return this.coins == 0;
    }

    public final int getCoins() {
        return this.coins;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final String getCover_thumb_full() {
        return this.cover_thumb_full;
    }

    @NotNull
    public final String getDuration_str() {
        return this.duration_str;
    }

    public final int getId() {
        return this.f31320id;
    }

    @NotNull
    public final String getKw() {
        if (!this.tags_list.isEmpty()) {
            return (String) CollectionsJVM.m4216a((Iterable) this.tags_list).get(0);
        }
        String b = RandomKeywords.m14654b();
        Intrinsics.m3926b(b, "get()");
        return b;
    }

    @NotNull
    public final String getPlay_url() {
        return this.play_url;
    }

    @NotNull
    public final String getScore() {
        return this.score;
    }

    @NotNull
    public final String getSource_m3u8() {
        return this.source_m3u8;
    }

    @NotNull
    public final List<String> getTags_list() {
        return this.tags_list;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31320id).hashCode();
        hashCode2 = Integer.valueOf(this.coins).hashCode();
        return (((((((((((((((((hashCode * 31) + this.title.hashCode()) * 31) + this.duration_str.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.cover_thumb_full.hashCode()) * 31) + this.tags_list.hashCode()) * 31) + this.score.hashCode()) * 31) + this.source_m3u8.hashCode()) * 31) + this.play_url.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "SMTVideo(id=" + this.f31320id + ", title=" + this.title + ", duration_str=" + this.duration_str + ", cover=" + this.cover + ", cover_thumb_full=" + this.cover_thumb_full + ", tags_list=" + this.tags_list + ", score=" + this.score + ", source_m3u8=" + this.source_m3u8 + ", play_url=" + this.play_url + ", coins=" + this.coins + ')';
    }
}
