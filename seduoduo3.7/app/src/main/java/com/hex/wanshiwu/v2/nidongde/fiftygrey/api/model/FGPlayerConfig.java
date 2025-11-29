package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGToken.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGPlayerConfig */
/* loaded from: classes2.dex */
public final class FGPlayerConfig {
    @NotNull
    public final String refer;
    @NotNull
    public final String x_auth;

    public FGPlayerConfig(@NotNull String x_auth, @NotNull String refer) {
        Intrinsics.m3923c(x_auth, "x_auth");
        Intrinsics.m3923c(refer, "refer");
        this.x_auth = x_auth;
        this.refer = refer;
    }

    public static /* synthetic */ FGPlayerConfig copy$default(FGPlayerConfig fGPlayerConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGPlayerConfig.x_auth;
        }
        if ((i & 2) != 0) {
            str2 = fGPlayerConfig.refer;
        }
        return fGPlayerConfig.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.x_auth;
    }

    @NotNull
    public final String component2() {
        return this.refer;
    }

    @NotNull
    public final FGPlayerConfig copy(@NotNull String x_auth, @NotNull String refer) {
        Intrinsics.m3923c(x_auth, "x_auth");
        Intrinsics.m3923c(refer, "refer");
        return new FGPlayerConfig(x_auth, refer);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGPlayerConfig)) {
            return false;
        }
        FGPlayerConfig fGPlayerConfig = (FGPlayerConfig) obj;
        return Intrinsics.m3933a((Object) this.x_auth, (Object) fGPlayerConfig.x_auth) && Intrinsics.m3933a((Object) this.refer, (Object) fGPlayerConfig.refer);
    }

    @NotNull
    public final String getRefer() {
        return this.refer;
    }

    @NotNull
    public final String getX_auth() {
        return this.x_auth;
    }

    public int hashCode() {
        return (this.x_auth.hashCode() * 31) + this.refer.hashCode();
    }

    @NotNull
    public String toString() {
        return "FGPlayerConfig(x_auth=" + this.x_auth + ", refer=" + this.refer + ')';
    }
}
