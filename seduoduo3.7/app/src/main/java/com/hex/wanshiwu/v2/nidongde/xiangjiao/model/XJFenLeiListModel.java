package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJFenLeiListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJFenLeiListModel */
/* loaded from: classes2.dex */
public final class XJFenLeiListModel {
    @NotNull
    public final List<XJActorModel> actorrows;
    @NotNull
    public final List<XJFenLeiModel> rows;

    public XJFenLeiListModel(@NotNull List<XJFenLeiModel> rows, @NotNull List<XJActorModel> actorrows) {
        Intrinsics.m3923c(rows, "rows");
        Intrinsics.m3923c(actorrows, "actorrows");
        this.rows = rows;
        this.actorrows = actorrows;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJFenLeiListModel copy$default(XJFenLeiListModel xJFenLeiListModel, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xJFenLeiListModel.rows;
        }
        if ((i & 2) != 0) {
            list2 = xJFenLeiListModel.actorrows;
        }
        return xJFenLeiListModel.copy(list, list2);
    }

    @NotNull
    public final List<XJFenLeiModel> component1() {
        return this.rows;
    }

    @NotNull
    public final List<XJActorModel> component2() {
        return this.actorrows;
    }

    @NotNull
    public final XJFenLeiListModel copy(@NotNull List<XJFenLeiModel> rows, @NotNull List<XJActorModel> actorrows) {
        Intrinsics.m3923c(rows, "rows");
        Intrinsics.m3923c(actorrows, "actorrows");
        return new XJFenLeiListModel(rows, actorrows);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJFenLeiListModel)) {
            return false;
        }
        XJFenLeiListModel xJFenLeiListModel = (XJFenLeiListModel) obj;
        return Intrinsics.m3933a(this.rows, xJFenLeiListModel.rows) && Intrinsics.m3933a(this.actorrows, xJFenLeiListModel.actorrows);
    }

    @NotNull
    public final List<XJActorModel> getActorrows() {
        return this.actorrows;
    }

    @NotNull
    public final List<XJFenLeiModel> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return (this.rows.hashCode() * 31) + this.actorrows.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJFenLeiListModel(rows=" + this.rows + ", actorrows=" + this.actorrows + ')';
    }
}
