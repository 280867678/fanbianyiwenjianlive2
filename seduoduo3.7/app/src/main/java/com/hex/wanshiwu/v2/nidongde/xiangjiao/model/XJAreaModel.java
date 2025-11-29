package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJAreaModel */
/* loaded from: classes2.dex */
public final class XJAreaModel {
    @NotNull
    public final String areaid;
    @NotNull
    public final String areaname;

    public XJAreaModel(@NotNull String areaid, @NotNull String areaname) {
        Intrinsics.m3923c(areaid, "areaid");
        Intrinsics.m3923c(areaname, "areaname");
        this.areaid = areaid;
        this.areaname = areaname;
    }

    public static /* synthetic */ XJAreaModel copy$default(XJAreaModel xJAreaModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJAreaModel.areaid;
        }
        if ((i & 2) != 0) {
            str2 = xJAreaModel.areaname;
        }
        return xJAreaModel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.areaid;
    }

    @NotNull
    public final String component2() {
        return this.areaname;
    }

    @NotNull
    public final XJAreaModel copy(@NotNull String areaid, @NotNull String areaname) {
        Intrinsics.m3923c(areaid, "areaid");
        Intrinsics.m3923c(areaname, "areaname");
        return new XJAreaModel(areaid, areaname);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJAreaModel)) {
            return false;
        }
        XJAreaModel xJAreaModel = (XJAreaModel) obj;
        return Intrinsics.m3933a((Object) this.areaid, (Object) xJAreaModel.areaid) && Intrinsics.m3933a((Object) this.areaname, (Object) xJAreaModel.areaname);
    }

    @NotNull
    public final String getAreaid() {
        return this.areaid;
    }

    @NotNull
    public final String getAreaname() {
        return this.areaname;
    }

    public int hashCode() {
        return (this.areaid.hashCode() * 31) + this.areaname.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJAreaModel(areaid=" + this.areaid + ", areaname=" + this.areaname + ')';
    }
}
