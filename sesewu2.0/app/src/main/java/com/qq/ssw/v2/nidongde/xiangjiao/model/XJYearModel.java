package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJYearModel */
/* loaded from: classes.dex */
public final class XJYearModel {
    private final String yearid;
    private final String yearname;

    public XJYearModel(String str, String str2) {
        C5964j.m2153e(str, "yearid");
        C5964j.m2153e(str2, "yearname");
        this.yearid = str;
        this.yearname = str2;
    }

    public static /* synthetic */ XJYearModel copy$default(XJYearModel xJYearModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJYearModel.yearid;
        }
        if ((i & 2) != 0) {
            str2 = xJYearModel.yearname;
        }
        return xJYearModel.copy(str, str2);
    }

    public final String component1() {
        return this.yearid;
    }

    public final String component2() {
        return this.yearname;
    }

    public final XJYearModel copy(String str, String str2) {
        C5964j.m2153e(str, "yearid");
        C5964j.m2153e(str2, "yearname");
        return new XJYearModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJYearModel)) {
            return false;
        }
        XJYearModel xJYearModel = (XJYearModel) obj;
        return C5964j.m2157a(this.yearid, xJYearModel.yearid) && C5964j.m2157a(this.yearname, xJYearModel.yearname);
    }

    public final String getYearid() {
        return this.yearid;
    }

    public final String getYearname() {
        return this.yearname;
    }

    public int hashCode() {
        return this.yearname.hashCode() + (this.yearid.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJYearModel(yearid=");
        T.append(this.yearid);
        T.append(", yearname=");
        return outline.m3654L(T, this.yearname, ')');
    }
}
