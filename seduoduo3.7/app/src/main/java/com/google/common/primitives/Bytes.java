package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Bytes {

    @GwtCompatible
    /* loaded from: classes2.dex */
    private static class ByteArrayAsList extends AbstractList<Byte> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final byte[] f26233a;

        /* renamed from: b */
        public final int f26234b;

        /* renamed from: c */
        public final int f26235c;

        public ByteArrayAsList(byte[] bArr, int i, int i2) {
            this.f26233a = bArr;
            this.f26234b = i;
            this.f26235c = i2;
        }

        /* renamed from: a */
        public Byte set(int i, Byte b) {
            Preconditions.m19038a(i, size());
            byte[] bArr = this.f26233a;
            int i2 = this.f26234b;
            byte b2 = bArr[i2 + i];
            Preconditions.m19035a(b);
            bArr[i2 + i] = b.byteValue();
            return Byte.valueOf(b2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Byte) && Bytes.m17188c(this.f26233a, ((Byte) obj).byteValue(), this.f26234b, this.f26235c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteArrayAsList)) {
                return super.equals(obj);
            }
            ByteArrayAsList byteArrayAsList = (ByteArrayAsList) obj;
            int size = size();
            if (byteArrayAsList.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f26233a[this.f26234b + i] != byteArrayAsList.f26233a[byteArrayAsList.f26234b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f26234b; i2 < this.f26235c; i2++) {
                byte b = this.f26233a[i2];
                Bytes.m17191a(b);
                i = (i * 31) + b;
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int c;
            if (!(obj instanceof Byte) || (c = Bytes.m17188c(this.f26233a, ((Byte) obj).byteValue(), this.f26234b, this.f26235c)) < 0) {
                return -1;
            }
            return c - this.f26234b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int d;
            if (!(obj instanceof Byte) || (d = Bytes.m17187d(this.f26233a, ((Byte) obj).byteValue(), this.f26234b, this.f26235c)) < 0) {
                return -1;
            }
            return d - this.f26234b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26235c - this.f26234b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Byte> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            byte[] bArr = this.f26233a;
            int i3 = this.f26234b;
            return new ByteArrayAsList(bArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append((int) this.f26233a[this.f26234b]);
            int i = this.f26234b;
            while (true) {
                i++;
                if (i < this.f26235c) {
                    sb.append(", ");
                    sb.append((int) this.f26233a[i]);
                } else {
                    sb.append(']');
                    return sb.toString();
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Byte get(int i) {
            Preconditions.m19038a(i, size());
            return Byte.valueOf(this.f26233a[this.f26234b + i]);
        }
    }

    /* renamed from: a */
    public static int m17191a(byte b) {
        return b;
    }

    /* renamed from: c */
    public static int m17188c(byte[] bArr, byte b, int i, int i2) {
        while (i < i2) {
            if (bArr[i] == b) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17187d(byte[] bArr, byte b, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            if (bArr[i3] == b) {
                return i3;
            }
        }
        return -1;
    }
}
