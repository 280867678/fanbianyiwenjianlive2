package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGRecommend.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGRecommend */
/* loaded from: classes.dex */
public final class FGRecommend {
    private final List<FGVideo> list;

    public FGRecommend(List<FGVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGRecommend copy$default(FGRecommend fGRecommend, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fGRecommend.list;
        }
        return fGRecommend.copy(list);
    }

    public final List<FGVideo> component1() {
        return this.list;
    }

    public final FGRecommend copy(List<FGVideo> list) {
        C5964j.m2153e(list, "list");
        return new FGRecommend(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FGRecommend) && C5964j.m2157a(this.list, ((FGRecommend) obj).list);
    }

    public final List<FGVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("FGRecommend(list="), this.list, ')');
    }
}
