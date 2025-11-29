package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryMosaicsModel */
/* loaded from: classes.dex */
public final class XJCategoryMosaicsModel {
    private final int keyid;
    private final String value;

    public XJCategoryMosaicsModel(int i, String str) {
        C5964j.m2153e(str, "value");
        this.keyid = i;
        this.value = str;
    }

    public static /* synthetic */ XJCategoryMosaicsModel copy$default(XJCategoryMosaicsModel xJCategoryMosaicsModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJCategoryMosaicsModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJCategoryMosaicsModel.value;
        }
        return xJCategoryMosaicsModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    public final String component2() {
        return this.value;
    }

    public final XJCategoryMosaicsModel copy(int i, String str) {
        C5964j.m2153e(str, "value");
        return new XJCategoryMosaicsModel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryMosaicsModel)) {
            return false;
        }
        XJCategoryMosaicsModel xJCategoryMosaicsModel = (XJCategoryMosaicsModel) obj;
        return this.keyid == xJCategoryMosaicsModel.keyid && C5964j.m2157a(this.value, xJCategoryMosaicsModel.value);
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
        StringBuilder T = outline.m3646T("XJCategoryMosaicsModel(keyid=");
        T.append(this.keyid);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
