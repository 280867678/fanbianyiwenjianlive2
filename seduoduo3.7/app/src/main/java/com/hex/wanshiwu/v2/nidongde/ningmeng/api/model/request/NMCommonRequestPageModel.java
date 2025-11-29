package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMCommonRequestPageModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel */
/* loaded from: classes2.dex */
public final class NMCommonRequestPageModel {
    public final int page;
    public final int pageSize;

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

    @NotNull
    public final NMCommonRequestPageModel copy(int i, int i2) {
        return new NMCommonRequestPageModel(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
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
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (hashCode * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "NMCommonRequestPageModel(page=" + this.page + ", pageSize=" + this.pageSize + ')';
    }
}
