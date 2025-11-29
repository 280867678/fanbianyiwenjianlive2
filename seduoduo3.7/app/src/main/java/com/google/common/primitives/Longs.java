package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Longs {

    /* loaded from: classes2.dex */
    static final class AsciiDigits {

        /* renamed from: a */
        public static final byte[] f26275a;

        static {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i <= 9; i++) {
                bArr[i + 48] = (byte) i;
            }
            for (int i2 = 0; i2 <= 26; i2++) {
                byte b = (byte) (i2 + 10);
                bArr[i2 + 65] = b;
                bArr[i2 + 97] = b;
            }
            f26275a = bArr;
        }
    }

    /* loaded from: classes2.dex */
    private enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(long[] jArr, long[] jArr2) {
            int min = Math.min(jArr.length, jArr2.length);
            for (int i = 0; i < min; i++) {
                int a = Longs.m17113a(jArr[i], jArr2[i]);
                if (a != 0) {
                    return a;
                }
            }
            return jArr.length - jArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Longs.lexicographicalComparator()";
        }
    }

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final long[] f26278a;

        /* renamed from: b */
        public final int f26279b;

        /* renamed from: c */
        public final int f26280c;

        public LongArrayAsList(long[] jArr, int i, int i2) {
            this.f26278a = jArr;
            this.f26279b = i;
            this.f26280c = i2;
        }

        /* renamed from: a */
        public Long set(int i, Long l) {
            Preconditions.m19038a(i, size());
            long[] jArr = this.f26278a;
            int i2 = this.f26279b;
            long j = jArr[i2 + i];
            Preconditions.m19035a(l);
            jArr[i2 + i] = l.longValue();
            return Long.valueOf(j);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Long) && Longs.m17108c(this.f26278a, ((Long) obj).longValue(), this.f26279b, this.f26280c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LongArrayAsList)) {
                return super.equals(obj);
            }
            LongArrayAsList longArrayAsList = (LongArrayAsList) obj;
            int size = size();
            if (longArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26278a[this.f26279b + i] != longArrayAsList.f26278a[longArrayAsList.f26279b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26279b; i2 < this.f26280c; i2++) {
                i = (i * 31) + Longs.m17114a(this.f26278a[i2]);
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Long) || (c = Longs.m17108c(this.f26278a, ((Long) obj).longValue(), this.f26279b, this.f26280c)) < 0) {
                return -1;
            }
            return c - this.f26279b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Long) || (d = Longs.m17107d(this.f26278a, ((Long) obj).longValue(), this.f26279b, this.f26280c)) < 0) {
                return -1;
            }
            return d - this.f26279b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26280c - this.f26279b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            long[] jArr = this.f26278a;
            int i3 = this.f26279b;
            return new LongArrayAsList(jArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 10);
            sb.append('[');
            sb.append(this.f26278a[this.f26279b]);
            int i = this.f26279b;
            while (true) {
                i++;
                if (i < this.f26280c) {
                    sb.append(", ");
                    sb.append(this.f26278a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int i) {
            Preconditions.m19038a(i, size());
            return Long.valueOf(this.f26278a[this.f26279b + i]);
        }
    }

    /* loaded from: classes2.dex */
    private static final class LongConverter extends Converter<String, Long> implements Serializable {

        /* renamed from: b */
        public static final LongConverter f26281b = new LongConverter();

        /* renamed from: a */
        public Long mo17089e(String str) {
            return Long.decode(str);
        }

        public String toString() {
            return "Longs.stringConverter()";
        }

        /* renamed from: a */
        public String mo17090d(Long l) {
            return l.toString();
        }
    }

    /* renamed from: a */
    public static int m17114a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: a */
    public static int m17113a(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    /* renamed from: a */
    public static long m17115a(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
        return ((b2 & 255) << 48) | ((b & 255) << 56) | ((b3 & 255) << 40) | ((b4 & 255) << 32) | ((b5 & 255) << 24) | ((b6 & 255) << 16) | ((b7 & 255) << 8) | (b8 & 255);
    }

    /* renamed from: c */
    public static int m17108c(long[] jArr, long j, int i, int i2) {
        while (i < i2) {
            if (jArr[i] == j) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17107d(long[] jArr, long j, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (jArr[i3] == j) {
                return i3;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static long m17112a(long... jArr) {
        Preconditions.m19032a(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            if (jArr[i] > j) {
                j = jArr[i];
            }
        }
        return j;
    }

    /* renamed from: b */
    public static byte[] m17110b(long j) {
        byte[] bArr = new byte[8];
        for (int i = 7; i >= 0; i--) {
            bArr[i] = (byte) (255 & j);
            j >>= 8;
        }
        return bArr;
    }
}
