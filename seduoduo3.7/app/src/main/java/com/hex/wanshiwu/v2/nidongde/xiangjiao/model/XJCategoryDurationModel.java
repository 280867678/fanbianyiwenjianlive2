package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryDurationModel */
/* loaded from: classes2.dex */
public final class XJCategoryDurationModel {
    public final int keyid;
    @NotNull
    public final String value;

    public XJCategoryDurationModel(int i, @NotNull String value) {
        Intrinsics.m3923c(value, "value");
        this.keyid = i;
        this.value = value;
    }

    public static /* synthetic */ XJCategoryDurationModel copy$default(XJCategoryDurationModel xJCategoryDurationModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJCategoryDurationModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJCategoryDurationModel.value;
        }
        return xJCategoryDurationModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final XJCategoryDurationModel copy(int i, @NotNull String value) {
        Intrinsics.m3923c(value, "value");
        return new XJCategoryDurationModel(i, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryDurationModel)) {
            return false;
        }
        XJCategoryDurationModel xJCategoryDurationModel = (XJCategoryDurationModel) obj;
        return this.keyid == xJCategoryDurationModel.keyid && Intrinsics.m3933a((Object) this.value, (Object) xJCategoryDurationModel.value);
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
        return "XJCategoryDurationModel(keyid=" + this.keyid + ", value=" + this.value + ')';
    }
}
