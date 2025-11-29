package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJTuiJianListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel */
/* loaded from: classes2.dex */
public final class XJTuiJianHotWordModel {
    @NotNull
    public final String dspwd;
    @NotNull
    public final String schwd;

    public XJTuiJianHotWordModel(@NotNull String dspwd, @NotNull String schwd) {
        Intrinsics.m3923c(dspwd, "dspwd");
        Intrinsics.m3923c(schwd, "schwd");
        this.dspwd = dspwd;
        this.schwd = schwd;
    }

    public static /* synthetic */ XJTuiJianHotWordModel copy$default(XJTuiJianHotWordModel xJTuiJianHotWordModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJTuiJianHotWordModel.dspwd;
        }
        if ((i & 2) != 0) {
            str2 = xJTuiJianHotWordModel.schwd;
        }
        return xJTuiJianHotWordModel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.dspwd;
    }

    @NotNull
    public final String component2() {
        return this.schwd;
    }

    @NotNull
    public final XJTuiJianHotWordModel copy(@NotNull String dspwd, @NotNull String schwd) {
        Intrinsics.m3923c(dspwd, "dspwd");
        Intrinsics.m3923c(schwd, "schwd");
        return new XJTuiJianHotWordModel(dspwd, schwd);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJTuiJianHotWordModel)) {
            return false;
        }
        XJTuiJianHotWordModel xJTuiJianHotWordModel = (XJTuiJianHotWordModel) obj;
        return Intrinsics.m3933a((Object) this.dspwd, (Object) xJTuiJianHotWordModel.dspwd) && Intrinsics.m3933a((Object) this.schwd, (Object) xJTuiJianHotWordModel.schwd);
    }

    @NotNull
    public final String getDspwd() {
        return this.dspwd;
    }

    @NotNull
    public final String getSchwd() {
        return this.schwd;
    }

    public int hashCode() {
        return (this.dspwd.hashCode() * 31) + this.schwd.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJTuiJianHotWordModel(dspwd=" + this.dspwd + ", schwd=" + this.schwd + ')';
    }
}
