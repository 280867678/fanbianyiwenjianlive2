package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetailInfo */
/* loaded from: classes2.dex */
public final class NingMengVideoDetailInfo {
    @NotNull
    public final String playUrl;
    @NotNull
    public final String vId;
    @NotNull
    public final String vTitle;

    public NingMengVideoDetailInfo(@NotNull String playUrl, @NotNull String vId, @NotNull String vTitle) {
        Intrinsics.m3923c(playUrl, "playUrl");
        Intrinsics.m3923c(vId, "vId");
        Intrinsics.m3923c(vTitle, "vTitle");
        this.playUrl = playUrl;
        this.vId = vId;
        this.vTitle = vTitle;
    }

    public static /* synthetic */ NingMengVideoDetailInfo copy$default(NingMengVideoDetailInfo ningMengVideoDetailInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ningMengVideoDetailInfo.playUrl;
        }
        if ((i & 2) != 0) {
            str2 = ningMengVideoDetailInfo.vId;
        }
        if ((i & 4) != 0) {
            str3 = ningMengVideoDetailInfo.vTitle;
        }
        return ningMengVideoDetailInfo.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.playUrl;
    }

    @NotNull
    public final String component2() {
        return this.vId;
    }

    @NotNull
    public final String component3() {
        return this.vTitle;
    }

    @NotNull
    public final NingMengVideoDetailInfo copy(@NotNull String playUrl, @NotNull String vId, @NotNull String vTitle) {
        Intrinsics.m3923c(playUrl, "playUrl");
        Intrinsics.m3923c(vId, "vId");
        Intrinsics.m3923c(vTitle, "vTitle");
        return new NingMengVideoDetailInfo(playUrl, vId, vTitle);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengVideoDetailInfo)) {
            return false;
        }
        NingMengVideoDetailInfo ningMengVideoDetailInfo = (NingMengVideoDetailInfo) obj;
        return Intrinsics.m3933a((Object) this.playUrl, (Object) ningMengVideoDetailInfo.playUrl) && Intrinsics.m3933a((Object) this.vId, (Object) ningMengVideoDetailInfo.vId) && Intrinsics.m3933a((Object) this.vTitle, (Object) ningMengVideoDetailInfo.vTitle);
    }

    @NotNull
    public final String getPlayUrl() {
        return this.playUrl;
    }

    @NotNull
    public final String getVId() {
        return this.vId;
    }

    @NotNull
    public final String getVTitle() {
        return this.vTitle;
    }

    public int hashCode() {
        return (((this.playUrl.hashCode() * 31) + this.vId.hashCode()) * 31) + this.vTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "NingMengVideoDetailInfo(playUrl=" + this.playUrl + ", vId=" + this.vId + ", vTitle=" + this.vTitle + ')';
    }
}
