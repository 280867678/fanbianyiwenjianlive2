package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetail */
/* loaded from: classes2.dex */
public final class NingMengVideoDetail {
    @NotNull
    public final NingMengVideoDetailInfo videoInfo;

    public NingMengVideoDetail(@NotNull NingMengVideoDetailInfo videoInfo) {
        Intrinsics.m3923c(videoInfo, "videoInfo");
        this.videoInfo = videoInfo;
    }

    public static /* synthetic */ NingMengVideoDetail copy$default(NingMengVideoDetail ningMengVideoDetail, NingMengVideoDetailInfo ningMengVideoDetailInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            ningMengVideoDetailInfo = ningMengVideoDetail.videoInfo;
        }
        return ningMengVideoDetail.copy(ningMengVideoDetailInfo);
    }

    @NotNull
    public final NingMengVideoDetailInfo component1() {
        return this.videoInfo;
    }

    @NotNull
    public final NingMengVideoDetail copy(@NotNull NingMengVideoDetailInfo videoInfo) {
        Intrinsics.m3923c(videoInfo, "videoInfo");
        return new NingMengVideoDetail(videoInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NingMengVideoDetail) && Intrinsics.m3933a(this.videoInfo, ((NingMengVideoDetail) obj).videoInfo);
    }

    @NotNull
    public final NingMengVideoDetailInfo getVideoInfo() {
        return this.videoInfo;
    }

    public int hashCode() {
        return this.videoInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "NingMengVideoDetail(videoInfo=" + this.videoInfo + ')';
    }
}
