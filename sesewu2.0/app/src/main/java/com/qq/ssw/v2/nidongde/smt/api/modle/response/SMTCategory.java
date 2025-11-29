package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: SMTCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTCategory */
/* loaded from: classes.dex */
public final class SMTCategory {
    private final int cat_id;
    private final List<SMTVideo> list;
    private final String name;
    private final String type;

    public SMTCategory(String str, String str2, List<SMTVideo> list, int i) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "type");
        this.name = str;
        this.type = str2;
        this.list = list;
        this.cat_id = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTCategory copy$default(SMTCategory sMTCategory, String str, String str2, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sMTCategory.name;
        }
        if ((i2 & 2) != 0) {
            str2 = sMTCategory.type;
        }
        if ((i2 & 4) != 0) {
            list = sMTCategory.list;
        }
        if ((i2 & 8) != 0) {
            i = sMTCategory.cat_id;
        }
        return sMTCategory.copy(str, str2, list, i);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.type;
    }

    public final List<SMTVideo> component3() {
        return this.list;
    }

    public final int component4() {
        return this.cat_id;
    }

    public final SMTCategory copy(String str, String str2, List<SMTVideo> list, int i) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "type");
        return new SMTCategory(str, str2, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTCategory)) {
            return false;
        }
        SMTCategory sMTCategory = (SMTCategory) obj;
        return C5964j.m2157a(this.name, sMTCategory.name) && C5964j.m2157a(this.type, sMTCategory.type) && C5964j.m2157a(this.list, sMTCategory.list) && this.cat_id == sMTCategory.cat_id;
    }

    public final int getCat_id() {
        return this.cat_id;
    }

    public final List<SMTVideo> getList() {
        return this.list;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int S = outline.m3647S(this.type, this.name.hashCode() * 31, 31);
        List<SMTVideo> list = this.list;
        return Integer.hashCode(this.cat_id) + ((S + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTCategory(name=");
        T.append(this.name);
        T.append(", type=");
        T.append(this.type);
        T.append(", list=");
        T.append(this.list);
        T.append(", cat_id=");
        return outline.m3658H(T, this.cat_id, ')');
    }

    public /* synthetic */ SMTCategory(String str, String str2, List list, int i, int i2, DefaultConstructorMarker fVar) {
        this(str, (i2 & 2) != 0 ? "" : str2, list, (i2 & 8) != 0 ? 0 : i);
    }
}
