package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryDefinitionModel */
/* loaded from: classes.dex */
public final class XJCategoryDefinitionModel {
    private final int keyid;
    private final String value;

    public XJCategoryDefinitionModel(int i, String str) {
        C5964j.m2153e(str, "value");
        this.keyid = i;
        this.value = str;
    }

    public static /* synthetic */ XJCategoryDefinitionModel copy$default(XJCategoryDefinitionModel xJCategoryDefinitionModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJCategoryDefinitionModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJCategoryDefinitionModel.value;
        }
        return xJCategoryDefinitionModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    public final String component2() {
        return this.value;
    }

    public final XJCategoryDefinitionModel copy(int i, String str) {
        C5964j.m2153e(str, "value");
        return new XJCategoryDefinitionModel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryDefinitionModel)) {
            return false;
        }
        XJCategoryDefinitionModel xJCategoryDefinitionModel = (XJCategoryDefinitionModel) obj;
        return this.keyid == xJCategoryDefinitionModel.keyid && C5964j.m2157a(this.value, xJCategoryDefinitionModel.value);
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
        StringBuilder T = outline.m3646T("XJCategoryDefinitionModel(keyid=");
        T.append(this.keyid);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
