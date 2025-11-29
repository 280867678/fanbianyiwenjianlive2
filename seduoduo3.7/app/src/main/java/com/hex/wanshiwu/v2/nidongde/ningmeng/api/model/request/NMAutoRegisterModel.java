package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMAutoRegisterModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMAutoRegisterModel */
/* loaded from: classes2.dex */
public final class NMAutoRegisterModel {
    public final int lastLoginOutTime;
    @NotNull
    public final String macAddr;

    public NMAutoRegisterModel(int i, @NotNull String macAddr) {
        Intrinsics.m3923c(macAddr, "macAddr");
        this.lastLoginOutTime = i;
        this.macAddr = macAddr;
    }

    public static /* synthetic */ NMAutoRegisterModel copy$default(NMAutoRegisterModel nMAutoRegisterModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = nMAutoRegisterModel.lastLoginOutTime;
        }
        if ((i2 & 2) != 0) {
            str = nMAutoRegisterModel.macAddr;
        }
        return nMAutoRegisterModel.copy(i, str);
    }

    public final int component1() {
        return this.lastLoginOutTime;
    }

    @NotNull
    public final String component2() {
        return this.macAddr;
    }

    @NotNull
    public final NMAutoRegisterModel copy(int i, @NotNull String macAddr) {
        Intrinsics.m3923c(macAddr, "macAddr");
        return new NMAutoRegisterModel(i, macAddr);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMAutoRegisterModel)) {
            return false;
        }
        NMAutoRegisterModel nMAutoRegisterModel = (NMAutoRegisterModel) obj;
        return this.lastLoginOutTime == nMAutoRegisterModel.lastLoginOutTime && Intrinsics.m3933a((Object) this.macAddr, (Object) nMAutoRegisterModel.macAddr);
    }

    public final int getLastLoginOutTime() {
        return this.lastLoginOutTime;
    }

    @NotNull
    public final String getMacAddr() {
        return this.macAddr;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.lastLoginOutTime).hashCode();
        return (hashCode * 31) + this.macAddr.hashCode();
    }

    @NotNull
    public String toString() {
        return "NMAutoRegisterModel(lastLoginOutTime=" + this.lastLoginOutTime + ", macAddr=" + this.macAddr + ')';
    }

    public /* synthetic */ NMAutoRegisterModel(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str);
    }
}
