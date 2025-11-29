package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJLangVoiceModel */
/* loaded from: classes.dex */
public final class XJLangVoiceModel {
    private final int keyid;
    private final String value;

    public XJLangVoiceModel(int i, String str) {
        C5964j.m2153e(str, "value");
        this.keyid = i;
        this.value = str;
    }

    public static /* synthetic */ XJLangVoiceModel copy$default(XJLangVoiceModel xJLangVoiceModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xJLangVoiceModel.keyid;
        }
        if ((i2 & 2) != 0) {
            str = xJLangVoiceModel.value;
        }
        return xJLangVoiceModel.copy(i, str);
    }

    public final int component1() {
        return this.keyid;
    }

    public final String component2() {
        return this.value;
    }

    public final XJLangVoiceModel copy(int i, String str) {
        C5964j.m2153e(str, "value");
        return new XJLangVoiceModel(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJLangVoiceModel)) {
            return false;
        }
        XJLangVoiceModel xJLangVoiceModel = (XJLangVoiceModel) obj;
        return this.keyid == xJLangVoiceModel.keyid && C5964j.m2157a(this.value, xJLangVoiceModel.value);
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
        StringBuilder T = outline.m3646T("XJLangVoiceModel(keyid=");
        T.append(this.keyid);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
