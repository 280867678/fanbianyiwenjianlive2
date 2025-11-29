package com.limit.shortvideo.p352dc;

import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.LongAdData */
/* loaded from: classes.dex */
public final class LongAdData {
    private final List<LongAdDataItem> list;

    public LongAdData(List<LongAdDataItem> list) {
        C7603l.m1980e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LongAdData copy$default(LongAdData longAdData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = longAdData.list;
        }
        return longAdData.copy(list);
    }

    public final List<LongAdDataItem> component1() {
        return this.list;
    }

    public final LongAdData copy(List<LongAdDataItem> list) {
        C7603l.m1980e(list, "list");
        return new LongAdData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LongAdData) && C7603l.m1984a(this.list, ((LongAdData) obj).list);
    }

    public final List<LongAdDataItem> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return "LongAdData(list=" + this.list + ')';
    }
}
