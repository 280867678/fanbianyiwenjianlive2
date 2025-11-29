package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Booleans {

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class BooleanArrayAsList extends AbstractList<Boolean> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final boolean[] f26223a;

        /* renamed from: b */
        public final int f26224b;

        /* renamed from: c */
        public final int f26225c;

        public BooleanArrayAsList(boolean[] zArr, int i, int i2) {
            this.f26223a = zArr;
            this.f26224b = i;
            this.f26225c = i2;
        }

        /* renamed from: a */
        public Boolean set(int i, Boolean bool) {
            Preconditions.m19038a(i, size());
            boolean[] zArr = this.f26223a;
            int i2 = this.f26224b;
            boolean z = zArr[i2 + i];
            Preconditions.m19035a(bool);
            zArr[i2 + i] = bool.booleanValue();
            return Boolean.valueOf(z);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Boolean) && Booleans.m17196c(this.f26223a, ((Boolean) obj).booleanValue(), this.f26224b, this.f26225c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BooleanArrayAsList)) {
                return super.equals(obj);
            }
            BooleanArrayAsList booleanArrayAsList = (BooleanArrayAsList) obj;
            int size = size();
            if (booleanArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26223a[this.f26224b + i] != booleanArrayAsList.f26223a[booleanArrayAsList.f26224b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26224b; i2 < this.f26225c; i2++) {
                i = (i * 31) + Booleans.m17200a(this.f26223a[i2]);
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Boolean) || (c = Booleans.m17196c(this.f26223a, ((Boolean) obj).booleanValue(), this.f26224b, this.f26225c)) < 0) {
                return -1;
            }
            return c - this.f26224b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Boolean) || (d = Booleans.m17195d(this.f26223a, ((Boolean) obj).booleanValue(), this.f26224b, this.f26225c)) < 0) {
                return -1;
            }
            return d - this.f26224b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26225c - this.f26224b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Boolean> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            boolean[] zArr = this.f26223a;
            int i3 = this.f26224b;
            return new BooleanArrayAsList(zArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 7);
            sb.append(this.f26223a[this.f26224b] ? "[true" : "[false");
            int i = this.f26224b;
            while (true) {
                i++;
                if (i < this.f26225c) {
                    sb.append(this.f26223a[i] ? ", true" : ", false");
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Boolean get(int i) {
            Preconditions.m19038a(i, size());
            return Boolean.valueOf(this.f26223a[this.f26224b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private enum BooleanComparator implements Comparator<Boolean> {
        TRUE_FIRST(1, "Booleans.trueFirst()"),
        FALSE_FIRST(-1, "Booleans.falseFirst()");
        

        /* renamed from: d */
        public final int f26229d;

        /* renamed from: e */
        public final String f26230e;

        BooleanComparator(int i, String str) {
            this.f26229d = i;
            this.f26230e = str;
        }

        /* renamed from: a */
        public int compare(Boolean bool, Boolean bool2) {
            int i = 0;
            int i2 = bool.booleanValue() ? this.f26229d : 0;
            if (bool2.booleanValue()) {
                i = this.f26229d;
            }
            return i - i2;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f26230e;
        }
    }

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<boolean[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(boolean[] zArr, boolean[] zArr2) {
            int min = Math.min(zArr.length, zArr2.length);
            for (int i = 0; i < min; i++) {
                int a = Booleans.m17199a(zArr[i], zArr2[i]);
                if (a != 0) {
                    return a;
                }
            }
            return zArr.length - zArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Booleans.lexicographicalComparator()";
        }
    }

    /* renamed from: a */
    public static int m17200a(boolean z) {
        return z ? 1231 : 1237;
    }

    /* renamed from: a */
    public static int m17199a(boolean z, boolean z2) {
        if (z == z2) {
            return 0;
        }
        return z ? 1 : -1;
    }

    /* renamed from: c */
    public static int m17196c(boolean[] zArr, boolean z, int i, int i2) {
        while (i < i2) {
            if (zArr[i] == z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17195d(boolean[] zArr, boolean z, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (zArr[i3] == z) {
                return i3;
            }
        }
        return -1;
    }
}
