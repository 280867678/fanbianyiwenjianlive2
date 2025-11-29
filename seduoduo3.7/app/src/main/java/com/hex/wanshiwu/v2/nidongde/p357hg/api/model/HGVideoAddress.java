package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGVideoAddress */
/* loaded from: classes2.dex */
public final class HGVideoAddress {
    @SerializedName("720P")
    @NotNull

    /* renamed from: hv */
    public final String f29864hv;
    @SerializedName("360P")
    @NotNull

    /* renamed from: lv */
    public final String f29865lv;
    @SerializedName("480P")
    @NotNull

    /* renamed from: mv */
    public final String f29866mv;

    public HGVideoAddress(@NotNull String hv, @NotNull String mv, @NotNull String lv) {
        Intrinsics.m3923c(hv, "hv");
        Intrinsics.m3923c(mv, "mv");
        Intrinsics.m3923c(lv, "lv");
        this.f29864hv = hv;
        this.f29866mv = mv;
        this.f29865lv = lv;
    }

    public static /* synthetic */ HGVideoAddress copy$default(HGVideoAddress hGVideoAddress, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hGVideoAddress.f29864hv;
        }
        if ((i & 2) != 0) {
            str2 = hGVideoAddress.f29866mv;
        }
        if ((i & 4) != 0) {
            str3 = hGVideoAddress.f29865lv;
        }
        return hGVideoAddress.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f29864hv;
    }

    @NotNull
    public final String component2() {
        return this.f29866mv;
    }

    @NotNull
    public final String component3() {
        return this.f29865lv;
    }

    @NotNull
    public final HGVideoAddress copy(@NotNull String hv, @NotNull String mv, @NotNull String lv) {
        Intrinsics.m3923c(hv, "hv");
        Intrinsics.m3923c(mv, "mv");
        Intrinsics.m3923c(lv, "lv");
        return new HGVideoAddress(hv, mv, lv);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGVideoAddress)) {
            return false;
        }
        HGVideoAddress hGVideoAddress = (HGVideoAddress) obj;
        return Intrinsics.m3933a((Object) this.f29864hv, (Object) hGVideoAddress.f29864hv) && Intrinsics.m3933a((Object) this.f29866mv, (Object) hGVideoAddress.f29866mv) && Intrinsics.m3933a((Object) this.f29865lv, (Object) hGVideoAddress.f29865lv);
    }

    @NotNull
    public final String getHv() {
        return this.f29864hv;
    }

    @NotNull
    public final String getLv() {
        return this.f29865lv;
    }

    @NotNull
    public final String getMv() {
        return this.f29866mv;
    }

    public int hashCode() {
        return (((this.f29864hv.hashCode() * 31) + this.f29866mv.hashCode()) * 31) + this.f29865lv.hashCode();
    }

    @NotNull
    public String toString() {
        return "HGVideoAddress(hv=" + this.f29864hv + ", mv=" + this.f29866mv + ", lv=" + this.f29865lv + ')';
    }
}
