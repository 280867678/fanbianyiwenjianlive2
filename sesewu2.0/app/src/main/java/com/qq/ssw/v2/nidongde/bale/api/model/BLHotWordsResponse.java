package com.qq.ssw.v2.nidongde.bale.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BLHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.api.model.BLHotWordsResponse */
/* loaded from: classes.dex */
public final class BLHotWordsResponse {
    private final List<BLHotWord> hot;
    private final List<BLHotWord> recommend;

    public BLHotWordsResponse(List<BLHotWord> list, List<BLHotWord> list2) {
        C5964j.m2153e(list, "hot");
        C5964j.m2153e(list2, "recommend");
        this.hot = list;
        this.recommend = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLHotWordsResponse copy$default(BLHotWordsResponse bLHotWordsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = bLHotWordsResponse.hot;
        }
        if ((i & 2) != 0) {
            list2 = bLHotWordsResponse.recommend;
        }
        return bLHotWordsResponse.copy(list, list2);
    }

    public final List<BLHotWord> component1() {
        return this.hot;
    }

    public final List<BLHotWord> component2() {
        return this.recommend;
    }

    public final BLHotWordsResponse copy(List<BLHotWord> list, List<BLHotWord> list2) {
        C5964j.m2153e(list, "hot");
        C5964j.m2153e(list2, "recommend");
        return new BLHotWordsResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLHotWordsResponse)) {
            return false;
        }
        BLHotWordsResponse bLHotWordsResponse = (BLHotWordsResponse) obj;
        return C5964j.m2157a(this.hot, bLHotWordsResponse.hot) && C5964j.m2157a(this.recommend, bLHotWordsResponse.recommend);
    }

    public final List<BLHotWord> getHot() {
        return this.hot;
    }

    public final List<BLHotWord> getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        return this.recommend.hashCode() + (this.hot.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BLHotWordsResponse(hot=");
        T.append(this.hot);
        T.append(", recommend=");
        return outline.m3651O(T, this.recommend, ')');
    }
}
