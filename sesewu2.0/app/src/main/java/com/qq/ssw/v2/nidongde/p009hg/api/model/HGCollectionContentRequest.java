package com.qq.ssw.v2.nidongde.p009hg.api.model;

import tencent.p583s1.outline;

/* compiled from: HGCollectionContentRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGCollectionContentRequest */
/* loaded from: classes.dex */
public final class HGCollectionContentRequest {
    private final int navCls;
    private final int navId;
    private final int pageNo;
    private final int pageSize;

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

    public final HGCollectionContentRequest copy(int i, int i2, int i3, int i4) {
        return new HGCollectionContentRequest(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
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
        return Integer.hashCode(this.pageSize) + outline.m3637b(this.pageNo, outline.m3637b(this.navCls, Integer.hashCode(this.navId) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGCollectionContentRequest(navId=");
        T.append(this.navId);
        T.append(", navCls=");
        T.append(this.navCls);
        T.append(", pageNo=");
        T.append(this.pageNo);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }
}
