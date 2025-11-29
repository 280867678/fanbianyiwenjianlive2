package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTV2NavInfoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTV2NavInfoResponse */
/* loaded from: classes2.dex */
public final class MTV2NavInfoResponse {
    @SerializedName("class")
    @NotNull
    public final List<MTV2NavInfo> navInfo;

    public MTV2NavInfoResponse(@NotNull List<MTV2NavInfo> navInfo) {
        Intrinsics.m3923c(navInfo, "navInfo");
        this.navInfo = navInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTV2NavInfoResponse copy$default(MTV2NavInfoResponse mTV2NavInfoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mTV2NavInfoResponse.navInfo;
        }
        return mTV2NavInfoResponse.copy(list);
    }

    @NotNull
    public final List<MTV2NavInfo> component1() {
        return this.navInfo;
    }

    @NotNull
    public final MTV2NavInfoResponse copy(@NotNull List<MTV2NavInfo> navInfo) {
        Intrinsics.m3923c(navInfo, "navInfo");
        return new MTV2NavInfoResponse(navInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MTV2NavInfoResponse) && Intrinsics.m3933a(this.navInfo, ((MTV2NavInfoResponse) obj).navInfo);
    }

    @NotNull
    public final List<MTV2NavInfo> getNavInfo() {
        return this.navInfo;
    }

    public int hashCode() {
        return this.navInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "MTV2NavInfoResponse(navInfo=" + this.navInfo + ')';
    }
}
