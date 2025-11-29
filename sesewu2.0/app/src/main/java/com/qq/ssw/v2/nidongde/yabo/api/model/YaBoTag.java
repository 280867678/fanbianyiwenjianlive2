package com.qq.ssw.v2.nidongde.yabo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoTag.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoTag */
/* loaded from: classes.dex */
public final class YaBoTag {

    /* renamed from: id */
    private final int f3076id;
    private final String title;

    public YaBoTag(int i, String str) {
        C5964j.m2153e(str, "title");
        this.f3076id = i;
        this.title = str;
    }

    public static /* synthetic */ YaBoTag copy$default(YaBoTag yaBoTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yaBoTag.f3076id;
        }
        if ((i2 & 2) != 0) {
            str = yaBoTag.title;
        }
        return yaBoTag.copy(i, str);
    }

    public final int component1() {
        return this.f3076id;
    }

    public final String component2() {
        return this.title;
    }

    public final YaBoTag copy(int i, String str) {
        C5964j.m2153e(str, "title");
        return new YaBoTag(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoTag)) {
            return false;
        }
        YaBoTag yaBoTag = (YaBoTag) obj;
        return this.f3076id == yaBoTag.f3076id && C5964j.m2157a(this.title, yaBoTag.title);
    }

    public final int getId() {
        return this.f3076id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + (Integer.hashCode(this.f3076id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YaBoTag(id=");
        T.append(this.f3076id);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
