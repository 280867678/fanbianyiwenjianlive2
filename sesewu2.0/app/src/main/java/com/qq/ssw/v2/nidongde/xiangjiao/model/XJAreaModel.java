package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJAreaModel */
/* loaded from: classes.dex */
public final class XJAreaModel {
    private final String areaid;
    private final String areaname;

    public XJAreaModel(String str, String str2) {
        C5964j.m2153e(str, "areaid");
        C5964j.m2153e(str2, "areaname");
        this.areaid = str;
        this.areaname = str2;
    }

    public static /* synthetic */ XJAreaModel copy$default(XJAreaModel xJAreaModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJAreaModel.areaid;
        }
        if ((i & 2) != 0) {
            str2 = xJAreaModel.areaname;
        }
        return xJAreaModel.copy(str, str2);
    }

    public final String component1() {
        return this.areaid;
    }

    public final String component2() {
        return this.areaname;
    }

    public final XJAreaModel copy(String str, String str2) {
        C5964j.m2153e(str, "areaid");
        C5964j.m2153e(str2, "areaname");
        return new XJAreaModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJAreaModel)) {
            return false;
        }
        XJAreaModel xJAreaModel = (XJAreaModel) obj;
        return C5964j.m2157a(this.areaid, xJAreaModel.areaid) && C5964j.m2157a(this.areaname, xJAreaModel.areaname);
    }

    public final String getAreaid() {
        return this.areaid;
    }

    public final String getAreaname() {
        return this.areaname;
    }

    public int hashCode() {
        return this.areaname.hashCode() + (this.areaid.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJAreaModel(areaid=");
        T.append(this.areaid);
        T.append(", areaname=");
        return outline.m3654L(T, this.areaname, ')');
    }
}
