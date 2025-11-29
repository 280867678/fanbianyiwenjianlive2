package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTLableCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTLabelCategory */
/* loaded from: classes.dex */
public final class SMTLabelCategory {
    private final List<SMTLableCategory> items;
    private final String name;

    public SMTLabelCategory(String str, List<SMTLableCategory> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "items");
        this.name = str;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTLabelCategory copy$default(SMTLabelCategory sMTLabelCategory, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sMTLabelCategory.name;
        }
        if ((i & 2) != 0) {
            list = sMTLabelCategory.items;
        }
        return sMTLabelCategory.copy(str, list);
    }

    public final String component1() {
        return this.name;
    }

    public final List<SMTLableCategory> component2() {
        return this.items;
    }

    public final SMTLabelCategory copy(String str, List<SMTLableCategory> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "items");
        return new SMTLabelCategory(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTLabelCategory)) {
            return false;
        }
        SMTLabelCategory sMTLabelCategory = (SMTLabelCategory) obj;
        return C5964j.m2157a(this.name, sMTLabelCategory.name) && C5964j.m2157a(this.items, sMTLabelCategory.items);
    }

    public final List<SMTLableCategory> getItems() {
        return this.items;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.items.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTLabelCategory(name=");
        T.append(this.name);
        T.append(", items=");
        return outline.m3651O(T, this.items, ')');
    }
}
