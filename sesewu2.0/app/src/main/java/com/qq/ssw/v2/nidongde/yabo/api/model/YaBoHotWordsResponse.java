package com.qq.ssw.v2.nidongde.yabo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YaBoHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWordsResponse */
/* loaded from: classes.dex */
public final class YaBoHotWordsResponse {
    private final List<YaBoHotWord> hot;

    public YaBoHotWordsResponse(List<YaBoHotWord> list) {
        C5964j.m2153e(list, "hot");
        this.hot = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoHotWordsResponse copy$default(YaBoHotWordsResponse yaBoHotWordsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yaBoHotWordsResponse.hot;
        }
        return yaBoHotWordsResponse.copy(list);
    }

    public final List<YaBoHotWord> component1() {
        return this.hot;
    }

    public final YaBoHotWordsResponse copy(List<YaBoHotWord> list) {
        C5964j.m2153e(list, "hot");
        return new YaBoHotWordsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YaBoHotWordsResponse) && C5964j.m2157a(this.hot, ((YaBoHotWordsResponse) obj).hot);
    }

    public final List<YaBoHotWord> getHot() {
        return this.hot;
    }

    public int hashCode() {
        return this.hot.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("YaBoHotWordsResponse(hot="), this.hot, ')');
    }
}
