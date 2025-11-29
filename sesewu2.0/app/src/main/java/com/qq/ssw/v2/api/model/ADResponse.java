package com.qq.ssw.v2.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ADResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.ADResponse */
/* loaded from: classes.dex */
public final class ADResponse {
    private final List<ADModel> agent;
    private final List<ADModel> banner;
    private final List<ADModel> pop;
    private final List<SplashAD> splash;

    public ADResponse(List<ADModel> list, List<SplashAD> list2, List<ADModel> list3, List<ADModel> list4) {
        this.banner = list;
        this.splash = list2;
        this.pop = list3;
        this.agent = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ADResponse copy$default(ADResponse aDResponse, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aDResponse.banner;
        }
        if ((i & 2) != 0) {
            list2 = aDResponse.splash;
        }
        if ((i & 4) != 0) {
            list3 = aDResponse.pop;
        }
        if ((i & 8) != 0) {
            list4 = aDResponse.agent;
        }
        return aDResponse.copy(list, list2, list3, list4);
    }

    public final List<ADModel> component1() {
        return this.banner;
    }

    public final List<SplashAD> component2() {
        return this.splash;
    }

    public final List<ADModel> component3() {
        return this.pop;
    }

    public final List<ADModel> component4() {
        return this.agent;
    }

    public final ADResponse copy(List<ADModel> list, List<SplashAD> list2, List<ADModel> list3, List<ADModel> list4) {
        return new ADResponse(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ADResponse)) {
            return false;
        }
        ADResponse aDResponse = (ADResponse) obj;
        return C5964j.m2157a(this.banner, aDResponse.banner) && C5964j.m2157a(this.splash, aDResponse.splash) && C5964j.m2157a(this.pop, aDResponse.pop) && C5964j.m2157a(this.agent, aDResponse.agent);
    }

    public final List<ADModel> getAgent() {
        return this.agent;
    }

    public final List<ADModel> getBanner() {
        return this.banner;
    }

    public final List<ADModel> getPop() {
        return this.pop;
    }

    public final List<SplashAD> getSplash() {
        return this.splash;
    }

    public int hashCode() {
        List<ADModel> list = this.banner;
        int i = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<SplashAD> list2 = this.splash;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ADModel> list3 = this.pop;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<ADModel> list4 = this.agent;
        if (list4 != null) {
            i = list4.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ADResponse(banner=");
        T.append(this.banner);
        T.append(", splash=");
        T.append(this.splash);
        T.append(", pop=");
        T.append(this.pop);
        T.append(", agent=");
        return outline.m3651O(T, this.agent, ')');
    }
}
