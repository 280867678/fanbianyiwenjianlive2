package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryItemModel */
/* loaded from: classes2.dex */
public final class XJCategoryItemModel {
    @NotNull
    public final String cateid;
    @NotNull
    public final String catename;

    public XJCategoryItemModel(@NotNull String cateid, @NotNull String catename) {
        Intrinsics.m3923c(cateid, "cateid");
        Intrinsics.m3923c(catename, "catename");
        this.cateid = cateid;
        this.catename = catename;
    }

    public static /* synthetic */ XJCategoryItemModel copy$default(XJCategoryItemModel xJCategoryItemModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJCategoryItemModel.cateid;
        }
        if ((i & 2) != 0) {
            str2 = xJCategoryItemModel.catename;
        }
        return xJCategoryItemModel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.cateid;
    }

    @NotNull
    public final String component2() {
        return this.catename;
    }

    @NotNull
    public final XJCategoryItemModel copy(@NotNull String cateid, @NotNull String catename) {
        Intrinsics.m3923c(cateid, "cateid");
        Intrinsics.m3923c(catename, "catename");
        return new XJCategoryItemModel(cateid, catename);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryItemModel)) {
            return false;
        }
        XJCategoryItemModel xJCategoryItemModel = (XJCategoryItemModel) obj;
        return Intrinsics.m3933a((Object) this.cateid, (Object) xJCategoryItemModel.cateid) && Intrinsics.m3933a((Object) this.catename, (Object) xJCategoryItemModel.catename);
    }

    @NotNull
    public final String getCateid() {
        return this.cateid;
    }

    @NotNull
    public final String getCatename() {
        return this.catename;
    }

    public int hashCode() {
        return (this.cateid.hashCode() * 31) + this.catename.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJCategoryItemModel(cateid=" + this.cateid + ", catename=" + this.catename + ')';
    }
}
