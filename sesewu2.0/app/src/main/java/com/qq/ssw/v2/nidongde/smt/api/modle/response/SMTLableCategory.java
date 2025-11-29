package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTLabel */
/* loaded from: classes.dex */
public final class SMTLableCategory {
    private final String label;
    private final String value;

    public SMTLableCategory(String str, String str2) {
        C5964j.m2153e(str, "label");
        C5964j.m2153e(str2, "value");
        this.label = str;
        this.value = str2;
    }

    public static /* synthetic */ SMTLableCategory copy$default(SMTLableCategory sMTLabel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sMTLabel.label;
        }
        if ((i & 2) != 0) {
            str2 = sMTLabel.value;
        }
        return sMTLabel.copy(str, str2);
    }

    public final String component1() {
        return this.label;
    }

    public final String component2() {
        return this.value;
    }

    public final SMTLableCategory copy(String str, String str2) {
        C5964j.m2153e(str, "label");
        C5964j.m2153e(str2, "value");
        return new SMTLableCategory(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTLableCategory)) {
            return false;
        }
        SMTLableCategory sMTLabel = (SMTLableCategory) obj;
        return C5964j.m2157a(this.label, sMTLabel.label) && C5964j.m2157a(this.value, sMTLabel.value);
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.label.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTLabel(label=");
        T.append(this.label);
        T.append(", value=");
        return outline.m3654L(T, this.value, ')');
    }
}
