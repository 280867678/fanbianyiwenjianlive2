package com.qq.ssw.v2.nidongde.qiukui.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiCategory */
/* loaded from: classes.dex */
public final class QiuKuiCategory {

    /* renamed from: id */
    private final int f2911id;
    private final String name;

    public QiuKuiCategory(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2911id = i;
        this.name = str;
    }

    public static /* synthetic */ QiuKuiCategory copy$default(QiuKuiCategory qiuKuiCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qiuKuiCategory.f2911id;
        }
        if ((i2 & 2) != 0) {
            str = qiuKuiCategory.name;
        }
        return qiuKuiCategory.copy(i, str);
    }

    public final int component1() {
        return this.f2911id;
    }

    public final String component2() {
        return this.name;
    }

    public final QiuKuiCategory copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new QiuKuiCategory(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiCategory)) {
            return false;
        }
        QiuKuiCategory qiuKuiCategory = (QiuKuiCategory) obj;
        return this.f2911id == qiuKuiCategory.f2911id && C5964j.m2157a(this.name, qiuKuiCategory.name);
    }

    public final int getId() {
        return this.f2911id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2911id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiuKuiCategory(id=");
        T.append(this.f2911id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
