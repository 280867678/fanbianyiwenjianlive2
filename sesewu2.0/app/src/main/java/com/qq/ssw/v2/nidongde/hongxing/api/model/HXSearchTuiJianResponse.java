package com.qq.ssw.v2.nidongde.hongxing.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXSearchTuiJianResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse */
/* loaded from: classes.dex */
public final class HXSearchTuiJianResponse {
    private final List<HXVideo> hot_list;
    private final List<String> key_words;

    public HXSearchTuiJianResponse(List<HXVideo> list, List<String> list2) {
        C5964j.m2153e(list, "hot_list");
        C5964j.m2153e(list2, "key_words");
        this.hot_list = list;
        this.key_words = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXSearchTuiJianResponse copy$default(HXSearchTuiJianResponse hXSearchTuiJianResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hXSearchTuiJianResponse.hot_list;
        }
        if ((i & 2) != 0) {
            list2 = hXSearchTuiJianResponse.key_words;
        }
        return hXSearchTuiJianResponse.copy(list, list2);
    }

    public final List<HXVideo> component1() {
        return this.hot_list;
    }

    public final List<String> component2() {
        return this.key_words;
    }

    public final HXSearchTuiJianResponse copy(List<HXVideo> list, List<String> list2) {
        C5964j.m2153e(list, "hot_list");
        C5964j.m2153e(list2, "key_words");
        return new HXSearchTuiJianResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXSearchTuiJianResponse)) {
            return false;
        }
        HXSearchTuiJianResponse hXSearchTuiJianResponse = (HXSearchTuiJianResponse) obj;
        return C5964j.m2157a(this.hot_list, hXSearchTuiJianResponse.hot_list) && C5964j.m2157a(this.key_words, hXSearchTuiJianResponse.key_words);
    }

    public final List<HXVideo> getHot_list() {
        return this.hot_list;
    }

    public final List<String> getKey_words() {
        return this.key_words;
    }

    public int hashCode() {
        return this.key_words.hashCode() + (this.hot_list.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXSearchTuiJianResponse(hot_list=");
        T.append(this.hot_list);
        T.append(", key_words=");
        return outline.m3651O(T, this.key_words, ')');
    }
}
