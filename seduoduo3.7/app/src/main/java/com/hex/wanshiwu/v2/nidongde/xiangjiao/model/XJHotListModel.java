package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJHotListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJHotListModel */
/* loaded from: classes2.dex */
public final class XJHotListModel {
    @NotNull
    public final List<XJVideoModel> vodrows;

    public XJHotListModel(@NotNull List<XJVideoModel> vodrows) {
        Intrinsics.m3923c(vodrows, "vodrows");
        this.vodrows = vodrows;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJHotListModel copy$default(XJHotListModel xJHotListModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xJHotListModel.vodrows;
        }
        return xJHotListModel.copy(list);
    }

    @NotNull
    public final List<XJVideoModel> component1() {
        return this.vodrows;
    }

    @NotNull
    public final XJHotListModel copy(@NotNull List<XJVideoModel> vodrows) {
        Intrinsics.m3923c(vodrows, "vodrows");
        return new XJHotListModel(vodrows);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XJHotListModel) && Intrinsics.m3933a(this.vodrows, ((XJHotListModel) obj).vodrows);
    }

    @NotNull
    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        return this.vodrows.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJHotListModel(vodrows=" + this.vodrows + ')';
    }
}
