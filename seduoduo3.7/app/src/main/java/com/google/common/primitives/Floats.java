package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class Floats {

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class FloatArrayAsList extends AbstractList<Float> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final float[] f26248a;

        /* renamed from: b */
        public final int f26249b;

        /* renamed from: c */
        public final int f26250c;

        public FloatArrayAsList(float[] fArr, int i, int i2) {
            this.f26248a = fArr;
            this.f26249b = i;
            this.f26250c = i2;
        }

        /* renamed from: a */
        public Float set(int i, Float f) {
            Preconditions.m19038a(i, size());
            float[] fArr = this.f26248a;
            int i2 = this.f26249b;
            float f2 = fArr[i2 + i];
            Preconditions.m19035a(f);
            fArr[i2 + i] = f.floatValue();
            return Float.valueOf(f2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Float) && Floats.m17164c(this.f26248a, ((Float) obj).floatValue(), this.f26249b, this.f26250c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FloatArrayAsList)) {
                return super.equals(obj);
            }
            FloatArrayAsList floatArrayAsList = (FloatArrayAsList) obj;
            int size = size();
            if (floatArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26248a[this.f26249b + i] != floatArrayAsList.f26248a[floatArrayAsList.f26249b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26249b; i2 < this.f26250c; i2++) {
                i = (i * 31) + Floats.m17167a(this.f26248a[i2]);
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Float) || (c = Floats.m17164c(this.f26248a, ((Float) obj).floatValue(), this.f26249b, this.f26250c)) < 0) {
                return -1;
            }
            return c - this.f26249b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Float) || (d = Floats.m17163d(this.f26248a, ((Float) obj).floatValue(), this.f26249b, this.f26250c)) < 0) {
                return -1;
            }
            return d - this.f26249b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26250c - this.f26249b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Float> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            float[] fArr = this.f26248a;
            int i3 = this.f26249b;
            return new FloatArrayAsList(fArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
            sb.append('[');
            sb.append(this.f26248a[this.f26249b]);
            int i = this.f26249b;
            while (true) {
                i++;
                if (i < this.f26250c) {
                    sb.append(", ");
                    sb.append(this.f26248a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Float get(int i) {
            Preconditions.m19038a(i, size());
            return Float.valueOf(this.f26248a[this.f26249b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private static final class FloatConverter extends Converter<String, Float> implements Serializable {

        /* renamed from: b */
        public static final FloatConverter f26251b = new FloatConverter();

        /* renamed from: a */
        public Float mo17089e(String str) {
            return Float.valueOf(str);
        }

        public String toString() {
            return "Floats.stringConverter()";
        }

        /* renamed from: a */
        public String mo17090d(Float f) {
            return f.toString();
        }
    }

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<float[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(float[] fArr, float[] fArr2) {
            int min = Math.min(fArr.length, fArr2.length);
            for (int i = 0; i < min; i++) {
                int compare = Float.compare(fArr[i], fArr2[i]);
                if (compare != 0) {
                    return compare;
                }
            }
            return fArr.length - fArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Floats.lexicographicalComparator()";
        }
    }

    /* renamed from: c */
    public static int m17164c(float[] fArr, float f, int i, int i2) {
        while (i < i2) {
            if (fArr[i] == f) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17163d(float[] fArr, float f, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (fArr[i3] == f) {
                return i3;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m17167a(float f) {
        return Float.valueOf(f).hashCode();
    }
}
