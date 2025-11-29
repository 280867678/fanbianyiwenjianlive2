package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFCommonVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponse */
/* loaded from: classes2.dex */
public final class AVFCommonVideosResponse {
    @NotNull
    public final List<AVFVideo> data;

    public AVFCommonVideosResponse(@NotNull List<AVFVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFCommonVideosResponse copy$default(AVFCommonVideosResponse aVFCommonVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFCommonVideosResponse.data;
        }
        return aVFCommonVideosResponse.copy(list);
    }

    @NotNull
    public final List<AVFVideo> component1() {
        return this.data;
    }

    @NotNull
    public final AVFCommonVideosResponse copy(@NotNull List<AVFVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new AVFCommonVideosResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFCommonVideosResponse) && Intrinsics.m3933a(this.data, ((AVFCommonVideosResponse) obj).data);
    }

    @NotNull
    public final List<AVFVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "AVFCommonVideosResponse(data=" + this.data + ')';
    }
}
