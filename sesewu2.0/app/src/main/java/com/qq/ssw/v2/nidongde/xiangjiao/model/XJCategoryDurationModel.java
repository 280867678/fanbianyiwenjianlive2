package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryDurationModel */
/* loaded from: classes.dex */
public final class XJCategoryDurationModel {
    private final int keyid;
    private final String value;

    public XJCategoryDurationModel(int i, String str) {
        C5964j.m2153e(str, "value");
        this.keyid = i;
        this.value = str;
    }

    public static /* synthetic */ XJCategoryDurationModel copy$default(XJCategoryDurationModel xJCategoryDurationModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJCategoryDurationModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJCategoryDurationModel.value;
        }
        return xJCategoryDurationModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    public final String component2() {
        return this.value;
    }

    public final XJCategoryDurationModel copy(int i, String str) {
        C5964j.m2153e(str, "value");
        return new XJCategoryDurationModel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryDurationModel)) {
            return false;
        }
        XJCategoryDurationModel xJCategoryDurationModel = (XJCategoryDurationModel) obj;
        return this.keyid == xJCategoryDurationModel.keyid && C5964j.m2157a(this.value, xJCategoryDurationModel.value);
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
        StringBuilder T = outline.m3646T("XJCategoryDurationModel(keyid=");
        T.append(this.keyid);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
