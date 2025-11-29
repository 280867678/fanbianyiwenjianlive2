package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFTagResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFTagResponse */
/* loaded from: classes2.dex */
public final class AVFTagResponse {
    @NotNull
    public final List<AVFTag> data;

    public AVFTagResponse(@NotNull List<AVFTag> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AVFTagResponse copy$default(AVFTagResponse aVFTagResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aVFTagResponse.data;
        }
        return aVFTagResponse.copy(list);
    }

    @NotNull
    public final List<AVFTag> component1() {
        return this.data;
    }

    @NotNull
    public final AVFTagResponse copy(@NotNull List<AVFTag> data) {
        Intrinsics.m3923c(data, "data");
        return new AVFTagResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AVFTagResponse) && Intrinsics.m3933a(this.data, ((AVFTagResponse) obj).data);
    }

    @NotNull
    public final List<AVFTag> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "AVFTagResponse(data=" + this.data + ')';
    }
}
