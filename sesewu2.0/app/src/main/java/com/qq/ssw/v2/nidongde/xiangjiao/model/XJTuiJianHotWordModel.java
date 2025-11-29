package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJTuiJianListModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianHotWordModel */
/* loaded from: classes.dex */
public final class XJTuiJianHotWordModel {
    private final String dspwd;
    private final String schwd;

    public XJTuiJianHotWordModel(String str, String str2) {
        C5964j.m2153e(str, "dspwd");
        C5964j.m2153e(str2, "schwd");
        this.dspwd = str;
        this.schwd = str2;
    }

    public static /* synthetic */ XJTuiJianHotWordModel copy$default(XJTuiJianHotWordModel xJTuiJianHotWordModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJTuiJianHotWordModel.dspwd;
        }
        if ((i & 2) != 0) {
            str2 = xJTuiJianHotWordModel.schwd;
        }
        return xJTuiJianHotWordModel.copy(str, str2);
    }

    public final String component1() {
        return this.dspwd;
    }

    public final String component2() {
        return this.schwd;
    }

    public final XJTuiJianHotWordModel copy(String str, String str2) {
        C5964j.m2153e(str, "dspwd");
        C5964j.m2153e(str2, "schwd");
        return new XJTuiJianHotWordModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJTuiJianHotWordModel)) {
            return false;
        }
        XJTuiJianHotWordModel xJTuiJianHotWordModel = (XJTuiJianHotWordModel) obj;
        return C5964j.m2157a(this.dspwd, xJTuiJianHotWordModel.dspwd) && C5964j.m2157a(this.schwd, xJTuiJianHotWordModel.schwd);
    }

    public final String getDspwd() {
        return this.dspwd;
    }

    public final String getSchwd() {
        return this.schwd;
    }

    public int hashCode() {
        return this.schwd.hashCode() + (this.dspwd.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJTuiJianHotWordModel(dspwd=");
        T.append(this.dspwd);
        T.append(", schwd=");
        return outline.m3654L(T, this.schwd, ')');
    }
}
