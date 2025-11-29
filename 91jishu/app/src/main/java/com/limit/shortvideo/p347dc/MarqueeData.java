package com.limit.shortvideo.p347dc;

import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.MarqueeData */
/* loaded from: classes.dex */
public final class MarqueeData {
    private final List<MarqueeDataItem> activity;

    /* renamed from: long  reason: not valid java name */
    private final List<MarqueeDataItem> f31224long;

    /* renamed from: short  reason: not valid java name */
    private final List<MarqueeDataItem> f31225short;

    public MarqueeData(List<MarqueeDataItem> list, List<MarqueeDataItem> list2, List<MarqueeDataItem> list3) {
        C7261l.m1863e(list, "long");
        C7261l.m1863e(list2, "short");
        C7261l.m1863e(list3, "activity");
        this.f31224long = list;
        this.f31225short = list2;
        this.activity = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarqueeData copy$default(MarqueeData marqueeData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = marqueeData.f31224long;
        }
        if ((i & 2) != 0) {
            list2 = marqueeData.f31225short;
        }
        if ((i & 4) != 0) {
            list3 = marqueeData.activity;
        }
        return marqueeData.copy(list, list2, list3);
    }

    public final List<MarqueeDataItem> component1() {
        return this.f31224long;
    }

    public final List<MarqueeDataItem> component2() {
        return this.f31225short;
    }

    public final List<MarqueeDataItem> component3() {
        return this.activity;
    }

    public final MarqueeData copy(List<MarqueeDataItem> list, List<MarqueeDataItem> list2, List<MarqueeDataItem> list3) {
        C7261l.m1863e(list, "long");
        C7261l.m1863e(list2, "short");
        C7261l.m1863e(list3, "activity");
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
        return C7261l.m1867a(this.f31224long, marqueeData.f31224long) && C7261l.m1867a(this.f31225short, marqueeData.f31225short) && C7261l.m1867a(this.activity, marqueeData.activity);
    }

    public final List<MarqueeDataItem> getActivity() {
        return this.activity;
    }

    public final List<MarqueeDataItem> getLong() {
        return this.f31224long;
    }

    public final List<MarqueeDataItem> getShort() {
        return this.f31225short;
    }

    public int hashCode() {
        return (((this.f31224long.hashCode() * 31) + this.f31225short.hashCode()) * 31) + this.activity.hashCode();
    }

    public String toString() {
        return "MarqueeData(long=" + this.f31224long + ", short=" + this.f31225short + ", activity=" + this.activity + ')';
    }
}
