package com.qq.ssw.v2.nidongde.aiqu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: AiQuCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuCategoryModel */
/* loaded from: classes.dex */
public final class AiQuCategoryModel {

    /* renamed from: id */
    private final int f2697id;
    private final String name;
    private final int sort;

    public AiQuCategoryModel(int i, String str, int i2) {
        C5964j.m2153e(str, "name");
        this.f2697id = i;
        this.name = str;
        this.sort = i2;
    }

    public static /* synthetic */ AiQuCategoryModel copy$default(AiQuCategoryModel aiQuCategoryModel, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = aiQuCategoryModel.f2697id;
        }
        if ((i3 & 2) != 0) {
            str = aiQuCategoryModel.name;
        }
        if ((i3 & 4) != 0) {
            i2 = aiQuCategoryModel.sort;
        }
        return aiQuCategoryModel.copy(i, str, i2);
    }

    public final int component1() {
        return this.f2697id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.sort;
    }

    public final AiQuCategoryModel copy(int i, String str, int i2) {
        C5964j.m2153e(str, "name");
        return new AiQuCategoryModel(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuCategoryModel)) {
            return false;
        }
        AiQuCategoryModel aiQuCategoryModel = (AiQuCategoryModel) obj;
        return this.f2697id == aiQuCategoryModel.f2697id && C5964j.m2157a(this.name, aiQuCategoryModel.name) && this.sort == aiQuCategoryModel.sort;
    }

    public final int getId() {
        return this.f2697id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        return Integer.hashCode(this.sort) + outline.m3647S(this.name, Integer.hashCode(this.f2697id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuCategoryModel(id=");
        T.append(this.f2697id);
        T.append(", name=");
        T.append(this.name);
        T.append(", sort=");
        return outline.m3658H(T, this.sort, ')');
    }
}
