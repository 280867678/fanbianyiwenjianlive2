package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BangBangSimilarVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangSimilarVideoResponse */
/* loaded from: classes.dex */
public final class BangBangSimilarVideoResponse {
    private final List<BangBangVideo> linked_films;

    public BangBangSimilarVideoResponse(List<BangBangVideo> list) {
        C5964j.m2153e(list, "linked_films");
        this.linked_films = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BangBangSimilarVideoResponse copy$default(BangBangSimilarVideoResponse bangBangSimilarVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = bangBangSimilarVideoResponse.linked_films;
        }
        return bangBangSimilarVideoResponse.copy(list);
    }

    public final List<BangBangVideo> component1() {
        return this.linked_films;
    }

    public final BangBangSimilarVideoResponse copy(List<BangBangVideo> list) {
        C5964j.m2153e(list, "linked_films");
        return new BangBangSimilarVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BangBangSimilarVideoResponse) && C5964j.m2157a(this.linked_films, ((BangBangSimilarVideoResponse) obj).linked_films);
    }

    public final List<BangBangVideo> getLinked_films() {
        return this.linked_films;
    }

    public int hashCode() {
        return this.linked_films.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("BangBangSimilarVideoResponse(linked_films="), this.linked_films, ')');
    }
}
