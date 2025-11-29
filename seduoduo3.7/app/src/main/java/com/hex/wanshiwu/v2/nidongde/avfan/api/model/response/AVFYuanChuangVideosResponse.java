package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFYuanChuangVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponse */
/* loaded from: classes2.dex */
public final class AVFYuanChuangVideosResponse {
    @NotNull
    public final List<AVFVideo> list;

    public AVFYuanChuangVideosResponse(@NotNull List<AVFVideo> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFYuanChuangVideosResponse copy$default(AVFYuanChuangVideosResponse aVFYuanChuangVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFYuanChuangVideosResponse.list;
        }
        return aVFYuanChuangVideosResponse.copy(list);
    }

    @NotNull
    public final List<AVFVideo> component1() {
        return this.list;
    }

    @NotNull
    public final AVFYuanChuangVideosResponse copy(@NotNull List<AVFVideo> list) {
        Intrinsics.m3923c(list, "list");
        return new AVFYuanChuangVideosResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFYuanChuangVideosResponse) && Intrinsics.m3933a(this.list, ((AVFYuanChuangVideosResponse) obj).list);
    }

    @NotNull
    public final List<AVFVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "AVFYuanChuangVideosResponse(list=" + this.list + ')';
    }
}
