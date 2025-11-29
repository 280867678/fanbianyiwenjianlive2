package com.hex.wanshiwu.v2.nidongde.zyd.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDSimilarRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDSimilarRequest */
/* loaded from: classes2.dex */
public final class ZYDSimilarRequest extends ZYDBaseRequest {
    @NotNull
    public final String video_id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDSimilarRequest(@NotNull String video_id) {
        super(null, 1, null);
        Intrinsics.m3923c(video_id, "video_id");
        this.video_id = video_id;
    }

    public static /* synthetic */ ZYDSimilarRequest copy$default(ZYDSimilarRequest zYDSimilarRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDSimilarRequest.video_id;
        }
        return zYDSimilarRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.video_id;
    }

    @NotNull
    public final ZYDSimilarRequest copy(@NotNull String video_id) {
        Intrinsics.m3923c(video_id, "video_id");
        return new ZYDSimilarRequest(video_id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDSimilarRequest) && Intrinsics.m3933a((Object) this.video_id, (Object) ((ZYDSimilarRequest) obj).video_id);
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
        return "ZYDSimilarRequest(video_id=" + this.video_id + ')';
    }
}
