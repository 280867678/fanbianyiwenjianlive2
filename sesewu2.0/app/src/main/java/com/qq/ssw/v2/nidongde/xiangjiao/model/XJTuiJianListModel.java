package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJTuiJianListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianListModel */
/* loaded from: classes.dex */
public final class XJTuiJianListModel {
    private final List<XJVideoModel> hotrows;
    private final List<XJTuiJianHotWordModel> hotwords;

    public XJTuiJianListModel(List<XJTuiJianHotWordModel> list, List<XJVideoModel> list2) {
        C5964j.m2153e(list, "hotwords");
        C5964j.m2153e(list2, "hotrows");
        this.hotwords = list;
        this.hotrows = list2;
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

    public final List<XJTuiJianHotWordModel> component1() {
        return this.hotwords;
    }

    public final List<XJVideoModel> component2() {
        return this.hotrows;
    }

    public final XJTuiJianListModel copy(List<XJTuiJianHotWordModel> list, List<XJVideoModel> list2) {
        C5964j.m2153e(list, "hotwords");
        C5964j.m2153e(list2, "hotrows");
        return new XJTuiJianListModel(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJTuiJianListModel)) {
            return false;
        }
        XJTuiJianListModel xJTuiJianListModel = (XJTuiJianListModel) obj;
        return C5964j.m2157a(this.hotwords, xJTuiJianListModel.hotwords) && C5964j.m2157a(this.hotrows, xJTuiJianListModel.hotrows);
    }

    public final List<XJVideoModel> getHotrows() {
        return this.hotrows;
    }

    public final List<XJTuiJianHotWordModel> getHotwords() {
        return this.hotwords;
    }

    public int hashCode() {
        return this.hotrows.hashCode() + (this.hotwords.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJTuiJianListModel(hotwords=");
        T.append(this.hotwords);
        T.append(", hotrows=");
        return outline.m3651O(T, this.hotrows, ')');
    }
}
