package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class CompoundOrdering<T> extends Ordering<T> implements Serializable {

    /* renamed from: a */
    public final Comparator<? super T>[] f24890a;

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T t, T t2) {
        int i = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f24890a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i].compare(t, t2);
            if (compare != 0) {
                return compare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CompoundOrdering) {
            return Arrays.equals(this.f24890a, ((CompoundOrdering) obj).f24890a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f24890a);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f24890a) + ")";
    }
}
