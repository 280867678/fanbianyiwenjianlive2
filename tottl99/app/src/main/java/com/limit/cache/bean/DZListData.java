package com.limit.cache.bean;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class DZListData {
    private final boolean hasNextPage;
    private final List<DzData> list;
    private final int pageSize;

    public DZListData(boolean z, int i, List<DzData> list) {
        C7234l.m30617e(list, "list");
        this.hasNextPage = z;
        this.pageSize = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DZListData copy$default(DZListData dZListData, boolean z, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = dZListData.hasNextPage;
        }
        if ((i2 & 2) != 0) {
            i = dZListData.pageSize;
        }
        if ((i2 & 4) != 0) {
            list = dZListData.list;
        }
        return dZListData.copy(z, i, list);
    }

    public final boolean component1() {
        return this.hasNextPage;
    }

    public final int component2() {
        return this.pageSize;
    }

    public final List<DzData> component3() {
        return this.list;
    }

    public final DZListData copy(boolean z, int i, List<DzData> list) {
        C7234l.m30617e(list, "list");
        return new DZListData(z, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DZListData)) {
            return false;
        }
        DZListData dZListData = (DZListData) obj;
        return this.hasNextPage == dZListData.hasNextPage && this.pageSize == dZListData.pageSize && C7234l.m30613a(this.list, dZListData.list);
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<DzData> getList() {
        return this.list;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        boolean z = this.hasNextPage;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return (((i * 31) + this.pageSize) * 31) + this.list.hashCode();
    }

    public String toString() {
        return "DZListData(hasNextPage=" + this.hasNextPage + ", pageSize=" + this.pageSize + ", list=" + this.list + ')';
    }
}
