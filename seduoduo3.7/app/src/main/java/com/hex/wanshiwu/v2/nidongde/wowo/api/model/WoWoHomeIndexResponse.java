package com.hex.wanshiwu.v2.nidongde.wowo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoHomeIndexResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoHomeIndexResponse */
/* loaded from: classes2.dex */
public final class WoWoHomeIndexResponse {
    @NotNull
    public final WoWoIndexData data;

    public WoWoHomeIndexResponse(@NotNull WoWoIndexData data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    public static /* synthetic */ WoWoHomeIndexResponse copy$default(WoWoHomeIndexResponse woWoHomeIndexResponse, WoWoIndexData woWoIndexData, int i, Object obj) {
        if ((i & 1) != 0) {
            woWoIndexData = woWoHomeIndexResponse.data;
        }
        return woWoHomeIndexResponse.copy(woWoIndexData);
    }

    @NotNull
    public final WoWoIndexData component1() {
        return this.data;
    }

    @NotNull
    public final WoWoHomeIndexResponse copy(@NotNull WoWoIndexData data) {
        Intrinsics.m3923c(data, "data");
        return new WoWoHomeIndexResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WoWoHomeIndexResponse) && Intrinsics.m3933a(this.data, ((WoWoHomeIndexResponse) obj).data);
    }

    @NotNull
    public final WoWoIndexData getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "WoWoHomeIndexResponse(data=" + this.data + ')';
    }
}
