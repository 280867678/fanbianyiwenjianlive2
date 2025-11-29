package com.google.zxing.oned.rss.expanded;

import java.util.List;

/* loaded from: classes2.dex */
public final class ExpandedRow {

    /* renamed from: a */
    public final List<ExpandedPair> f28371a;

    /* renamed from: b */
    public final boolean f28372b;

    /* renamed from: a */
    public List<ExpandedPair> m15078a() {
        return this.f28371a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedRow)) {
            return false;
        }
        ExpandedRow expandedRow = (ExpandedRow) obj;
        return this.f28371a.equals(expandedRow.m15078a()) && this.f28372b == expandedRow.f28372b;
    }

    public int hashCode() {
        return this.f28371a.hashCode() ^ Boolean.valueOf(this.f28372b).hashCode();
    }

    public String toString() {
        return "{ " + this.f28371a + " }";
    }
}
