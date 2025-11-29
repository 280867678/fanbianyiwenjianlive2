package com.qq.ssw.v2.nidongde.yaojing.api.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJCategory */
/* loaded from: classes.dex */
public final class YJCategory {
    private final String cid;
    private final String name;

    public YJCategory(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "cid");
        this.name = str;
        this.cid = str2;
    }

    public static /* synthetic */ YJCategory copy$default(YJCategory yJCategory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yJCategory.name;
        }
        if ((i & 2) != 0) {
            str2 = yJCategory.cid;
        }
        return yJCategory.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.cid;
    }

    public final YJCategory copy(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "cid");
        return new YJCategory(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJCategory)) {
            return false;
        }
        YJCategory yJCategory = (YJCategory) obj;
        return C5964j.m2157a(this.name, yJCategory.name) && C5964j.m2157a(this.cid, yJCategory.cid);
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.cid.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJCategory(name=");
        T.append(this.name);
        T.append(", cid=");
        return outline.m3654L(T, this.cid, ')');
    }
}
