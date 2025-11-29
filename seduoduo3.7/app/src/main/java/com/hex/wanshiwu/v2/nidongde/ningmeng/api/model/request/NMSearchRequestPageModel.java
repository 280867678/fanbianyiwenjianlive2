package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMSearchRequestPageModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMSearchRequestPageModel */
/* loaded from: classes2.dex */
public final class NMSearchRequestPageModel {
    public final int page;
    public final int pageSize;
    @NotNull
    public final String searchValue;

    public NMSearchRequestPageModel(int i, int i2, @NotNull String searchValue) {
        Intrinsics.m3923c(searchValue, "searchValue");
        this.page = i;
        this.pageSize = i2;
        this.searchValue = searchValue;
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

    @NotNull
    public final String component3() {
        return this.searchValue;
    }

    @NotNull
    public final NMSearchRequestPageModel copy(int i, int i2, @NotNull String searchValue) {
        Intrinsics.m3923c(searchValue, "searchValue");
        return new NMSearchRequestPageModel(i, i2, searchValue);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMSearchRequestPageModel)) {
            return false;
        }
        NMSearchRequestPageModel nMSearchRequestPageModel = (NMSearchRequestPageModel) obj;
        return this.page == nMSearchRequestPageModel.page && this.pageSize == nMSearchRequestPageModel.pageSize && Intrinsics.m3933a((Object) this.searchValue, (Object) nMSearchRequestPageModel.searchValue);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getSearchValue() {
        return this.searchValue;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((hashCode * 31) + hashCode2) * 31) + this.searchValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "NMSearchRequestPageModel(page=" + this.page + ", pageSize=" + this.pageSize + ", searchValue=" + this.searchValue + ')';
    }
}
