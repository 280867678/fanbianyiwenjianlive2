package com.qq.ssw.v2.nidongde.fiftygrey.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyleCollection */
/* loaded from: classes.dex */
public final class FGStyles {
    private final List<FGStyle> child;
    private final String name;

    public FGStyles(String str, List<FGStyle> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "child");
        this.name = str;
        this.child = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGStyles copy$default(FGStyles fGStyleCollection, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fGStyleCollection.name;
        }
        if ((i & 2) != 0) {
            list = fGStyleCollection.child;
        }
        return fGStyleCollection.copy(str, list);
    }

    public final String component1() {
        return this.name;
    }

    public final List<FGStyle> component2() {
        return this.child;
    }

    public final FGStyles copy(String str, List<FGStyle> list) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(list, "child");
        return new FGStyles(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGStyles)) {
            return false;
        }
        FGStyles fGStyleCollection = (FGStyles) obj;
        return C5964j.m2157a(this.name, fGStyleCollection.name) && C5964j.m2157a(this.child, fGStyleCollection.child);
    }

    public final List<FGStyle> getChild() {
        return this.child;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.child.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FGStyleCollection(name=");
        T.append(this.name);
        T.append(", child=");
        return outline.m3651O(T, this.child, ')');
    }
}
