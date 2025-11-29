package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJTuiJianListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJTuiJianListModel */
/* loaded from: classes2.dex */
public final class XJTuiJianListModel {
    @NotNull
    public final List<XJVideoModel> hotrows;
    @NotNull
    public final List<XJTuiJianHotWordModel> hotwords;

    public XJTuiJianListModel(@NotNull List<XJTuiJianHotWordModel> hotwords, @NotNull List<XJVideoModel> hotrows) {
        Intrinsics.m3923c(hotwords, "hotwords");
        Intrinsics.m3923c(hotrows, "hotrows");
        this.hotwords = hotwords;
        this.hotrows = hotrows;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJTuiJianListModel copy$default(XJTuiJianListModel xJTuiJianListModel, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xJTuiJianListModel.hotwords;
        }
        if ((i & 2) != 0) {
            list2 = xJTuiJianListModel.hotrows;
        }
        return xJTuiJianListModel.copy(list, list2);
    }

    @NotNull
    public final List<XJTuiJianHotWordModel> component1() {
        return this.hotwords;
    }

    @NotNull
    public final List<XJVideoModel> component2() {
        return this.hotrows;
    }

    @NotNull
    public final XJTuiJianListModel copy(@NotNull List<XJTuiJianHotWordModel> hotwords, @NotNull List<XJVideoModel> hotrows) {
        Intrinsics.m3923c(hotwords, "hotwords");
        Intrinsics.m3923c(hotrows, "hotrows");
        return new XJTuiJianListModel(hotwords, hotrows);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJTuiJianListModel)) {
            return false;
        }
        XJTuiJianListModel xJTuiJianListModel = (XJTuiJianListModel) obj;
        return Intrinsics.m3933a(this.hotwords, xJTuiJianListModel.hotwords) && Intrinsics.m3933a(this.hotrows, xJTuiJianListModel.hotrows);
    }

    @NotNull
    public final List<XJVideoModel> getHotrows() {
        return this.hotrows;
    }

    @NotNull
    public final List<XJTuiJianHotWordModel> getHotwords() {
        return this.hotwords;
    }

    public int hashCode() {
        return (this.hotwords.hashCode() * 31) + this.hotrows.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJTuiJianListModel(hotwords=" + this.hotwords + ", hotrows=" + this.hotrows + ')';
    }
}
