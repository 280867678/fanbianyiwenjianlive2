package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class Doubles {
    @GwtIncompatible

    /* renamed from: a */
    public static final Pattern f26241a = m17177a();

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final double[] f26242a;

        /* renamed from: b */
        public final int f26243b;

        /* renamed from: c */
        public final int f26244c;

        public DoubleArrayAsList(double[] dArr, int i, int i2) {
            this.f26242a = dArr;
            this.f26243b = i;
            this.f26244c = i2;
        }

        /* renamed from: a */
        public Double set(int i, Double d) {
            Preconditions.m19038a(i, size());
            double[] dArr = this.f26242a;
            int i2 = this.f26243b;
            double d2 = dArr[i2 + i];
            Preconditions.m19035a(d);
            dArr[i2 + i] = d.doubleValue();
            return Double.valueOf(d2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Double) && Doubles.m17173c(this.f26242a, ((Double) obj).doubleValue(), this.f26243b, this.f26244c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DoubleArrayAsList)) {
                return super.equals(obj);
            }
            DoubleArrayAsList doubleArrayAsList = (DoubleArrayAsList) obj;
            int size = size();
            if (doubleArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26242a[this.f26243b + i] != doubleArrayAsList.f26242a[doubleArrayAsList.f26243b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26243b; i2 < this.f26244c; i2++) {
                i = (i * 31) + Doubles.m17176a(this.f26242a[i2]);
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Double) || (c = Doubles.m17173c(this.f26242a, ((Double) obj).doubleValue(), this.f26243b, this.f26244c)) < 0) {
                return -1;
            }
            return c - this.f26243b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Double) || (d = Doubles.m17172d(this.f26242a, ((Double) obj).doubleValue(), this.f26243b, this.f26244c)) < 0) {
                return -1;
            }
            return d - this.f26243b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26244c - this.f26243b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            double[] dArr = this.f26242a;
            int i3 = this.f26243b;
            return new DoubleArrayAsList(dArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
            sb.append('[');
            sb.append(this.f26242a[this.f26243b]);
            int i = this.f26243b;
            while (true) {
                i++;
                if (i < this.f26244c) {
                    sb.append(", ");
                    sb.append(this.f26242a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int i) {
            Preconditions.m19038a(i, size());
            return Double.valueOf(this.f26242a[this.f26243b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private static final class DoubleConverter extends Converter<String, Double> implements Serializable {

        /* renamed from: b */
        public static final DoubleConverter f26245b = new DoubleConverter();

        /* renamed from: a */
        public Double mo17089e(String str) {
            return Double.valueOf(str);
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }

        /* renamed from: a */
        public String mo17090d(Double d) {
            return d.toString();
        }
    }

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<double[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(double[] dArr, double[] dArr2) {
            int min = Math.min(dArr.length, dArr2.length);
            for (int i = 0; i < min; i++) {
                int compare = Double.compare(dArr[i], dArr2[i]);
                if (compare != 0) {
                    return compare;
                }
            }
            return dArr.length - dArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Doubles.lexicographicalComparator()";
        }
    }

    /* renamed from: c */
    public static int m17173c(double[] dArr, double d, int i, int i2) {
        while (i < i2) {
            if (dArr[i] == d) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17172d(double[] dArr, double d, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (dArr[i3] == d) {
                return i3;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m17176a(double d) {
        return Double.valueOf(d).hashCode();
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Pattern m17177a() {
        return Pattern.compile(("[+-]?(?:NaN|Infinity|" + ("(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?") + "|" + ("0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?") + ")").replace("#", "+"));
    }
}
