package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJNavInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJNavInfo */
/* loaded from: classes.dex */
public final class DXJNavInfo {
    private final String des;

    /* renamed from: id */
    private final int f2732id;
    private final String title;

    public DXJNavInfo(int i, String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "des");
        this.f2732id = i;
        this.title = str;
        this.des = str2;
    }

    public static /* synthetic */ DXJNavInfo copy$default(DXJNavInfo dXJNavInfo, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dXJNavInfo.f2732id;
        }
        if ((i2 & 2) != 0) {
            str = dXJNavInfo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = dXJNavInfo.des;
        }
        return dXJNavInfo.copy(i, str, str2);
    }

    public final int component1() {
        return this.f2732id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.des;
    }

    public final DXJNavInfo copy(int i, String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "des");
        return new DXJNavInfo(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJNavInfo)) {
            return false;
        }
        DXJNavInfo dXJNavInfo = (DXJNavInfo) obj;
        return this.f2732id == dXJNavInfo.f2732id && C5964j.m2157a(this.title, dXJNavInfo.title) && C5964j.m2157a(this.des, dXJNavInfo.des);
    }

    public final String getDes() {
        return this.des;
    }

    public final int getId() {
        return this.f2732id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.des.hashCode() + outline.m3647S(this.title, Integer.hashCode(this.f2732id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DXJNavInfo(id=");
        T.append(this.f2732id);
        T.append(", title=");
        T.append(this.title);
        T.append(", des=");
        return outline.m3654L(T, this.des, ')');
    }
}
