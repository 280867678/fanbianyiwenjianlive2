package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.detail.WoWoDetailResponse */
/* loaded from: classes2.dex */
public final class WoWoDetailResponse {
    @NotNull
    public final WoWoDetailData data;

    public WoWoDetailResponse(@NotNull WoWoDetailData data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    public static /* synthetic */ WoWoDetailResponse copy$default(WoWoDetailResponse woWoDetailResponse, WoWoDetailData woWoDetailData, int i, Object obj) {
        if ((i & 1) != 0) {
            woWoDetailData = woWoDetailResponse.data;
        }
        return woWoDetailResponse.copy(woWoDetailData);
    }

    @NotNull
    public final WoWoDetailData component1() {
        return this.data;
    }

    @NotNull
    public final WoWoDetailResponse copy(@NotNull WoWoDetailData data) {
        Intrinsics.m3923c(data, "data");
        return new WoWoDetailResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WoWoDetailResponse) && Intrinsics.m3933a(this.data, ((WoWoDetailResponse) obj).data);
    }

    @NotNull
    public final WoWoDetailData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "WoWoDetailResponse(data=" + this.data + ')';
    }
}
