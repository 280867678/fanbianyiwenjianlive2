package com.qq.ssw.v2.nidongde.hongxing.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXHomeIndexModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXHomeIndexModuleModel */
/* loaded from: classes.dex */
public final class HXHomeIndexModuleModel {

    /* renamed from: id */
    private final int f2763id;
    private final List<HXVideo> lists;
    private final String title;

    public HXHomeIndexModuleModel(int i, String str, List<HXVideo> list) {
        C5964j.m2153e(str, "title");
        this.f2763id = i;
        this.title = str;
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXHomeIndexModuleModel copy$default(HXHomeIndexModuleModel hXHomeIndexModuleModel, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hXHomeIndexModuleModel.f2763id;
        }
        if ((i2 & 2) != 0) {
            str = hXHomeIndexModuleModel.title;
        }
        if ((i2 & 4) != 0) {
            list = hXHomeIndexModuleModel.lists;
        }
        return hXHomeIndexModuleModel.copy(i, str, list);
    }

    public final int component1() {
        return this.f2763id;
    }

    public final String component2() {
        return this.title;
    }

    public final List<HXVideo> component3() {
        return this.lists;
    }

    public final HXHomeIndexModuleModel copy(int i, String str, List<HXVideo> list) {
        C5964j.m2153e(str, "title");
        return new HXHomeIndexModuleModel(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXHomeIndexModuleModel)) {
            return false;
        }
        HXHomeIndexModuleModel hXHomeIndexModuleModel = (HXHomeIndexModuleModel) obj;
        return this.f2763id == hXHomeIndexModuleModel.f2763id && C5964j.m2157a(this.title, hXHomeIndexModuleModel.title) && C5964j.m2157a(this.lists, hXHomeIndexModuleModel.lists);
    }

    public final int getId() {
        return this.f2763id;
    }

    public final List<HXVideo> getLists() {
        return this.lists;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int S = outline.m3647S(this.title, Integer.hashCode(this.f2763id) * 31, 31);
        List<HXVideo> list = this.lists;
        return S + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXHomeIndexModuleModel(id=");
        T.append(this.f2763id);
        T.append(", title=");
        T.append(this.title);
        T.append(", lists=");
        return outline.m3651O(T, this.lists, ')');
    }
}
