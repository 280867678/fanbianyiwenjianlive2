package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJPinDaoContentModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJPinDaoContentModel */
/* loaded from: classes.dex */
public final class XJPinDaoContentModel {
    private final XJPinDaoInfo row;
    private final List<XJVideoModel> vodrows;

    public XJPinDaoContentModel(XJPinDaoInfo xJPinDaoInfo, List<XJVideoModel> list) {
        C5964j.m2153e(xJPinDaoInfo, "row");
        C5964j.m2153e(list, "vodrows");
        this.row = xJPinDaoInfo;
        this.vodrows = list;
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

    public final XJPinDaoInfo component1() {
        return this.row;
    }

    public final List<XJVideoModel> component2() {
        return this.vodrows;
    }

    public final XJPinDaoContentModel copy(XJPinDaoInfo xJPinDaoInfo, List<XJVideoModel> list) {
        C5964j.m2153e(xJPinDaoInfo, "row");
        C5964j.m2153e(list, "vodrows");
        return new XJPinDaoContentModel(xJPinDaoInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJPinDaoContentModel)) {
            return false;
        }
        XJPinDaoContentModel xJPinDaoContentModel = (XJPinDaoContentModel) obj;
        return C5964j.m2157a(this.row, xJPinDaoContentModel.row) && C5964j.m2157a(this.vodrows, xJPinDaoContentModel.vodrows);
    }

    public final XJPinDaoInfo getRow() {
        return this.row;
    }

    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        return this.vodrows.hashCode() + (this.row.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJPinDaoContentModel(row=");
        T.append(this.row);
        T.append(", vodrows=");
        return outline.m3651O(T, this.vodrows, ')');
    }
}
