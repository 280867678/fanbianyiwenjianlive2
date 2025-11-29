package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJFenLeiListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJFenLeiListModel */
/* loaded from: classes.dex */
public final class XJFenLeiListModel {
    private final List<XJActorModel> actorrows;
    private final List<XJFenLeiModel> rows;

    public XJFenLeiListModel(List<XJFenLeiModel> list, List<XJActorModel> list2) {
        C5964j.m2153e(list, "rows");
        C5964j.m2153e(list2, "actorrows");
        this.rows = list;
        this.actorrows = list2;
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

    public final List<XJFenLeiModel> component1() {
        return this.rows;
    }

    public final List<XJActorModel> component2() {
        return this.actorrows;
    }

    public final XJFenLeiListModel copy(List<XJFenLeiModel> list, List<XJActorModel> list2) {
        C5964j.m2153e(list, "rows");
        C5964j.m2153e(list2, "actorrows");
        return new XJFenLeiListModel(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJFenLeiListModel)) {
            return false;
        }
        XJFenLeiListModel xJFenLeiListModel = (XJFenLeiListModel) obj;
        return C5964j.m2157a(this.rows, xJFenLeiListModel.rows) && C5964j.m2157a(this.actorrows, xJFenLeiListModel.actorrows);
    }

    public final List<XJActorModel> getActorrows() {
        return this.actorrows;
    }

    public final List<XJFenLeiModel> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return this.actorrows.hashCode() + (this.rows.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJFenLeiListModel(rows=");
        T.append(this.rows);
        T.append(", actorrows=");
        return outline.m3651O(T, this.actorrows, ')');
    }
}
