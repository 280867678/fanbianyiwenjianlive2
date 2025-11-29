package com.limit.shortvideo.p352dc;

import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.MarqueeData */
/* loaded from: classes.dex */
public final class MarqueeData {
    private final List<MarqueeDataItem> activity;

    /* renamed from: long  reason: not valid java name */
    private final List<MarqueeDataItem> f32122long;

    /* renamed from: short  reason: not valid java name */
    private final List<MarqueeDataItem> f32123short;

    public MarqueeData(List<MarqueeDataItem> list, List<MarqueeDataItem> list2, List<MarqueeDataItem> list3) {
        C7603l.m1980e(list, "long");
        C7603l.m1980e(list2, "short");
        C7603l.m1980e(list3, "activity");
        this.f32122long = list;
        this.f32123short = list2;
        this.activity = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarqueeData copy$default(MarqueeData marqueeData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = marqueeData.f32122long;
        }
        if ((i & 2) != 0) {
            list2 = marqueeData.f32123short;
        }
        if ((i & 4) != 0) {
            list3 = marqueeData.activity;
        }
        return marqueeData.copy(list, list2, list3);
    }

    public final List<MarqueeDataItem> component1() {
        return this.f32122long;
    }

    public final List<MarqueeDataItem> component2() {
        return this.f32123short;
    }

    public final List<MarqueeDataItem> component3() {
        return this.activity;
    }

    public final MarqueeData copy(List<MarqueeDataItem> list, List<MarqueeDataItem> list2, List<MarqueeDataItem> list3) {
        C7603l.m1980e(list, "long");
        C7603l.m1980e(list2, "short");
        C7603l.m1980e(list3, "activity");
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
        return C7603l.m1984a(this.f32122long, marqueeData.f32122long) && C7603l.m1984a(this.f32123short, marqueeData.f32123short) && C7603l.m1984a(this.activity, marqueeData.activity);
    }

    public final List<MarqueeDataItem> getActivity() {
        return this.activity;
    }

    public final List<MarqueeDataItem> getLong() {
        return this.f32122long;
    }

    public final List<MarqueeDataItem> getShort() {
        return this.f32123short;
    }

    public int hashCode() {
        return (((this.f32122long.hashCode() * 31) + this.f32123short.hashCode()) * 31) + this.activity.hashCode();
    }

    public String toString() {
        return "MarqueeData(long=" + this.f32122long + ", short=" + this.f32123short + ", activity=" + this.activity + ')';
    }
}
