package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGSearchResult.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGSearchResult */
/* loaded from: classes.dex */
public final class FGSearchResult {
    private final List<FGVideo> list;

    public FGSearchResult(List<FGVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGSearchResult copy$default(FGSearchResult fGSearchResult, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fGSearchResult.list;
        }
        return fGSearchResult.copy(list);
    }

    public final List<FGVideo> component1() {
        return this.list;
    }

    public final FGSearchResult copy(List<FGVideo> list) {
        C5964j.m2153e(list, "list");
        return new FGSearchResult(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FGSearchResult) && C5964j.m2157a(this.list, ((FGSearchResult) obj).list);
    }

    public final List<FGVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("FGSearchResult(list="), this.list, ')');
    }
}
