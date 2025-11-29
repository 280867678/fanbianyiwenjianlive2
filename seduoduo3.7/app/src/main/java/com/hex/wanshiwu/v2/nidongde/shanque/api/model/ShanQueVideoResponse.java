package com.hex.wanshiwu.v2.nidongde.shanque.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueVideoResponse */
/* loaded from: classes2.dex */
public final class ShanQueVideoResponse {
    @NotNull
    public final ShanQueData data;

    public ShanQueVideoResponse(@NotNull ShanQueData data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    public static /* synthetic */ ShanQueVideoResponse copy$default(ShanQueVideoResponse shanQueVideoResponse, ShanQueData shanQueData, int i, Object obj) {
        if ((i & 1) != 0) {
            shanQueData = shanQueVideoResponse.data;
        }
        return shanQueVideoResponse.copy(shanQueData);
    }

    @NotNull
    public final ShanQueData component1() {
        return this.data;
    }

    @NotNull
    public final ShanQueVideoResponse copy(@NotNull ShanQueData data) {
        Intrinsics.m3923c(data, "data");
        return new ShanQueVideoResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShanQueVideoResponse) && Intrinsics.m3933a(this.data, ((ShanQueVideoResponse) obj).data);
    }

    @NotNull
    public final ShanQueData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShanQueVideoResponse(data=" + this.data + ')';
    }
}
