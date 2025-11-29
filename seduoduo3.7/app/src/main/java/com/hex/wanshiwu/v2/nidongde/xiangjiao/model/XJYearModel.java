package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJYearModel */
/* loaded from: classes2.dex */
public final class XJYearModel {
    @NotNull
    public final String yearid;
    @NotNull
    public final String yearname;

    public XJYearModel(@NotNull String yearid, @NotNull String yearname) {
        Intrinsics.m3923c(yearid, "yearid");
        Intrinsics.m3923c(yearname, "yearname");
        this.yearid = yearid;
        this.yearname = yearname;
    }

    public static /* synthetic */ XJYearModel copy$default(XJYearModel xJYearModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJYearModel.yearid;
        }
        if ((i & 2) != 0) {
            str2 = xJYearModel.yearname;
        }
        return xJYearModel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.yearid;
    }

    @NotNull
    public final String component2() {
        return this.yearname;
    }

    @NotNull
    public final XJYearModel copy(@NotNull String yearid, @NotNull String yearname) {
        Intrinsics.m3923c(yearid, "yearid");
        Intrinsics.m3923c(yearname, "yearname");
        return new XJYearModel(yearid, yearname);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJYearModel)) {
            return false;
        }
        XJYearModel xJYearModel = (XJYearModel) obj;
        return Intrinsics.m3933a((Object) this.yearid, (Object) xJYearModel.yearid) && Intrinsics.m3933a((Object) this.yearname, (Object) xJYearModel.yearname);
    }

    @NotNull
    public final String getYearid() {
        return this.yearid;
    }

    @NotNull
    public final String getYearname() {
        return this.yearname;
    }

    public int hashCode() {
        return (this.yearid.hashCode() * 31) + this.yearname.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJYearModel(yearid=" + this.yearid + ", yearname=" + this.yearname + ')';
    }
}
