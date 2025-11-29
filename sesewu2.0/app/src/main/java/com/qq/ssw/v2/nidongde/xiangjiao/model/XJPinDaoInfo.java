package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJPinDaoContentModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJPinDaoInfo */
/* loaded from: classes.dex */
public final class XJPinDaoInfo {
    private final String spname;

    public XJPinDaoInfo(String str) {
        C5964j.m2153e(str, "spname");
        this.spname = str;
    }

    public static /* synthetic */ XJPinDaoInfo copy$default(XJPinDaoInfo xJPinDaoInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJPinDaoInfo.spname;
        }
        return xJPinDaoInfo.copy(str);
    }

    public final String component1() {
        return this.spname;
    }

    public final XJPinDaoInfo copy(String str) {
        C5964j.m2153e(str, "spname");
        return new XJPinDaoInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XJPinDaoInfo) && C5964j.m2157a(this.spname, ((XJPinDaoInfo) obj).spname);
    }

    public final String getSpname() {
        return this.spname;
    }

    public int hashCode() {
        return this.spname.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XJPinDaoInfo(spname="), this.spname, ')');
    }
}
