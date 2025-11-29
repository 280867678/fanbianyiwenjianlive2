package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NMSearchRequestPageModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMSearchRequestPageModel */
/* loaded from: classes.dex */
public final class NMSearchRequestPageModel {
    private final int page;
    private final int pageSize;
    private final String searchValue;

    public NMSearchRequestPageModel(int i, int i2, String str) {
        C5964j.m2153e(str, "searchValue");
        this.page = i;
        this.pageSize = i2;
        this.searchValue = str;
    }

    public static /* synthetic */ NMSearchRequestPageModel copy$default(NMSearchRequestPageModel nMSearchRequestPageModel, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = nMSearchRequestPageModel.page;
        }
        if ((i3 & 2) != 0) {
            i2 = nMSearchRequestPageModel.pageSize;
        }
        if ((i3 & 4) != 0) {
            str = nMSearchRequestPageModel.searchValue;
        }
        return nMSearchRequestPageModel.copy(i, i2, str);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.pageSize;
    }

    public final String component3() {
        return this.searchValue;
    }

    public final NMSearchRequestPageModel copy(int i, int i2, String str) {
        C5964j.m2153e(str, "searchValue");
        return new NMSearchRequestPageModel(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMSearchRequestPageModel)) {
            return false;
        }
        NMSearchRequestPageModel nMSearchRequestPageModel = (NMSearchRequestPageModel) obj;
        return this.page == nMSearchRequestPageModel.page && this.pageSize == nMSearchRequestPageModel.pageSize && C5964j.m2157a(this.searchValue, nMSearchRequestPageModel.searchValue);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getSearchValue() {
        return this.searchValue;
    }

    public int hashCode() {
        return this.searchValue.hashCode() + outline.m3637b(this.pageSize, Integer.hashCode(this.page) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NMSearchRequestPageModel(page=");
        T.append(this.page);
        T.append(", pageSize=");
        T.append(this.pageSize);
        T.append(", searchValue=");
        return outline.m3654L(T, this.searchValue, ')');
    }
}
