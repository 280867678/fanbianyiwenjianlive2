package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQRelateVideoRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.request.WQSQRelateVideoRequest */
/* loaded from: classes2.dex */
public final class WQSQRelateVideoRequest {
    @NotNull
    public final String type;
    @NotNull
    public final String video_id;

    public WQSQRelateVideoRequest(@NotNull String type, @NotNull String video_id) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(video_id, "video_id");
        this.type = type;
        this.video_id = video_id;
    }

    public static /* synthetic */ WQSQRelateVideoRequest copy$default(WQSQRelateVideoRequest wQSQRelateVideoRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQRelateVideoRequest.type;
        }
        if ((i & 2) != 0) {
            str2 = wQSQRelateVideoRequest.video_id;
        }
        return wQSQRelateVideoRequest.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.video_id;
    }

    @NotNull
    public final WQSQRelateVideoRequest copy(@NotNull String type, @NotNull String video_id) {
        Intrinsics.m3923c(type, "type");
        Intrinsics.m3923c(video_id, "video_id");
        return new WQSQRelateVideoRequest(type, video_id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQRelateVideoRequest)) {
            return false;
        }
        WQSQRelateVideoRequest wQSQRelateVideoRequest = (WQSQRelateVideoRequest) obj;
        return Intrinsics.m3933a((Object) this.type, (Object) wQSQRelateVideoRequest.type) && Intrinsics.m3933a((Object) this.video_id, (Object) wQSQRelateVideoRequest.video_id);
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.video_id.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQRelateVideoRequest(type=" + this.type + ", video_id=" + this.video_id + ')';
    }

    public /* synthetic */ WQSQRelateVideoRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "0" : str, str2);
    }
}
