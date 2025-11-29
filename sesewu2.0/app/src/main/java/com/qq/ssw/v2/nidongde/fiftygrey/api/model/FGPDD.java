package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGPDD.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGPDD */
/* loaded from: classes.dex */
public final class FGPDD {
    private final List<FGCollection> list;

    public FGPDD(List<FGCollection> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGPDD copy$default(FGPDD fgpdd, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fgpdd.list;
        }
        return fgpdd.copy(list);
    }

    public final List<FGCollection> component1() {
        return this.list;
    }

    public final FGPDD copy(List<FGCollection> list) {
        C5964j.m2153e(list, "list");
        return new FGPDD(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FGPDD) && C5964j.m2157a(this.list, ((FGPDD) obj).list);
    }

    public final List<FGCollection> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("FGPDD(list="), this.list, ')');
    }
}
