package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouConfig.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouConfig */
/* loaded from: classes.dex */
public final class KuaiGouConfig {
    private final String douyin;
    private final String searchplay;
    private final String searchsite;
    private final String ttt;
    private final List<KuaiGouStyle> video1;
    private final List<KuaiGouStyle> video2;
    private final List<KuaiGouStyle> video3;
    private final List<KuaiGouStyle> video4;
    private final String zhibo;

    public KuaiGouConfig(String str, String str2, String str3, String str4, String str5, List<KuaiGouStyle> list, List<KuaiGouStyle> list2, List<KuaiGouStyle> list3, List<KuaiGouStyle> list4) {
        C5964j.m2153e(str, "zhibo");
        C5964j.m2153e(str2, "douyin");
        C5964j.m2153e(str3, "searchsite");
        C5964j.m2153e(str4, "searchplay");
        C5964j.m2153e(str5, "ttt");
        this.zhibo = str;
        this.douyin = str2;
        this.searchsite = str3;
        this.searchplay = str4;
        this.ttt = str5;
        this.video1 = list;
        this.video2 = list2;
        this.video3 = list3;
        this.video4 = list4;
    }

    public final String component1() {
        return this.zhibo;
    }

    public final String component2() {
        return this.douyin;
    }

    public final String component3() {
        return this.searchsite;
    }

    public final String component4() {
        return this.searchplay;
    }

    public final String component5() {
        return this.ttt;
    }

    public final List<KuaiGouStyle> component6() {
        return this.video1;
    }

    public final List<KuaiGouStyle> component7() {
        return this.video2;
    }

    public final List<KuaiGouStyle> component8() {
        return this.video3;
    }

    public final List<KuaiGouStyle> component9() {
        return this.video4;
    }

    public final KuaiGouConfig copy(String str, String str2, String str3, String str4, String str5, List<KuaiGouStyle> list, List<KuaiGouStyle> list2, List<KuaiGouStyle> list3, List<KuaiGouStyle> list4) {
        C5964j.m2153e(str, "zhibo");
        C5964j.m2153e(str2, "douyin");
        C5964j.m2153e(str3, "searchsite");
        C5964j.m2153e(str4, "searchplay");
        C5964j.m2153e(str5, "ttt");
        return new KuaiGouConfig(str, str2, str3, str4, str5, list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouConfig)) {
            return false;
        }
        KuaiGouConfig kuaiGouConfig = (KuaiGouConfig) obj;
        return C5964j.m2157a(this.zhibo, kuaiGouConfig.zhibo) && C5964j.m2157a(this.douyin, kuaiGouConfig.douyin) && C5964j.m2157a(this.searchsite, kuaiGouConfig.searchsite) && C5964j.m2157a(this.searchplay, kuaiGouConfig.searchplay) && C5964j.m2157a(this.ttt, kuaiGouConfig.ttt) && C5964j.m2157a(this.video1, kuaiGouConfig.video1) && C5964j.m2157a(this.video2, kuaiGouConfig.video2) && C5964j.m2157a(this.video3, kuaiGouConfig.video3) && C5964j.m2157a(this.video4, kuaiGouConfig.video4);
    }

    public final String getDouyin() {
        return this.douyin;
    }

    public final String getSearchplay() {
        return this.searchplay;
    }

    public final String getSearchsite() {
        return this.searchsite;
    }

    public final String getTtt() {
        return this.ttt;
    }

    public final List<KuaiGouStyle> getVideo1() {
        return this.video1;
    }

    public final List<KuaiGouStyle> getVideo2() {
        return this.video2;
    }

    public final List<KuaiGouStyle> getVideo3() {
        return this.video3;
    }

    public final List<KuaiGouStyle> getVideo4() {
        return this.video4;
    }

    public final String getZhibo() {
        return this.zhibo;
    }

    public int hashCode() {
        int S = outline.m3647S(this.ttt, outline.m3647S(this.searchplay, outline.m3647S(this.searchsite, outline.m3647S(this.douyin, this.zhibo.hashCode() * 31, 31), 31), 31), 31);
        List<KuaiGouStyle> list = this.video1;
        int i = 0;
        int hashCode = (S + (list == null ? 0 : list.hashCode())) * 31;
        List<KuaiGouStyle> list2 = this.video2;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<KuaiGouStyle> list3 = this.video3;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<KuaiGouStyle> list4 = this.video4;
        if (list4 != null) {
            i = list4.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KuaiGouConfig(zhibo=");
        T.append(this.zhibo);
        T.append(", douyin=");
        T.append(this.douyin);
        T.append(", searchsite=");
        T.append(this.searchsite);
        T.append(", searchplay=");
        T.append(this.searchplay);
        T.append(", ttt=");
        T.append(this.ttt);
        T.append(", video1=");
        T.append(this.video1);
        T.append(", video2=");
        T.append(this.video2);
        T.append(", video3=");
        T.append(this.video3);
        T.append(", video4=");
        return outline.m3651O(T, this.video4, ')');
    }
}
