package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BangBangTangVideoConfigResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangCategory */
/* loaded from: classes.dex */
public final class BangBangTangCategory {

    /* renamed from: id */
    private final int f2716id;
    private final String name;

    public BangBangTangCategory(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2716id = i;
        this.name = str;
    }

    public static /* synthetic */ BangBangTangCategory copy$default(BangBangTangCategory bangBangTangCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bangBangTangCategory.f2716id;
        }
        if ((i2 & 2) != 0) {
            str = bangBangTangCategory.name;
        }
        return bangBangTangCategory.copy(i, str);
    }

    public final int component1() {
        return this.f2716id;
    }

    public final String component2() {
        return this.name;
    }

    public final BangBangTangCategory copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new BangBangTangCategory(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BangBangTangCategory)) {
            return false;
        }
        BangBangTangCategory bangBangTangCategory = (BangBangTangCategory) obj;
        return this.f2716id == bangBangTangCategory.f2716id && C5964j.m2157a(this.name, bangBangTangCategory.name);
    }

    public final int getId() {
        return this.f2716id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2716id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BangBangTangCategory(id=");
        T.append(this.f2716id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
