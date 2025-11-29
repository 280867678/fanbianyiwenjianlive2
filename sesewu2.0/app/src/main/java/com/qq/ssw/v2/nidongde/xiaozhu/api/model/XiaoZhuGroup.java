package com.qq.ssw.v2.nidongde.xiaozhu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuGroupsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroup */
/* loaded from: classes.dex */
public final class XiaoZhuGroup {

    /* renamed from: id */
    private final int f3054id;
    private final String name;

    public XiaoZhuGroup(String str, int i) {
        C5964j.m2153e(str, "name");
        this.name = str;
        this.f3054id = i;
    }

    public static /* synthetic */ XiaoZhuGroup copy$default(XiaoZhuGroup xiaoZhuGroup, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = xiaoZhuGroup.name;
        }
        if ((i2 & 2) != 0) {
            i = xiaoZhuGroup.f3054id;
        }
        return xiaoZhuGroup.copy(str, i);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.f3054id;
    }

    public final XiaoZhuGroup copy(String str, int i) {
        C5964j.m2153e(str, "name");
        return new XiaoZhuGroup(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuGroup)) {
            return false;
        }
        XiaoZhuGroup xiaoZhuGroup = (XiaoZhuGroup) obj;
        return C5964j.m2157a(this.name, xiaoZhuGroup.name) && this.f3054id == xiaoZhuGroup.f3054id;
    }

    public final int getId() {
        return this.f3054id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Integer.hashCode(this.f3054id) + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoZhuGroup(name=");
        T.append(this.name);
        T.append(", id=");
        return outline.m3658H(T, this.f3054id, ')');
    }
}
