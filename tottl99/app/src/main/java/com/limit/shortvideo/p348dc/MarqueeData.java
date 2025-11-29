package com.limit.shortvideo.p348dc;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.MarqueeData */
/* loaded from: classes.dex */
public final class MarqueeData {
    private final List<MarqueeDataItem> activity;

    /* renamed from: long */
    private final List<MarqueeDataItem> f28092long;

    /* renamed from: short */
    private final List<MarqueeDataItem> f28093short;

    public MarqueeData(List<MarqueeDataItem> list, List<MarqueeDataItem> list2, List<MarqueeDataItem> list3) {
        C7234l.m30617e(list, "long");
        C7234l.m30617e(list2, "short");
        C7234l.m30617e(list3, "activity");
        this.f28092long = list;
        this.f28093short = list2;
        this.activity = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarqueeData copy$default(MarqueeData marqueeData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = marqueeData.f28092long;
        }
        if ((i & 2) != 0) {
            list2 = marqueeData.f28093short;
        }
        if ((i & 4) != 0) {
            list3 = marqueeData.activity;
        }
        return marqueeData.copy(list, list2, list3);
    }

    public final List<MarqueeDataItem> component1() {
        return this.f28092long;
    }

    public final List<MarqueeDataItem> component2() {
        return this.f28093short;
    }

    public final List<MarqueeDataItem> component3() {
        return this.activity;
    }

    public final MarqueeData copy(List<MarqueeDataItem> list, List<MarqueeDataItem> list2, List<MarqueeDataItem> list3) {
        C7234l.m30617e(list, "long");
        C7234l.m30617e(list2, "short");
        C7234l.m30617e(list3, "activity");
        return new MarqueeData(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarqueeData)) {
            return false;
        }
        MarqueeData marqueeData = (MarqueeData) obj;
        return C7234l.m30613a(this.f28092long, marqueeData.f28092long) && C7234l.m30613a(this.f28093short, marqueeData.f28093short) && C7234l.m30613a(this.activity, marqueeData.activity);
    }

    public final List<MarqueeDataItem> getActivity() {
        return this.activity;
    }

    public final List<MarqueeDataItem> getLong() {
        return this.f28092long;
    }

    public final List<MarqueeDataItem> getShort() {
        return this.f28093short;
    }

    public int hashCode() {
        return (((this.f28092long.hashCode() * 31) + this.f28093short.hashCode()) * 31) + this.activity.hashCode();
    }

    public String toString() {
        return "MarqueeData(long=" + this.f28092long + ", short=" + this.f28093short + ", activity=" + this.activity + ')';
    }
}
