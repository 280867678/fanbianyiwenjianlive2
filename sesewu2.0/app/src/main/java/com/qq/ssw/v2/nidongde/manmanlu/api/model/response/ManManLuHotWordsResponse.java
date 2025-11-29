package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHotWordsResponse */
/* loaded from: classes.dex */
public final class ManManLuHotWordsResponse {
    private final List<String> hot;
    private final List<String> recommend;

    public ManManLuHotWordsResponse(List<String> list, List<String> list2) {
        C5964j.m2153e(list, "hot");
        C5964j.m2153e(list2, "recommend");
        this.hot = list;
        this.recommend = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuHotWordsResponse copy$default(ManManLuHotWordsResponse manManLuHotWordsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = manManLuHotWordsResponse.hot;
        }
        if ((i & 2) != 0) {
            list2 = manManLuHotWordsResponse.recommend;
        }
        return manManLuHotWordsResponse.copy(list, list2);
    }

    public final List<String> component1() {
        return this.hot;
    }

    public final List<String> component2() {
        return this.recommend;
    }

    public final ManManLuHotWordsResponse copy(List<String> list, List<String> list2) {
        C5964j.m2153e(list, "hot");
        C5964j.m2153e(list2, "recommend");
        return new ManManLuHotWordsResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuHotWordsResponse)) {
            return false;
        }
        ManManLuHotWordsResponse manManLuHotWordsResponse = (ManManLuHotWordsResponse) obj;
        return C5964j.m2157a(this.hot, manManLuHotWordsResponse.hot) && C5964j.m2157a(this.recommend, manManLuHotWordsResponse.recommend);
    }

    public final List<String> getHot() {
        return this.hot;
    }

    public final List<String> getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        return this.recommend.hashCode() + (this.hot.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuHotWordsResponse(hot=");
        T.append(this.hot);
        T.append(", recommend=");
        return outline.m3651O(T, this.recommend, ')');
    }
}
