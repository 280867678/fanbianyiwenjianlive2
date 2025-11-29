package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuCategory */
/* loaded from: classes.dex */
public final class XiaoHuangShuCategory {

    /* renamed from: id */
    private final int f3041id;
    private final String name;

    public XiaoHuangShuCategory(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f3041id = i;
        this.name = str;
    }

    public static /* synthetic */ XiaoHuangShuCategory copy$default(XiaoHuangShuCategory xiaoHuangShuCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiaoHuangShuCategory.f3041id;
        }
        if ((i2 & 2) != 0) {
            str = xiaoHuangShuCategory.name;
        }
        return xiaoHuangShuCategory.copy(i, str);
    }

    public final int component1() {
        return this.f3041id;
    }

    public final String component2() {
        return this.name;
    }

    public final XiaoHuangShuCategory copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new XiaoHuangShuCategory(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoHuangShuCategory)) {
            return false;
        }
        XiaoHuangShuCategory xiaoHuangShuCategory = (XiaoHuangShuCategory) obj;
        return this.f3041id == xiaoHuangShuCategory.f3041id && C5964j.m2157a(this.name, xiaoHuangShuCategory.name);
    }

    public final int getId() {
        return this.f3041id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f3041id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiaoHuangShuCategory(id=");
        T.append(this.f3041id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
