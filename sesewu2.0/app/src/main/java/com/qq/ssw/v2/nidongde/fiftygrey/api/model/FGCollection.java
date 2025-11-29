package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FGPDD.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGCollection */
/* loaded from: classes.dex */
public final class FGCollection {
    private final String date;
    private final List<FGVideo> list;

    public FGCollection(String str, List<FGVideo> list) {
        C5964j.m2153e(str, "date");
        C5964j.m2153e(list, "list");
        this.date = str;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGCollection copy$default(FGCollection fGCollection, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGCollection.date;
        }
        if ((i & 2) != 0) {
            list = fGCollection.list;
        }
        return fGCollection.copy(str, list);
    }

    public final String component1() {
        return this.date;
    }

    public final List<FGVideo> component2() {
        return this.list;
    }

    public final FGCollection copy(String str, List<FGVideo> list) {
        C5964j.m2153e(str, "date");
        C5964j.m2153e(list, "list");
        return new FGCollection(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGCollection)) {
            return false;
        }
        FGCollection fGCollection = (FGCollection) obj;
        return C5964j.m2157a(this.date, fGCollection.date) && C5964j.m2157a(this.list, fGCollection.list);
    }

    public final String getDate() {
        return this.date;
    }

    public final List<FGVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode() + (this.date.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGCollection(date=");
        T.append(this.date);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
