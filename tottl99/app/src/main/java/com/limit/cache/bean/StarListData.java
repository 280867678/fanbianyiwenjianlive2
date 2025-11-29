package com.limit.cache.bean;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class StarListData {
    private final int category_id;
    private final List<Star> list;
    private final int sub_category_id;

    public StarListData(int i, List<Star> list, int i2) {
        this.category_id = i;
        this.list = list;
        this.sub_category_id = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StarListData copy$default(StarListData starListData, int i, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = starListData.category_id;
        }
        if ((i3 & 2) != 0) {
            list = starListData.list;
        }
        if ((i3 & 4) != 0) {
            i2 = starListData.sub_category_id;
        }
        return starListData.copy(i, list, i2);
    }

    public final int component1() {
        return this.category_id;
    }

    public final List<Star> component2() {
        return this.list;
    }

    public final int component3() {
        return this.sub_category_id;
    }

    public final StarListData copy(int i, List<Star> list, int i2) {
        return new StarListData(i, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StarListData)) {
            return false;
        }
        StarListData starListData = (StarListData) obj;
        return this.category_id == starListData.category_id && C7234l.m30613a(this.list, starListData.list) && this.sub_category_id == starListData.sub_category_id;
    }

    public final int getCategory_id() {
        return this.category_id;
    }

    public final List<Star> getList() {
        return this.list;
    }

    public final int getSub_category_id() {
        return this.sub_category_id;
    }

    public int hashCode() {
        int i = this.category_id * 31;
        List<Star> list = this.list;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + this.sub_category_id;
    }

    public String toString() {
        return "StarListData(category_id=" + this.category_id + ", list=" + this.list + ", sub_category_id=" + this.sub_category_id + ')';
    }
}
