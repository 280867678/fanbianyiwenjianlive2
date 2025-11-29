package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDSimilarVideosRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSimilarVideosRequest */
/* loaded from: classes2.dex */
public final class ZYDSimilarVideosRequest {
    @NotNull
    public final String video_id;

    public ZYDSimilarVideosRequest(@NotNull String video_id) {
        Intrinsics.m3923c(video_id, "video_id");
        this.video_id = video_id;
    }

    public static /* synthetic */ ZYDSimilarVideosRequest copy$default(ZYDSimilarVideosRequest zYDSimilarVideosRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDSimilarVideosRequest.video_id;
        }
        return zYDSimilarVideosRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.video_id;
    }

    @NotNull
    public final ZYDSimilarVideosRequest copy(@NotNull String video_id) {
        Intrinsics.m3923c(video_id, "video_id");
        return new ZYDSimilarVideosRequest(video_id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDSimilarVideosRequest) && Intrinsics.m3933a((Object) this.video_id, (Object) ((ZYDSimilarVideosRequest) obj).video_id);
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    public int hashCode() {
        return this.video_id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDSimilarVideosRequest(video_id=" + this.video_id + ')';
    }
}
