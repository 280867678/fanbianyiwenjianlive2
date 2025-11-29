package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGVideo */
/* loaded from: classes2.dex */
public final class HGVideo {
    @NotNull
    public final HGVideoAddress address;
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f29863id;
    @NotNull
    public final String jCover;
    @NotNull
    public final String jThumbnail;
    @NotNull
    public final String mins;
    @NotNull
    public final String movName;
    public final int movPackageId;
    @NotNull
    public final String movScore;
    public final int playCnt;
    @NotNull
    public final String thumbnail;
    public final int vipFlag;

    public HGVideo(int i, @NotNull String cover, @NotNull String jCover, @NotNull String thumbnail, @NotNull String jThumbnail, int i2, @NotNull String movName, int i3, @NotNull HGVideoAddress address, @NotNull String mins, @NotNull String movScore, int i4) {
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(jCover, "jCover");
        Intrinsics.m3923c(thumbnail, "thumbnail");
        Intrinsics.m3923c(jThumbnail, "jThumbnail");
        Intrinsics.m3923c(movName, "movName");
        Intrinsics.m3923c(address, "address");
        Intrinsics.m3923c(mins, "mins");
        Intrinsics.m3923c(movScore, "movScore");
        this.f29863id = i;
        this.cover = cover;
        this.jCover = jCover;
        this.thumbnail = thumbnail;
        this.jThumbnail = jThumbnail;
        this.playCnt = i2;
        this.movName = movName;
        this.vipFlag = i3;
        this.address = address;
        this.mins = mins;
        this.movScore = movScore;
        this.movPackageId = i4;
    }

    public final int component1() {
        return this.f29863id;
    }

    @NotNull
    public final String component10() {
        return this.mins;
    }

    @NotNull
    public final String component11() {
        return this.movScore;
    }

    public final int component12() {
        return this.movPackageId;
    }

    @NotNull
    public final String component2() {
        return this.cover;
    }

    @NotNull
    public final String component3() {
        return this.jCover;
    }

    @NotNull
    public final String component4() {
        return this.thumbnail;
    }

    @NotNull
    public final String component5() {
        return this.jThumbnail;
    }

    public final int component6() {
        return this.playCnt;
    }

    @NotNull
    public final String component7() {
        return this.movName;
    }

    public final int component8() {
        return this.vipFlag;
    }

    @NotNull
    public final HGVideoAddress component9() {
        return this.address;
    }

    @NotNull
    public final HGVideo copy(int i, @NotNull String cover, @NotNull String jCover, @NotNull String thumbnail, @NotNull String jThumbnail, int i2, @NotNull String movName, int i3, @NotNull HGVideoAddress address, @NotNull String mins, @NotNull String movScore, int i4) {
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(jCover, "jCover");
        Intrinsics.m3923c(thumbnail, "thumbnail");
        Intrinsics.m3923c(jThumbnail, "jThumbnail");
        Intrinsics.m3923c(movName, "movName");
        Intrinsics.m3923c(address, "address");
        Intrinsics.m3923c(mins, "mins");
        Intrinsics.m3923c(movScore, "movScore");
        return new HGVideo(i, cover, jCover, thumbnail, jThumbnail, i2, movName, i3, address, mins, movScore, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGVideo)) {
            return false;
        }
        HGVideo hGVideo = (HGVideo) obj;
        return this.f29863id == hGVideo.f29863id && Intrinsics.m3933a((Object) this.cover, (Object) hGVideo.cover) && Intrinsics.m3933a((Object) this.jCover, (Object) hGVideo.jCover) && Intrinsics.m3933a((Object) this.thumbnail, (Object) hGVideo.thumbnail) && Intrinsics.m3933a((Object) this.jThumbnail, (Object) hGVideo.jThumbnail) && this.playCnt == hGVideo.playCnt && Intrinsics.m3933a((Object) this.movName, (Object) hGVideo.movName) && this.vipFlag == hGVideo.vipFlag && Intrinsics.m3933a(this.address, hGVideo.address) && Intrinsics.m3933a((Object) this.mins, (Object) hGVideo.mins) && Intrinsics.m3933a((Object) this.movScore, (Object) hGVideo.movScore) && this.movPackageId == hGVideo.movPackageId;
    }

    @NotNull
    public final HGVideoAddress getAddress() {
        return this.address;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f29863id;
    }

    @NotNull
    public final String getJCover() {
        return this.jCover;
    }

    @NotNull
    public final String getJThumbnail() {
        return this.jThumbnail;
    }

    @NotNull
    public final String getMins() {
        return this.mins;
    }

    @NotNull
    public final String getMovName() {
        return this.movName;
    }

    public final int getMovPackageId() {
        return this.movPackageId;
    }

    @NotNull
    public final String getMovScore() {
        return this.movScore;
    }

    public final int getPlayCnt() {
        return this.playCnt;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int getVipFlag() {
        return this.vipFlag;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.f29863id).hashCode();
        hashCode2 = Integer.valueOf(this.playCnt).hashCode();
        hashCode3 = Integer.valueOf(this.vipFlag).hashCode();
        hashCode4 = Integer.valueOf(this.movPackageId).hashCode();
        return (((((((((((((((((((((hashCode * 31) + this.cover.hashCode()) * 31) + this.jCover.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.jThumbnail.hashCode()) * 31) + hashCode2) * 31) + this.movName.hashCode()) * 31) + hashCode3) * 31) + this.address.hashCode()) * 31) + this.mins.hashCode()) * 31) + this.movScore.hashCode()) * 31) + hashCode4;
    }

    @NotNull
    public String toString() {
        return "HGVideo(id=" + this.f29863id + ", cover=" + this.cover + ", jCover=" + this.jCover + ", thumbnail=" + this.thumbnail + ", jThumbnail=" + this.jThumbnail + ", playCnt=" + this.playCnt + ", movName=" + this.movName + ", vipFlag=" + this.vipFlag + ", address=" + this.address + ", mins=" + this.mins + ", movScore=" + this.movScore + ", movPackageId=" + this.movPackageId + ')';
    }
}
