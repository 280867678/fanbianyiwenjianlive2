package p063c.p118i.p182b.p186d;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.d.c */
/* loaded from: classes.dex */
public final class C2764c {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.d.c$a */
    /* loaded from: classes.dex */
    public static class C2765a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: a */
        final int[] f12155a;

        /* renamed from: b */
        final int f12156b;

        /* renamed from: c */
        final int f12157c;

        C2765a(int[] iArr, int i, int i2) {
            this.f12155a = iArr;
            this.f12156b = i;
            this.f12157c = i2;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: b */
        public Integer get(int i) {
            C2645g.m16388g(i, size());
            return Integer.valueOf(this.f12155a[this.f12156b + i]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: c */
        public Integer set(int i, Integer num) {
            C2645g.m16388g(i, size());
            int[] iArr = this.f12155a;
            int i2 = this.f12156b;
            int i3 = iArr[i2 + i];
            iArr[i2 + i] = ((Integer) C2645g.m16386i(num)).intValue();
            return Integer.valueOf(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && C2764c.m16103f(this.f12155a, ((Integer) obj).intValue(), this.f12156b, this.f12157c) != -1;
        }

        /* renamed from: d */
        int[] m16098d() {
            return Arrays.copyOfRange(this.f12155a, this.f12156b, this.f12157c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C2765a)) {
                return super.equals(obj);
            }
            C2765a c2765a = (C2765a) obj;
            int size = size();
            if (c2765a.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f12155a[this.f12156b + i] != c2765a.f12155a[c2765a.f12156b + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i = 1;
            for (int i2 = this.f12156b; i2 < this.f12157c; i2++) {
                i = (i * 31) + C2764c.m16104e(this.f12155a[i2]);
            }
            return i;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int m16103f;
            if (!(obj instanceof Integer) || (m16103f = C2764c.m16103f(this.f12155a, ((Integer) obj).intValue(), this.f12156b, this.f12157c)) < 0) {
                return -1;
            }
            return m16103f - this.f12156b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int m16102g;
            if (!(obj instanceof Integer) || (m16102g = C2764c.m16102g(this.f12155a, ((Integer) obj).intValue(), this.f12156b, this.f12157c)) < 0) {
                return -1;
            }
            return m16102g - this.f12156b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f12157c - this.f12156b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i, int i2) {
            C2645g.m16383l(i, i2, size());
            if (i == i2) {
                return Collections.emptyList();
            }
            int[] iArr = this.f12155a;
            int i3 = this.f12156b;
            return new C2765a(iArr, i + i3, i3 + i2);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f12155a[this.f12156b]);
            int i = this.f12156b;
            while (true) {
                i++;
                if (i >= this.f12157c) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f12155a[i]);
            }
        }
    }

    /* renamed from: c */
    public static int m16106c(long j) {
        int i = (int) j;
        C2645g.m16389f(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    /* renamed from: d */
    public static int m16105d(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: e */
    public static int m16104e(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static int m16103f(int[] iArr, int i, int i2, int i3) {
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
    public static int m16102g(int[] iArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            if (iArr[i4] == i) {
                return i4;
            }
        }
        return -1;
    }

    /* renamed from: h */
    public static int[] m16101h(Collection<? extends Number> collection) {
        if (collection instanceof C2765a) {
            return ((C2765a) collection).m16098d();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ((Number) C2645g.m16386i(array[i])).intValue();
        }
        return iArr;
    }
}
