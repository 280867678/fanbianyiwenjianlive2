package com.google.common.collect;

import com.google.common.collect.Ordering;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ExplicitOrdering<T> extends Ordering<T> implements Serializable {

    /* renamed from: a */
    public final ImmutableMap<T, Integer> f24941a;

    /* renamed from: a */
    public final int m18515a(T t) {
        Integer num = this.f24941a.get(t);
        if (num != null) {
            return num.intValue();
        }
        throw new Ordering.IncomparableValueException(t);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t, T t2) {
        return m18515a((ExplicitOrdering<T>) t) - m18515a((ExplicitOrdering<T>) t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.f24941a.equals(((ExplicitOrdering) obj).f24941a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24941a.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.f24941a.keySet() + ")";
    }
}
