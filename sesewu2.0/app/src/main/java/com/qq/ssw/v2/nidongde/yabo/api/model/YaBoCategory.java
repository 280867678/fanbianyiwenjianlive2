package com.qq.ssw.v2.nidongde.yabo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoCategory */
/* loaded from: classes.dex */
public final class YaBoCategory {

    /* renamed from: id */
    private final String f3074id;
    private final String name;

    public YaBoCategory(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "id");
        this.name = str;
        this.f3074id = str2;
    }

    public static /* synthetic */ YaBoCategory copy$default(YaBoCategory yaBoCategory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yaBoCategory.name;
        }
        if ((i & 2) != 0) {
            str2 = yaBoCategory.f3074id;
        }
        return yaBoCategory.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.f3074id;
    }

    public final YaBoCategory copy(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "id");
        return new YaBoCategory(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoCategory)) {
            return false;
        }
        YaBoCategory yaBoCategory = (YaBoCategory) obj;
        return C5964j.m2157a(this.name, yaBoCategory.name) && C5964j.m2157a(this.f3074id, yaBoCategory.f3074id);
    }

    public final String getId() {
        return this.f3074id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.f3074id.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YaBoCategory(name=");
        T.append(this.name);
        T.append(", id=");
        return outline.m3654L(T, this.f3074id, ')');
    }
}
