package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import tencent.p583s1.outline;

/* compiled from: NMCommonRequestPageModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel */
/* loaded from: classes.dex */
public final class NMCommonRequestPageModel {
    private final int page;
    private final int pageSize;

    public NMCommonRequestPageModel(int i, int i2) {
        this.page = i;
        this.pageSize = i2;
    }

    public static /* synthetic */ NMCommonRequestPageModel copy$default(NMCommonRequestPageModel nMCommonRequestPageModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = nMCommonRequestPageModel.page;
        }
        if ((i3 & 2) != 0) {
            i2 = nMCommonRequestPageModel.pageSize;
        }
        return nMCommonRequestPageModel.copy(i, i2);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.pageSize;
    }

    public final NMCommonRequestPageModel copy(int i, int i2) {
        return new NMCommonRequestPageModel(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMCommonRequestPageModel)) {
            return false;
        }
        NMCommonRequestPageModel nMCommonRequestPageModel = (NMCommonRequestPageModel) obj;
        return this.page == nMCommonRequestPageModel.page && this.pageSize == nMCommonRequestPageModel.pageSize;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.pageSize) + (Integer.hashCode(this.page) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NMCommonRequestPageModel(page=");
        T.append(this.page);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }
}
