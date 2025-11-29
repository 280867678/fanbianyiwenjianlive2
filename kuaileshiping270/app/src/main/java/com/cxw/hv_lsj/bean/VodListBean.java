package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VodListBean {
    public final String domain;
    public final List<C1005T> list;
    public final int total;
    public final String videoDomain;

    public VodListBean(String str, List<C1005T> list, int i, String str2) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        C1907tw.OooO0o0(str2, "videoDomain");
        this.domain = str;
        this.list = list;
        this.total = i;
        this.videoDomain = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VodListBean copy$default(VodListBean vodListBean, String str, List list, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vodListBean.domain;
        }
        if ((i2 & 2) != 0) {
            list = vodListBean.list;
        }
        if ((i2 & 4) != 0) {
            i = vodListBean.total;
        }
        if ((i2 & 8) != 0) {
            str2 = vodListBean.videoDomain;
        }
        return vodListBean.copy(str, list, i, str2);
    }

    public final String component1() {
        return this.domain;
    }

    public final List<C1005T> component2() {
        return this.list;
    }

    public final int component3() {
        return this.total;
    }

    public final String component4() {
        return this.videoDomain;
    }

    public final VodListBean copy(String str, List<C1005T> list, int i, String str2) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        C1907tw.OooO0o0(str2, "videoDomain");
        return new VodListBean(str, list, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodListBean)) {
            return false;
        }
        VodListBean vodListBean = (VodListBean) obj;
        return C1907tw.OooO00o(this.domain, vodListBean.domain) && C1907tw.OooO00o(this.list, vodListBean.list) && this.total == vodListBean.total && C1907tw.OooO00o(this.videoDomain, vodListBean.videoDomain);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<C1005T> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public final String getVideoDomain() {
        return this.videoDomain;
    }

    public int hashCode() {
        String str = this.domain;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<C1005T> list = this.list;
        int hashCode2 = (((hashCode + (list != null ? list.hashCode() : 0)) * 31) + this.total) * 31;
        String str2 = this.videoDomain;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "VodListBean(domain=" + this.domain + ", list=" + this.list + ", total=" + this.total + ", videoDomain=" + this.videoDomain + ")";
    }
}
