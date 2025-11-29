package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTV2NavInfoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTV2NavInfo */
/* loaded from: classes.dex */
public final class MTV2NavInfo {
    private final int type_id;
    private final String type_name;

    public MTV2NavInfo(int i, String str) {
        C5964j.m2153e(str, "type_name");
        this.type_id = i;
        this.type_name = str;
    }

    public static /* synthetic */ MTV2NavInfo copy$default(MTV2NavInfo mTV2NavInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mTV2NavInfo.type_id;
        }
        if ((i2 & 2) != 0) {
            str = mTV2NavInfo.type_name;
        }
        return mTV2NavInfo.copy(i, str);
    }

    public final int component1() {
        return this.type_id;
    }

    public final String component2() {
        return this.type_name;
    }

    public final MTV2NavInfo copy(int i, String str) {
        C5964j.m2153e(str, "type_name");
        return new MTV2NavInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTV2NavInfo)) {
            return false;
        }
        MTV2NavInfo mTV2NavInfo = (MTV2NavInfo) obj;
        return this.type_id == mTV2NavInfo.type_id && C5964j.m2157a(this.type_name, mTV2NavInfo.type_name);
    }

    public final int getType_id() {
        return this.type_id;
    }

    public final String getType_name() {
        return this.type_name;
    }

    public int hashCode() {
        return this.type_name.hashCode() + (Integer.hashCode(this.type_id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MTV2NavInfo(type_id=");
        T.append(this.type_id);
        T.append(", type_name=");
        return outline.m3654L(T, this.type_name, ')');
    }
}
