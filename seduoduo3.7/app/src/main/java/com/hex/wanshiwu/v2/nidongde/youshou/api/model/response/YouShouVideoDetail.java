package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideoDetail */
/* loaded from: classes2.dex */
public final class YouShouVideoDetail {
    @NotNull
    public final YouShouVideoDetailContent video;

    public YouShouVideoDetail(@NotNull YouShouVideoDetailContent video) {
        Intrinsics.m3923c(video, "video");
        this.video = video;
    }

    public static /* synthetic */ YouShouVideoDetail copy$default(YouShouVideoDetail youShouVideoDetail, YouShouVideoDetailContent youShouVideoDetailContent, int i, Object obj) {
        if ((i & 1) != 0) {
            youShouVideoDetailContent = youShouVideoDetail.video;
        }
        return youShouVideoDetail.copy(youShouVideoDetailContent);
    }

    @NotNull
    public final YouShouVideoDetailContent component1() {
        return this.video;
    }

    @NotNull
    public final YouShouVideoDetail copy(@NotNull YouShouVideoDetailContent video) {
        Intrinsics.m3923c(video, "video");
        return new YouShouVideoDetail(video);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YouShouVideoDetail) && Intrinsics.m3933a(this.video, ((YouShouVideoDetail) obj).video);
    }

    @NotNull
    public final YouShouVideoDetailContent getVideo() {
        return this.video;
    }

    public int hashCode() {
        return this.video.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouVideoDetail(video=" + this.video + ')';
    }
}
