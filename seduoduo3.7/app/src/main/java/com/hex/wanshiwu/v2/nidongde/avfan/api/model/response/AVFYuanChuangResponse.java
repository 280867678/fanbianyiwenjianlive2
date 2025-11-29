package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFYuanChuangResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangResponse */
/* loaded from: classes2.dex */
public final class AVFYuanChuangResponse {
    @NotNull
    public final List<AVFYuanChuangModel> data;

    public AVFYuanChuangResponse(@NotNull List<AVFYuanChuangModel> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFYuanChuangResponse copy$default(AVFYuanChuangResponse aVFYuanChuangResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFYuanChuangResponse.data;
        }
        return aVFYuanChuangResponse.copy(list);
    }

    @NotNull
    public final List<AVFYuanChuangModel> component1() {
        return this.data;
    }

    @NotNull
    public final AVFYuanChuangResponse copy(@NotNull List<AVFYuanChuangModel> data) {
        Intrinsics.m3923c(data, "data");
        return new AVFYuanChuangResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFYuanChuangResponse) && Intrinsics.m3933a(this.data, ((AVFYuanChuangResponse) obj).data);
    }

    @NotNull
    public final List<AVFYuanChuangModel> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "AVFYuanChuangResponse(data=" + this.data + ')';
    }
}
