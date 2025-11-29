package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengStyle.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengStyle */
/* loaded from: classes2.dex */
public final class NingMengStyle {
    @NotNull
    public final List<NingMengLabel> vlList;
    public final int vltId;
    @NotNull
    public final String vltName;

    public NingMengStyle(@NotNull List<NingMengLabel> vlList, int i, @NotNull String vltName) {
        Intrinsics.m3923c(vlList, "vlList");
        Intrinsics.m3923c(vltName, "vltName");
        this.vlList = vlList;
        this.vltId = i;
        this.vltName = vltName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NingMengStyle copy$default(NingMengStyle ningMengStyle, List list, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = ningMengStyle.vlList;
        }
        if ((i2 & 2) != 0) {
            i = ningMengStyle.vltId;
        }
        if ((i2 & 4) != 0) {
            str = ningMengStyle.vltName;
        }
        return ningMengStyle.copy(list, i, str);
    }

    @NotNull
    public final List<NingMengLabel> component1() {
        return this.vlList;
    }

    public final int component2() {
        return this.vltId;
    }

    @NotNull
    public final String component3() {
        return this.vltName;
    }

    @NotNull
    public final NingMengStyle copy(@NotNull List<NingMengLabel> vlList, int i, @NotNull String vltName) {
        Intrinsics.m3923c(vlList, "vlList");
        Intrinsics.m3923c(vltName, "vltName");
        return new NingMengStyle(vlList, i, vltName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengStyle)) {
            return false;
        }
        NingMengStyle ningMengStyle = (NingMengStyle) obj;
        return Intrinsics.m3933a(this.vlList, ningMengStyle.vlList) && this.vltId == ningMengStyle.vltId && Intrinsics.m3933a((Object) this.vltName, (Object) ningMengStyle.vltName);
    }

    @NotNull
    public final List<NingMengLabel> getVlList() {
        return this.vlList;
    }

    public final int getVltId() {
        return this.vltId;
    }

    @NotNull
    public final String getVltName() {
        return this.vltName;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.vltId).hashCode();
        return (((this.vlList.hashCode() * 31) + hashCode) * 31) + this.vltName.hashCode();
    }

    @NotNull
    public String toString() {
        return "NingMengStyle(vlList=" + this.vlList + ", vltId=" + this.vltId + ", vltName=" + this.vltName + ')';
    }
}
