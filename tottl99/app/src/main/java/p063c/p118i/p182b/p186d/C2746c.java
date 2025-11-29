package p063c.p118i.p182b.p186d;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.d.c */
/* loaded from: classes.dex */
public final class C2746c {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.d.c$a */
    /* loaded from: classes.dex */
    public static class C2747a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: a */
        final int[] f12149a;

        /* renamed from: b */
        final int f12150b;

        /* renamed from: c */
        final int f12151c;

        C2747a(int[] iArr, int i, int i2) {
            this.f12149a = iArr;
            this.f12150b = i;
            this.f12151c = i2;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: b */
        public Integer get(int i) {
            C2627g.m13060g(i, size());
            return Integer.valueOf(this.f12149a[this.f12150b + i]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: c */
        public Integer set(int i, Integer num) {
            C2627g.m13060g(i, size());
            int[] iArr = this.f12149a;
            int i2 = this.f12150b;
            int i3 = iArr[i2 + i];
            iArr[i2 + i] = ((Integer) C2627g.m13062i(num)).intValue();
            return Integer.valueOf(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && C2746c.m13437f(this.f12149a, ((Integer) obj).intValue(), this.f12150b, this.f12151c) != -1;
        }

        /* renamed from: d */
        int[] mo9805d() {
            return Arrays.copyOfRange(this.f12149a, this.f12150b, this.f12151c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C2747a)) {
                return super.equals(obj);
            }
            C2747a c2747a = (C2747a) obj;
            int size = size();
            if (c2747a.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f12149a[this.f12150b + i] != c2747a.f12149a[c2747a.f12150b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f12150b; i2 < this.f12151c; i2++) {
                i = (i * 31) + C2746c.m13436e(this.f12149a[i2]);
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int m13437f;
            if (!(obj instanceof Integer) || (m13437f = C2746c.m13437f(this.f12149a, ((Integer) obj).intValue(), this.f12150b, this.f12151c)) < 0) {
                return -1;
            }
            return m13437f - this.f12150b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int m13438g;
            if (!(obj instanceof Integer) || (m13438g = C2746c.m13438g(this.f12149a, ((Integer) obj).intValue(), this.f12150b, this.f12151c)) < 0) {
                return -1;
            }
            return m13438g - this.f12150b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12151c - this.f12150b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i, int i2) {
            C2627g.m13065l(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            int[] iArr = this.f12149a;
            int i3 = this.f12150b;
            return new C2747a(iArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f12149a[this.f12150b]);
            int i = this.f12150b;
            while (true) {
                i++;
                if (i >= this.f12151c) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f12149a[i]);
            }
        }
    }

    /* renamed from: c */
    public static int m13434c(long j) {
        int i = (int) j;
        C2627g.m13059f(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    /* renamed from: d */
    public static int m13435d(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: e */
    public static int m13436e(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static int m13437f(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static int m13438g(int[] iArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            if (iArr[i4] == i) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static int[] m13439h(Collection<? extends Number> collection) {
        if (collection instanceof C2747a) {
            return ((C2747a) collection).mo9805d();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ((Number) C2627g.m13062i(array[i])).intValue();
        }
        return iArr;
    }
}
