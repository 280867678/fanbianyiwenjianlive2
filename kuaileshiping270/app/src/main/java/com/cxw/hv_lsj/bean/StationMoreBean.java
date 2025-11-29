package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class StationMoreBean {
    public final List<C1005T> data;
    public final String domain;
    public final int total;

    public StationMoreBean(List<C1005T> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StationMoreBean copy$default(StationMoreBean stationMoreBean, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = stationMoreBean.data;
        }
        if ((i2 & 2) != 0) {
            str = stationMoreBean.domain;
        }
        if ((i2 & 4) != 0) {
            i = stationMoreBean.total;
        }
        return stationMoreBean.copy(list, str, i);
    }

    public final List<C1005T> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final int component3() {
        return this.total;
    }

    public final StationMoreBean copy(List<C1005T> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new StationMoreBean(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StationMoreBean)) {
            return false;
        }
        StationMoreBean stationMoreBean = (StationMoreBean) obj;
        return C1907tw.OooO00o(this.data, stationMoreBean.data) && C1907tw.OooO00o(this.domain, stationMoreBean.domain) && this.total == stationMoreBean.total;
    }

    public final List<C1005T> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<C1005T> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.total;
    }

    public String toString() {
        return "StationMoreBean(data=" + this.data + ", domain=" + this.domain + ", total=" + this.total + ")";
    }
}
