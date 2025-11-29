package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.lang.Comparable;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class AbstractRangeSet<C extends Comparable> implements RangeSet<C> {
    /* renamed from: a */
    public boolean m18712a(C c) {
        return mo17536b(c) != null;
    }

    /* renamed from: b */
    public abstract Range<C> mo17536b(C c);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RangeSet) {
            return mo17547b().equals(((RangeSet) obj).mo17547b());
        }
        return false;
    }

    public final int hashCode() {
        return mo17547b().hashCode();
    }

    public final String toString() {
        return mo17547b().toString();
    }
}
