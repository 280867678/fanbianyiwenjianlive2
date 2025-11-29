package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiVideoDetailRecommendResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse */
/* loaded from: classes2.dex */
public final class TianMeiVideoDetailRecommendResponse {
    @NotNull
    public final List<TianMeiFakeVideo> videos;

    public TianMeiVideoDetailRecommendResponse(@NotNull List<TianMeiFakeVideo> videos) {
        Intrinsics.m3923c(videos, "videos");
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiVideoDetailRecommendResponse copy$default(TianMeiVideoDetailRecommendResponse tianMeiVideoDetailRecommendResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiVideoDetailRecommendResponse.videos;
        }
        return tianMeiVideoDetailRecommendResponse.copy(list);
    }

    @NotNull
    public final List<TianMeiFakeVideo> component1() {
        return this.videos;
    }

    @NotNull
    public final TianMeiVideoDetailRecommendResponse copy(@NotNull List<TianMeiFakeVideo> videos) {
        Intrinsics.m3923c(videos, "videos");
        return new TianMeiVideoDetailRecommendResponse(videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiVideoDetailRecommendResponse) && Intrinsics.m3933a(this.videos, ((TianMeiVideoDetailRecommendResponse) obj).videos);
    }

    @NotNull
    public final List<TianMeiFakeVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiVideoDetailRecommendResponse(videos=" + this.videos + ')';
    }
}
