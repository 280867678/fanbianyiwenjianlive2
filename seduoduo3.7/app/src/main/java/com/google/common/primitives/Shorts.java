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
public final class Shorts {

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<short[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(short[] sArr, short[] sArr2) {
            int min = Math.min(sArr.length, sArr2.length);
            for (int i = 0; i < min; i++) {
                int a = Shorts.m17099a(sArr[i], sArr2[i]);
                if (a != 0) {
                    return a;
                }
            }
            return sArr.length - sArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Shorts.lexicographicalComparator()";
        }
    }

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class ShortArrayAsList extends AbstractList<Short> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final short[] f26286a;

        /* renamed from: b */
        public final int f26287b;

        /* renamed from: c */
        public final int f26288c;

        public ShortArrayAsList(short[] sArr, int i, int i2) {
            this.f26286a = sArr;
            this.f26287b = i;
            this.f26288c = i2;
        }

        /* renamed from: a */
        public Short set(int i, Short sh) {
            Preconditions.m19038a(i, size());
            short[] sArr = this.f26286a;
            int i2 = this.f26287b;
            short s = sArr[i2 + i];
            Preconditions.m19035a(sh);
            sArr[i2 + i] = sh.shortValue();
            return Short.valueOf(s);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Short) && Shorts.m17096c(this.f26286a, ((Short) obj).shortValue(), this.f26287b, this.f26288c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ShortArrayAsList)) {
                return super.equals(obj);
            }
            ShortArrayAsList shortArrayAsList = (ShortArrayAsList) obj;
            int size = size();
            if (shortArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26286a[this.f26287b + i] != shortArrayAsList.f26286a[shortArrayAsList.f26287b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26287b; i2 < this.f26288c; i2++) {
                short s = this.f26286a[i2];
                Shorts.m17100a(s);
                i = (i * 31) + s;
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Short) || (c = Shorts.m17096c(this.f26286a, ((Short) obj).shortValue(), this.f26287b, this.f26288c)) < 0) {
                return -1;
            }
            return c - this.f26287b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Short) || (d = Shorts.m17095d(this.f26286a, ((Short) obj).shortValue(), this.f26287b, this.f26288c)) < 0) {
                return -1;
            }
            return d - this.f26287b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26288c - this.f26287b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Short> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            short[] sArr = this.f26286a;
            int i3 = this.f26287b;
            return new ShortArrayAsList(sArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 6);
            sb.append('[');
            sb.append((int) this.f26286a[this.f26287b]);
            int i = this.f26287b;
            while (true) {
                i++;
                if (i < this.f26288c) {
                    sb.append(", ");
                    sb.append((int) this.f26286a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Short get(int i) {
            Preconditions.m19038a(i, size());
            return Short.valueOf(this.f26286a[this.f26287b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private static final class ShortConverter extends Converter<String, Short> implements Serializable {

        /* renamed from: b */
        public static final ShortConverter f26289b = new ShortConverter();

        /* renamed from: a */
        public Short mo17089e(String str) {
            return Short.decode(str);
        }

        public String toString() {
            return "Shorts.stringConverter()";
        }

        /* renamed from: a */
        public String mo17090d(Short sh) {
            return sh.toString();
        }
    }

    /* renamed from: a */
    public static int m17100a(short s) {
        return s;
    }

    /* renamed from: a */
    public static int m17099a(short s, short s2) {
        return s - s2;
    }

    /* renamed from: c */
    public static int m17096c(short[] sArr, short s, int i, int i2) {
        while (i < i2) {
            if (sArr[i] == s) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17095d(short[] sArr, short s, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (sArr[i3] == s) {
                return i3;
            }
        }
        return -1;
    }
}
