package com.qq.ssw.v2.nidongde.wowo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoCategoryListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoCategory */
/* loaded from: classes.dex */
public final class WoWoCategory {

    /* renamed from: id */
    private final int f3012id;
    private final String name;

    public WoWoCategory(String str, int i) {
        C5964j.m2153e(str, "name");
        this.name = str;
        this.f3012id = i;
    }

    public static /* synthetic */ WoWoCategory copy$default(WoWoCategory woWoCategory, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = woWoCategory.name;
        }
        if ((i2 & 2) != 0) {
            i = woWoCategory.f3012id;
        }
        return woWoCategory.copy(str, i);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.f3012id;
    }

    public final WoWoCategory copy(String str, int i) {
        C5964j.m2153e(str, "name");
        return new WoWoCategory(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoCategory)) {
            return false;
        }
        WoWoCategory woWoCategory = (WoWoCategory) obj;
        return C5964j.m2157a(this.name, woWoCategory.name) && this.f3012id == woWoCategory.f3012id;
    }

    public final int getId() {
        return this.f3012id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Integer.hashCode(this.f3012id) + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoCategory(name=");
        T.append(this.name);
        T.append(", id=");
        return outline.m3658H(T, this.f3012id, ')');
    }
}
