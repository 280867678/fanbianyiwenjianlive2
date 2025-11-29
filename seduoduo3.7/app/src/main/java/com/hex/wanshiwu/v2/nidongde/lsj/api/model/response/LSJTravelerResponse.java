package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJTravelerResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJTravelerResponse */
/* loaded from: classes2.dex */
public final class LSJTravelerResponse {
    @NotNull
    public final LSJUserInfo data;

    public LSJTravelerResponse(@NotNull LSJUserInfo data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    public static /* synthetic */ LSJTravelerResponse copy$default(LSJTravelerResponse lSJTravelerResponse, LSJUserInfo lSJUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            lSJUserInfo = lSJTravelerResponse.data;
        }
        return lSJTravelerResponse.copy(lSJUserInfo);
    }

    @NotNull
    public final LSJUserInfo component1() {
        return this.data;
    }

    @NotNull
    public final LSJTravelerResponse copy(@NotNull LSJUserInfo data) {
        Intrinsics.m3923c(data, "data");
        return new LSJTravelerResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJTravelerResponse) && Intrinsics.m3933a(this.data, ((LSJTravelerResponse) obj).data);
    }

    @NotNull
    public final LSJUserInfo getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJTravelerResponse(data=" + this.data + ')';
    }
}
