package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class CoverTitlesEntity {
    public final List<CoverTitleEntity> data;
    public final List<CoverTitleEntity> list;
    public final int total;

    public CoverTitlesEntity(List<CoverTitleEntity> list, List<CoverTitleEntity> list2, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(list2, "list");
        this.data = list;
        this.list = list2;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoverTitlesEntity copy$default(CoverTitlesEntity coverTitlesEntity, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = coverTitlesEntity.data;
        }
        if ((i2 & 2) != 0) {
            list2 = coverTitlesEntity.list;
        }
        if ((i2 & 4) != 0) {
            i = coverTitlesEntity.total;
        }
        return coverTitlesEntity.copy(list, list2, i);
    }

    public final List<CoverTitleEntity> component1() {
        return this.data;
    }

    public final List<CoverTitleEntity> component2() {
        return this.list;
    }

    public final int component3() {
        return this.total;
    }

    public final CoverTitlesEntity copy(List<CoverTitleEntity> list, List<CoverTitleEntity> list2, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(list2, "list");
        return new CoverTitlesEntity(list, list2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverTitlesEntity)) {
            return false;
        }
        CoverTitlesEntity coverTitlesEntity = (CoverTitlesEntity) obj;
        return C1907tw.OooO00o(this.data, coverTitlesEntity.data) && C1907tw.OooO00o(this.list, coverTitlesEntity.list) && this.total == coverTitlesEntity.total;
    }

    public final List<CoverTitleEntity> getData() {
        return this.data;
    }

    public final List<CoverTitleEntity> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<CoverTitleEntity> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<CoverTitleEntity> list2 = this.list;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return ((hashCode + i) * 31) + this.total;
    }

    public String toString() {
        return "CoverTitlesEntity(data=" + this.data + ", list=" + this.list + ", total=" + this.total + ")";
    }
}
