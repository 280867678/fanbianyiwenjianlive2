package com.qq.ssw.v2.nidongde.xiangyao.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiangYaoTag.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoTag */
/* loaded from: classes.dex */
public final class XiangYaoTag {

    /* renamed from: id */
    private final int f3030id;
    private final String name;

    public XiangYaoTag(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f3030id = i;
        this.name = str;
    }

    public static /* synthetic */ XiangYaoTag copy$default(XiangYaoTag xiangYaoTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiangYaoTag.f3030id;
        }
        if ((i2 & 2) != 0) {
            str = xiangYaoTag.name;
        }
        return xiangYaoTag.copy(i, str);
    }

    public final int component1() {
        return this.f3030id;
    }

    public final String component2() {
        return this.name;
    }

    public final XiangYaoTag copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new XiangYaoTag(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiangYaoTag)) {
            return false;
        }
        XiangYaoTag xiangYaoTag = (XiangYaoTag) obj;
        return this.f3030id == xiangYaoTag.f3030id && C5964j.m2157a(this.name, xiangYaoTag.name);
    }

    public final int getId() {
        return this.f3030id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f3030id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiangYaoTag(id=");
        T.append(this.f3030id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
