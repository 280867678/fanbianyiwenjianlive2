package com.qq.ssw.v2.nidongde.hongxing.api.model;

import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXHomeIndexModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXHomeIndexModel */
/* loaded from: classes.dex */
public final class HXHomeIndexModel {
    private final HXHomeIndexModuleModel head;
    private final HXHomeIndexModuleModel may;
    private final List<HXHomeIndexModuleModel> module;

    public HXHomeIndexModel(HXHomeIndexModuleModel hXHomeIndexModuleModel, HXHomeIndexModuleModel hXHomeIndexModuleModel2, List<HXHomeIndexModuleModel> list) {
        C5964j.m2153e(hXHomeIndexModuleModel, "head");
        C5964j.m2153e(hXHomeIndexModuleModel2, "may");
        C5964j.m2153e(list, UMCommonContent.f4366d);
        this.head = hXHomeIndexModuleModel;
        this.may = hXHomeIndexModuleModel2;
        this.module = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXHomeIndexModel copy$default(HXHomeIndexModel hXHomeIndexModel, HXHomeIndexModuleModel hXHomeIndexModuleModel, HXHomeIndexModuleModel hXHomeIndexModuleModel2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            hXHomeIndexModuleModel = hXHomeIndexModel.head;
        }
        if ((i & 2) != 0) {
            hXHomeIndexModuleModel2 = hXHomeIndexModel.may;
        }
        if ((i & 4) != 0) {
            list = hXHomeIndexModel.module;
        }
        return hXHomeIndexModel.copy(hXHomeIndexModuleModel, hXHomeIndexModuleModel2, list);
    }

    public final HXHomeIndexModuleModel component1() {
        return this.head;
    }

    public final HXHomeIndexModuleModel component2() {
        return this.may;
    }

    public final List<HXHomeIndexModuleModel> component3() {
        return this.module;
    }

    public final HXHomeIndexModel copy(HXHomeIndexModuleModel hXHomeIndexModuleModel, HXHomeIndexModuleModel hXHomeIndexModuleModel2, List<HXHomeIndexModuleModel> list) {
        C5964j.m2153e(hXHomeIndexModuleModel, "head");
        C5964j.m2153e(hXHomeIndexModuleModel2, "may");
        C5964j.m2153e(list, UMCommonContent.f4366d);
        return new HXHomeIndexModel(hXHomeIndexModuleModel, hXHomeIndexModuleModel2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXHomeIndexModel)) {
            return false;
        }
        HXHomeIndexModel hXHomeIndexModel = (HXHomeIndexModel) obj;
        return C5964j.m2157a(this.head, hXHomeIndexModel.head) && C5964j.m2157a(this.may, hXHomeIndexModel.may) && C5964j.m2157a(this.module, hXHomeIndexModel.module);
    }

    public final HXHomeIndexModuleModel getHead() {
        return this.head;
    }

    public final HXHomeIndexModuleModel getMay() {
        return this.may;
    }

    public final List<HXHomeIndexModuleModel> getModule() {
        return this.module;
    }

    public int hashCode() {
        int hashCode = this.may.hashCode();
        return this.module.hashCode() + ((hashCode + (this.head.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXHomeIndexModel(head=");
        T.append(this.head);
        T.append(", may=");
        T.append(this.may);
        T.append(", module=");
        return outline.m3651O(T, this.module, ')');
    }
}
