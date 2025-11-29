package com.hex.wanshiwu.v2.nidongde.p357hg.api.model;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HGCollectionContentRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.api.model.HGCollectionContentRequest */
/* loaded from: classes2.dex */
public final class HGCollectionContentRequest {
    public final int navCls;
    public final int navId;
    public final int pageNo;
    public final int pageSize;

    public HGCollectionContentRequest(int i, int i2, int i3, int i4) {
        this.navId = i;
        this.navCls = i2;
        this.pageNo = i3;
        this.pageSize = i4;
    }

    public static /* synthetic */ HGCollectionContentRequest copy$default(HGCollectionContentRequest hGCollectionContentRequest, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = hGCollectionContentRequest.navId;
        }
        if ((i5 & 2) != 0) {
            i2 = hGCollectionContentRequest.navCls;
        }
        if ((i5 & 4) != 0) {
            i3 = hGCollectionContentRequest.pageNo;
        }
        if ((i5 & 8) != 0) {
            i4 = hGCollectionContentRequest.pageSize;
        }
        return hGCollectionContentRequest.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.navId;
    }

    public final int component2() {
        return this.navCls;
    }

    public final int component3() {
        return this.pageNo;
    }

    public final int component4() {
        return this.pageSize;
    }

    @NotNull
    public final HGCollectionContentRequest copy(int i, int i2, int i3, int i4) {
        return new HGCollectionContentRequest(i, i2, i3, i4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGCollectionContentRequest)) {
            return false;
        }
        HGCollectionContentRequest hGCollectionContentRequest = (HGCollectionContentRequest) obj;
        return this.navId == hGCollectionContentRequest.navId && this.navCls == hGCollectionContentRequest.navCls && this.pageNo == hGCollectionContentRequest.pageNo && this.pageSize == hGCollectionContentRequest.pageSize;
    }

    public final int getNavCls() {
        return this.navCls;
    }

    public final int getNavId() {
        return this.navId;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.navId).hashCode();
        hashCode2 = Integer.valueOf(this.navCls).hashCode();
        hashCode3 = Integer.valueOf(this.pageNo).hashCode();
        hashCode4 = Integer.valueOf(this.pageSize).hashCode();
        return (((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4;
    }

    @NotNull
    public String toString() {
        return "HGCollectionContentRequest(navId=" + this.navId + ", navCls=" + this.navCls + ", pageNo=" + this.pageNo + ", pageSize=" + this.pageSize + ')';
    }
}
