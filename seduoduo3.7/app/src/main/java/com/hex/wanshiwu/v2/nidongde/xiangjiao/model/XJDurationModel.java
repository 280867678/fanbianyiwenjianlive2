package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJDurationModel */
/* loaded from: classes2.dex */
public final class XJDurationModel {
    @NotNull
    public final String keyid;
    @NotNull
    public final String value;

    public XJDurationModel(@NotNull String keyid, @NotNull String value) {
        Intrinsics.m3923c(keyid, "keyid");
        Intrinsics.m3923c(value, "value");
        this.keyid = keyid;
        this.value = value;
    }

    public static /* synthetic */ XJDurationModel copy$default(XJDurationModel xJDurationModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJDurationModel.keyid;
        }
        if ((i & 2) != 0) {
            str2 = xJDurationModel.value;
        }
        return xJDurationModel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.keyid;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final XJDurationModel copy(@NotNull String keyid, @NotNull String value) {
        Intrinsics.m3923c(keyid, "keyid");
        Intrinsics.m3923c(value, "value");
        return new XJDurationModel(keyid, value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJDurationModel)) {
            return false;
        }
        XJDurationModel xJDurationModel = (XJDurationModel) obj;
        return Intrinsics.m3933a((Object) this.keyid, (Object) xJDurationModel.keyid) && Intrinsics.m3933a((Object) this.value, (Object) xJDurationModel.value);
    }

    @NotNull
    public final String getKeyid() {
        return this.keyid;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.keyid.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJDurationModel(keyid=" + this.keyid + ", value=" + this.value + ')';
    }
}
