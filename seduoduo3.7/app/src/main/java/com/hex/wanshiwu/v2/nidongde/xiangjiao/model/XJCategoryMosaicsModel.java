package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryMosaicsModel */
/* loaded from: classes2.dex */
public final class XJCategoryMosaicsModel {
    public final int keyid;
    @NotNull
    public final String value;

    public XJCategoryMosaicsModel(int i, @NotNull String value) {
        Intrinsics.m3923c(value, "value");
        this.keyid = i;
        this.value = value;
    }

    public static /* synthetic */ XJCategoryMosaicsModel copy$default(XJCategoryMosaicsModel xJCategoryMosaicsModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJCategoryMosaicsModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJCategoryMosaicsModel.value;
        }
        return xJCategoryMosaicsModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final XJCategoryMosaicsModel copy(int i, @NotNull String value) {
        Intrinsics.m3923c(value, "value");
        return new XJCategoryMosaicsModel(i, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryMosaicsModel)) {
            return false;
        }
        XJCategoryMosaicsModel xJCategoryMosaicsModel = (XJCategoryMosaicsModel) obj;
        return this.keyid == xJCategoryMosaicsModel.keyid && Intrinsics.m3933a((Object) this.value, (Object) xJCategoryMosaicsModel.value);
    }

    public final int getKeyid() {
        return this.keyid;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.keyid).hashCode();
        return (hashCode * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJCategoryMosaicsModel(keyid=" + this.keyid + ", value=" + this.value + ')';
    }
}
