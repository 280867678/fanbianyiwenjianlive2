package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJPinDaoContentModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJPinDaoContentModel */
/* loaded from: classes2.dex */
public final class XJPinDaoContentModel {
    @NotNull
    public final XJPinDaoInfo row;
    @NotNull
    public final List<XJVideoModel> vodrows;

    public XJPinDaoContentModel(@NotNull XJPinDaoInfo row, @NotNull List<XJVideoModel> vodrows) {
        Intrinsics.m3923c(row, "row");
        Intrinsics.m3923c(vodrows, "vodrows");
        this.row = row;
        this.vodrows = vodrows;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJPinDaoContentModel copy$default(XJPinDaoContentModel xJPinDaoContentModel, XJPinDaoInfo xJPinDaoInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            xJPinDaoInfo = xJPinDaoContentModel.row;
        }
        if ((i & 2) != 0) {
            list = xJPinDaoContentModel.vodrows;
        }
        return xJPinDaoContentModel.copy(xJPinDaoInfo, list);
    }

    @NotNull
    public final XJPinDaoInfo component1() {
        return this.row;
    }

    @NotNull
    public final List<XJVideoModel> component2() {
        return this.vodrows;
    }

    @NotNull
    public final XJPinDaoContentModel copy(@NotNull XJPinDaoInfo row, @NotNull List<XJVideoModel> vodrows) {
        Intrinsics.m3923c(row, "row");
        Intrinsics.m3923c(vodrows, "vodrows");
        return new XJPinDaoContentModel(row, vodrows);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJPinDaoContentModel)) {
            return false;
        }
        XJPinDaoContentModel xJPinDaoContentModel = (XJPinDaoContentModel) obj;
        return Intrinsics.m3933a(this.row, xJPinDaoContentModel.row) && Intrinsics.m3933a(this.vodrows, xJPinDaoContentModel.vodrows);
    }

    @NotNull
    public final XJPinDaoInfo getRow() {
        return this.row;
    }

    @NotNull
    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        return (this.row.hashCode() * 31) + this.vodrows.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJPinDaoContentModel(row=" + this.row + ", vodrows=" + this.vodrows + ')';
    }
}
