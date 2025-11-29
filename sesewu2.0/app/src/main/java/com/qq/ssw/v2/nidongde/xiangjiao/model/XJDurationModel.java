package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJDurationModel */
/* loaded from: classes.dex */
public final class XJDurationModel {
    private final String keyid;
    private final String value;

    public XJDurationModel(String str, String str2) {
        C5964j.m2153e(str, "keyid");
        C5964j.m2153e(str2, "value");
        this.keyid = str;
        this.value = str2;
    }

    public static /* synthetic */ XJDurationModel copy$default(XJDurationModel xJDurationModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJDurationModel.keyid;
        }
        if ((i & 2) != 0) {
            str2 = xJDurationModel.value;
        }
        return xJDurationModel.copy(str, str2);
    }

    public final String component1() {
        return this.keyid;
    }

    public final String component2() {
        return this.value;
    }

    public final XJDurationModel copy(String str, String str2) {
        C5964j.m2153e(str, "keyid");
        C5964j.m2153e(str2, "value");
        return new XJDurationModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJDurationModel)) {
            return false;
        }
        XJDurationModel xJDurationModel = (XJDurationModel) obj;
        return C5964j.m2157a(this.keyid, xJDurationModel.keyid) && C5964j.m2157a(this.value, xJDurationModel.value);
    }

    public final String getKeyid() {
        return this.keyid;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.keyid.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJDurationModel(keyid=");
        T.append(this.keyid);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
