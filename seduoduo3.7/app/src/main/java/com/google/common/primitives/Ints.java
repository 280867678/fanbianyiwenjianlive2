package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Ints {

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class IntArrayAsList extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final int[] f26269a;

        /* renamed from: b */
        public final int f26270b;

        /* renamed from: c */
        public final int f26271c;

        public IntArrayAsList(int[] iArr, int i, int i2) {
            this.f26269a = iArr;
            this.f26270b = i;
            this.f26271c = i2;
        }

        /* renamed from: a */
        public Integer set(int i, Integer num) {
            Preconditions.m19038a(i, size());
            int[] iArr = this.f26269a;
            int i2 = this.f26270b;
            int i3 = iArr[i2 + i];
            Preconditions.m19035a(num);
            iArr[i2 + i] = num.intValue();
            return Integer.valueOf(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && Ints.m17122c(this.f26269a, ((Integer) obj).intValue(), this.f26270b, this.f26271c) != -1;
        }

        /* renamed from: e */
        public int[] m17119e() {
            return Arrays.copyOfRange(this.f26269a, this.f26270b, this.f26271c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IntArrayAsList)) {
                return super.equals(obj);
            }
            IntArrayAsList intArrayAsList = (IntArrayAsList) obj;
            int size = size();
            if (intArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26269a[this.f26270b + i] != intArrayAsList.f26269a[intArrayAsList.f26270b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26270b; i2 < this.f26271c; i2++) {
                int i3 = this.f26269a[i2];
                Ints.m17131a(i3);
                i = (i * 31) + i3;
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Integer) || (c = Ints.m17122c(this.f26269a, ((Integer) obj).intValue(), this.f26270b, this.f26271c)) < 0) {
                return -1;
            }
            return c - this.f26270b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Integer) || (d = Ints.m17121d(this.f26269a, ((Integer) obj).intValue(), this.f26270b, this.f26271c)) < 0) {
                return -1;
            }
            return d - this.f26270b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26271c - this.f26270b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            int[] iArr = this.f26269a;
            int i3 = this.f26270b;
            return new IntArrayAsList(iArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f26269a[this.f26270b]);
            int i = this.f26270b;
            while (true) {
                i++;
                if (i < this.f26271c) {
                    sb.append(", ");
                    sb.append(this.f26269a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i) {
            Preconditions.m19038a(i, size());
            return Integer.valueOf(this.f26269a[this.f26270b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private static final class IntConverter extends Converter<String, Integer> implements Serializable {

        /* renamed from: b */
        public static final IntConverter f26272b = new IntConverter();

        /* renamed from: a */
        public Integer mo17089e(String str) {
            return Integer.decode(str);
        }

        public String toString() {
            return "Ints.stringConverter()";
        }

        /* renamed from: a */
        public String mo17090d(Integer num) {
            return num.toString();
        }
    }

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<int[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(int[] iArr, int[] iArr2) {
            int min = Math.min(iArr.length, iArr2.length);
            for (int i = 0; i < min; i++) {
                int a = Ints.m17130a(iArr[i], iArr2[i]);
                if (a != 0) {
                    return a;
                }
            }
            return iArr.length - iArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Ints.lexicographicalComparator()";
        }
    }

    /* renamed from: a */
    public static int m17132a(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    /* renamed from: a */
    public static int m17131a(int i) {
        return i;
    }

    /* renamed from: a */
    public static int m17130a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m17124b(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    /* renamed from: c */
    public static int m17122c(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17121d(int[] iArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            if (iArr[i4] == i) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m17129a(long j) {
        int i = (int) j;
        Preconditions.m19027a(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    /* renamed from: a */
    public static int m17126a(int[] iArr, int i) {
        return m17122c(iArr, i, 0, iArr.length);
    }

    /* renamed from: a */
    public static int m17127a(int... iArr) {
        Preconditions.m19032a(iArr.length > 0);
        int i = iArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (iArr[i2] < i) {
                i = iArr[i2];
            }
        }
        return i;
    }

    /* renamed from: a */
    public static int[] m17128a(Collection<? extends Number> collection) {
        if (collection instanceof IntArrayAsList) {
            return ((IntArrayAsList) collection).m17119e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            Preconditions.m19035a(obj);
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }
}
