package com.qq.ssw.v2.nidongde.qiukui.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiHomeCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel */
/* loaded from: classes.dex */
public final class QiuKuiHomeCategoryModel {

    /* renamed from: id */
    private final int f2912id;
    private final int is_ad;
    private final List<QiuKuiVideo> list;
    private final String name;

    public QiuKuiHomeCategoryModel(int i, String str, int i2, List<QiuKuiVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "list");
        this.f2912id = i;
        this.name = str;
        this.is_ad = i2;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiHomeCategoryModel copy$default(QiuKuiHomeCategoryModel qiuKuiHomeCategoryModel, int i, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = qiuKuiHomeCategoryModel.f2912id;
        }
        if ((i3 & 2) != 0) {
            str = qiuKuiHomeCategoryModel.name;
        }
        if ((i3 & 4) != 0) {
            i2 = qiuKuiHomeCategoryModel.is_ad;
        }
        if ((i3 & 8) != 0) {
            list = qiuKuiHomeCategoryModel.list;
        }
        return qiuKuiHomeCategoryModel.copy(i, str, i2, list);
    }

    public final int component1() {
        return this.f2912id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.is_ad;
    }

    public final List<QiuKuiVideo> component4() {
        return this.list;
    }

    public final QiuKuiHomeCategoryModel copy(int i, String str, int i2, List<QiuKuiVideo> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "list");
        return new QiuKuiHomeCategoryModel(i, str, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QiuKuiHomeCategoryModel)) {
            return false;
        }
        QiuKuiHomeCategoryModel qiuKuiHomeCategoryModel = (QiuKuiHomeCategoryModel) obj;
        return this.f2912id == qiuKuiHomeCategoryModel.f2912id && C5964j.m2157a(this.name, qiuKuiHomeCategoryModel.name) && this.is_ad == qiuKuiHomeCategoryModel.is_ad && C5964j.m2157a(this.list, qiuKuiHomeCategoryModel.list);
    }

    public final int getId() {
        return this.f2912id;
    }

    public final List<QiuKuiVideo> getList() {
        return this.list;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.list.hashCode() + outline.m3637b(this.is_ad, outline.m3647S(this.name, Integer.hashCode(this.f2912id) * 31, 31), 31);
    }

    public final int is_ad() {
        return this.is_ad;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("QiuKuiHomeCategoryModel(id=");
        T.append(this.f2912id);
        T.append(", name=");
        T.append(this.name);
        T.append(", is_ad=");
        T.append(this.is_ad);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
