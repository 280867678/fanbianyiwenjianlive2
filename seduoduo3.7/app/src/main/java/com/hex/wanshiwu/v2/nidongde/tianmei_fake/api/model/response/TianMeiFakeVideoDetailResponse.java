package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeVideoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideoDetailResponse */
/* loaded from: classes2.dex */
public final class TianMeiFakeVideoDetailResponse {
    @NotNull
    public final TianMeiFakeVideo video;

    public TianMeiFakeVideoDetailResponse(@NotNull TianMeiFakeVideo video) {
        Intrinsics.m3923c(video, "video");
        this.video = video;
    }

    public static /* synthetic */ TianMeiFakeVideoDetailResponse copy$default(TianMeiFakeVideoDetailResponse tianMeiFakeVideoDetailResponse, TianMeiFakeVideo tianMeiFakeVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            tianMeiFakeVideo = tianMeiFakeVideoDetailResponse.video;
        }
        return tianMeiFakeVideoDetailResponse.copy(tianMeiFakeVideo);
    }

    @NotNull
    public final TianMeiFakeVideo component1() {
        return this.video;
    }

    @NotNull
    public final TianMeiFakeVideoDetailResponse copy(@NotNull TianMeiFakeVideo video) {
        Intrinsics.m3923c(video, "video");
        return new TianMeiFakeVideoDetailResponse(video);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeVideoDetailResponse) && Intrinsics.m3933a(this.video, ((TianMeiFakeVideoDetailResponse) obj).video);
    }

    @NotNull
    public final TianMeiFakeVideo getVideo() {
        return this.video;
    }

    public int hashCode() {
        return this.video.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeVideoDetailResponse(video=" + this.video + ')';
    }
}
