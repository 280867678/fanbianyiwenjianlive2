package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJHotListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJHotListModel */
/* loaded from: classes.dex */
public final class XJHotListModel {
    private final List<XJVideoModel> vodrows;

    public XJHotListModel(List<XJVideoModel> list) {
        C5964j.m2153e(list, "vodrows");
        this.vodrows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJHotListModel copy$default(XJHotListModel xJHotListModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xJHotListModel.vodrows;
        }
        return xJHotListModel.copy(list);
    }

    public final List<XJVideoModel> component1() {
        return this.vodrows;
    }

    public final XJHotListModel copy(List<XJVideoModel> list) {
        C5964j.m2153e(list, "vodrows");
        return new XJHotListModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XJHotListModel) && C5964j.m2157a(this.vodrows, ((XJHotListModel) obj).vodrows);
    }

    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        return this.vodrows.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XJHotListModel(vodrows="), this.vodrows, ')');
    }
}
