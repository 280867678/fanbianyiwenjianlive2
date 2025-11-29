package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJPinDaoContentModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJPinDaoInfo */
/* loaded from: classes2.dex */
public final class XJPinDaoInfo {
    @NotNull
    public final String spname;

    public XJPinDaoInfo(@NotNull String spname) {
        Intrinsics.m3923c(spname, "spname");
        this.spname = spname;
    }

    public static /* synthetic */ XJPinDaoInfo copy$default(XJPinDaoInfo xJPinDaoInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJPinDaoInfo.spname;
        }
        return xJPinDaoInfo.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.spname;
    }

    @NotNull
    public final XJPinDaoInfo copy(@NotNull String spname) {
        Intrinsics.m3923c(spname, "spname");
        return new XJPinDaoInfo(spname);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XJPinDaoInfo) && Intrinsics.m3933a((Object) this.spname, (Object) ((XJPinDaoInfo) obj).spname);
    }

    @NotNull
    public final String getSpname() {
        return this.spname;
    }

    public int hashCode() {
        return this.spname.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJPinDaoInfo(spname=" + this.spname + ')';
    }
}
