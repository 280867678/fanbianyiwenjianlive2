package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryOrderModel */
/* loaded from: classes.dex */
public final class XJCategoryOrderModel {
    private final int keyid;
    private final String value;

    public XJCategoryOrderModel(int i, String str) {
        C5964j.m2153e(str, "value");
        this.keyid = i;
        this.value = str;
    }

    public static /* synthetic */ XJCategoryOrderModel copy$default(XJCategoryOrderModel xJCategoryOrderModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJCategoryOrderModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJCategoryOrderModel.value;
        }
        return xJCategoryOrderModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    public final String component2() {
        return this.value;
    }

    public final XJCategoryOrderModel copy(int i, String str) {
        C5964j.m2153e(str, "value");
        return new XJCategoryOrderModel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryOrderModel)) {
            return false;
        }
        XJCategoryOrderModel xJCategoryOrderModel = (XJCategoryOrderModel) obj;
        return this.keyid == xJCategoryOrderModel.keyid && C5964j.m2157a(this.value, xJCategoryOrderModel.value);
    }

    public final int getKeyid() {
        return this.keyid;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (Integer.hashCode(this.keyid) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJCategoryOrderModel(keyid=");
        T.append(this.keyid);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
