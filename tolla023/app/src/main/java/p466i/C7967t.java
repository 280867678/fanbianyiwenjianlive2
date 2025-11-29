package p466i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import p426f.p430s.AbstractC7491b;
import p426f.p430s.C7507h;
import p426f.p430s.C7512l;
import p426f.p430s.C7516p;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.t */
/* loaded from: classes2.dex */
public final class C7967t extends AbstractC7491b<C7955i> implements RandomAccess {

    /* renamed from: b */
    public static final C7968a f31144b = new C7968a(null);

    /* renamed from: c */
    private final C7955i[] f31145c;

    /* renamed from: d */
    private final int[] f31146d;

    /* renamed from: i.t$a */
    /* loaded from: classes2.dex */
    public static final class C7968a {
        private C7968a() {
        }

        public /* synthetic */ C7968a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        private final void m574a(long j, C7949f c7949f, int i, List<? extends C7955i> list, int i2, int i3, List<Integer> list2) {
            int i4;
            int i5;
            int i6;
            int i7;
            C7949f c7949f2;
            int i8 = i;
            if (i2 < i3) {
                for (int i9 = i2; i9 < i3; i9++) {
                    if (!(list.get(i9).m635s() >= i8)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                C7955i c7955i = list.get(i2);
                C7955i c7955i2 = list.get(i3 - 1);
                if (i8 == c7955i.m635s()) {
                    int i10 = i2 + 1;
                    i4 = i10;
                    i5 = list2.get(i2).intValue();
                    c7955i = list.get(i10);
                } else {
                    i4 = i2;
                    i5 = -1;
                }
                if (c7955i.m644d(i8) == c7955i2.m644d(i8)) {
                    int min = Math.min(c7955i.m635s(), c7955i2.m635s());
                    int i11 = 0;
                    for (int i12 = i8; i12 < min && c7955i.m644d(i12) == c7955i2.m644d(i12); i12++) {
                        i11++;
                    }
                    long m572c = j + m572c(c7949f) + 2 + i11 + 1;
                    c7949f.writeInt(-i11);
                    c7949f.writeInt(i5);
                    int i13 = i8 + i11;
                    while (i8 < i13) {
                        c7949f.writeInt(c7955i.m644d(i8) & 255);
                        i8++;
                    }
                    if (i4 + 1 == i3) {
                        if (!(i13 == list.get(i4).m635s())) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        c7949f.writeInt(list2.get(i4).intValue());
                        return;
                    }
                    C7949f c7949f3 = new C7949f();
                    c7949f.writeInt(((int) (m572c(c7949f3) + m572c)) * (-1));
                    m574a(m572c, c7949f3, i13, list, i4, i3, list2);
                    c7949f.mo565r(c7949f3);
                    return;
                }
                int i14 = 1;
                for (int i15 = i4 + 1; i15 < i3; i15++) {
                    if (list.get(i15 - 1).m644d(i8) != list.get(i15).m644d(i8)) {
                        i14++;
                    }
                }
                long m572c2 = j + m572c(c7949f) + 2 + (i14 * 2);
                c7949f.writeInt(i14);
                c7949f.writeInt(i5);
                for (int i16 = i4; i16 < i3; i16++) {
                    byte m644d = list.get(i16).m644d(i8);
                    if (i16 == i4 || m644d != list.get(i16 - 1).m644d(i8)) {
                        c7949f.writeInt(m644d & 255);
                    }
                }
                C7949f c7949f4 = new C7949f();
                while (i4 < i3) {
                    byte m644d2 = list.get(i4).m644d(i8);
                    int i17 = i4 + 1;
                    int i18 = i17;
                    while (true) {
                        if (i18 >= i3) {
                            i6 = i3;
                            break;
                        } else if (m644d2 != list.get(i18).m644d(i8)) {
                            i6 = i18;
                            break;
                        } else {
                            i18++;
                        }
                    }
                    if (i17 == i6 && i8 + 1 == list.get(i4).m635s()) {
                        c7949f.writeInt(list2.get(i4).intValue());
                        i7 = i6;
                        c7949f2 = c7949f4;
                    } else {
                        c7949f.writeInt(((int) (m572c2 + m572c(c7949f4))) * (-1));
                        i7 = i6;
                        c7949f2 = c7949f4;
                        m574a(m572c2, c7949f4, i8 + 1, list, i4, i6, list2);
                    }
                    c7949f4 = c7949f2;
                    i4 = i7;
                }
                c7949f.mo565r(c7949f4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* renamed from: b */
        static /* synthetic */ void m573b(C7968a c7968a, long j, C7949f c7949f, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            c7968a.m574a((i4 & 1) != 0 ? 0L : j, c7949f, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        /* renamed from: c */
        private final long m572c(C7949f c7949f) {
            return c7949f.m666d0() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
            continue;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C7967t m571d(C7955i... c7955iArr) {
            List m2140r;
            List m2095l;
            int m2101f;
            C7603l.m1980e(c7955iArr, "byteStrings");
            int i = 0;
            if (c7955iArr.length == 0) {
                return new C7967t(new C7955i[0], new int[]{0, -1}, null);
            }
            m2140r = C7507h.m2140r(c7955iArr);
            C7516p.m2089r(m2140r);
            ArrayList arrayList = new ArrayList(c7955iArr.length);
            for (C7955i c7955i : c7955iArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Integer[] numArr = (Integer[]) array;
            m2095l = C7512l.m2095l((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = c7955iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                m2101f = C7512l.m2101f(m2140r, c7955iArr[i2], 0, 0, 6, null);
                m2095l.set(m2101f, Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (!(((C7955i) m2140r.get(0)).m635s() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i4 = 0;
            while (i4 < m2140r.size()) {
                C7955i c7955i2 = (C7955i) m2140r.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < m2140r.size()) {
                    C7955i c7955i3 = (C7955i) m2140r.get(i6);
                    if (!c7955i3.m634t(c7955i2)) {
                        break;
                    }
                    if (!(c7955i3.m635s() != c7955i2.m635s())) {
                        throw new IllegalArgumentException(("duplicate option: " + c7955i3).toString());
                    } else if (((Number) m2095l.get(i6)).intValue() > ((Number) m2095l.get(i4)).intValue()) {
                        m2140r.remove(i6);
                        m2095l.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            C7949f c7949f = new C7949f();
            m573b(this, 0L, c7949f, 0, m2140r, 0, 0, m2095l, 53, null);
            int[] iArr = new int[(int) m572c(c7949f)];
            while (!c7949f.mo550i()) {
                iArr[i] = c7949f.readInt();
                i++;
            }
            Object[] copyOf = Arrays.copyOf(c7955iArr, c7955iArr.length);
            C7603l.m1981d(copyOf, "java.util.Arrays.copyOf(this, size)");
            return new C7967t((C7955i[]) copyOf, iArr, null);
        }
    }

    private C7967t(C7955i[] c7955iArr, int[] iArr) {
        this.f31145c = c7955iArr;
        this.f31146d = iArr;
    }

    public /* synthetic */ C7967t(C7955i[] c7955iArr, int[] iArr, C7598g c7598g) {
        this(c7955iArr, iArr);
    }

    @Override // p426f.p430s.AbstractC7488a
    /* renamed from: b */
    public int mo581b() {
        return this.f31145c.length;
    }

    /* renamed from: c */
    public /* bridge */ boolean m580c(C7955i c7955i) {
        return super.contains(c7955i);
    }

    @Override // p426f.p430s.AbstractC7488a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C7955i) {
            return m580c((C7955i) obj);
        }
        return false;
    }

    @Override // p426f.p430s.AbstractC7491b, java.util.List
    /* renamed from: d */
    public C7955i get(int i) {
        return this.f31145c[i];
    }

    /* renamed from: e */
    public final C7955i[] m578e() {
        return this.f31145c;
    }

    /* renamed from: f */
    public final int[] m577f() {
        return this.f31146d;
    }

    /* renamed from: g */
    public /* bridge */ int m576g(C7955i c7955i) {
        return super.indexOf(c7955i);
    }

    /* renamed from: h */
    public /* bridge */ int m575h(C7955i c7955i) {
        return super.lastIndexOf(c7955i);
    }

    @Override // p426f.p430s.AbstractC7491b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C7955i) {
            return m576g((C7955i) obj);
        }
        return -1;
    }

    @Override // p426f.p430s.AbstractC7491b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C7955i) {
            return m575h((C7955i) obj);
        }
        return -1;
    }
}
