package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class HomeRecommendBean {
    public final String domain;
    public final List<C1005T> list;
    public final String videoDomain;

    public HomeRecommendBean(String str, List<C1005T> list, String str2) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        C1907tw.OooO0o0(str2, "videoDomain");
        this.domain = str;
        this.list = list;
        this.videoDomain = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeRecommendBean copy$default(HomeRecommendBean homeRecommendBean, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = homeRecommendBean.domain;
        }
        if ((i & 2) != 0) {
            list = homeRecommendBean.list;
        }
        if ((i & 4) != 0) {
            str2 = homeRecommendBean.videoDomain;
        }
        return homeRecommendBean.copy(str, list, str2);
    }

    public final String component1() {
        return this.domain;
    }

    public final List<C1005T> component2() {
        return this.list;
    }

    public final String component3() {
        return this.videoDomain;
    }

    public final HomeRecommendBean copy(String str, List<C1005T> list, String str2) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        C1907tw.OooO0o0(str2, "videoDomain");
        return new HomeRecommendBean(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeRecommendBean)) {
            return false;
        }
        HomeRecommendBean homeRecommendBean = (HomeRecommendBean) obj;
        return C1907tw.OooO00o(this.domain, homeRecommendBean.domain) && C1907tw.OooO00o(this.list, homeRecommendBean.list) && C1907tw.OooO00o(this.videoDomain, homeRecommendBean.videoDomain);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<C1005T> getList() {
        return this.list;
    }

    public final String getVideoDomain() {
        return this.videoDomain;
    }

    public int hashCode() {
        String str = this.domain;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<C1005T> list = this.list;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.videoDomain;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "HomeRecommendBean(domain=" + this.domain + ", list=" + this.list + ", videoDomain=" + this.videoDomain + ")";
    }
}
