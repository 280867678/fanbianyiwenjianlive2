package p460i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import p421f.p425s.AbstractC7149b;
import p421f.p425s.C7165h;
import p421f.p425s.C7170l;
import p421f.p425s.C7174p;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.s */
/* loaded from: classes2.dex */
public final class C7600s extends AbstractC7149b<C7589i> implements RandomAccess {

    /* renamed from: b */
    public static final C7601a f30272b = new C7601a(null);

    /* renamed from: c */
    private final C7589i[] f30273c;

    /* renamed from: d */
    private final int[] f30274d;

    /* renamed from: i.s$a */
    /* loaded from: classes2.dex */
    public static final class C7601a {
        private C7601a() {
        }

        public /* synthetic */ C7601a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        private final void m539a(long j, C7584f c7584f, int i, List<? extends C7589i> list, int i2, int i3, List<Integer> list2) {
            int i4;
            int i5;
            int i6;
            int i7;
            C7584f c7584f2;
            int i8 = i;
            if (i2 < i3) {
                for (int i9 = i2; i9 < i3; i9++) {
                    if (!(list.get(i9).m597s() >= i8)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                C7589i c7589i = list.get(i2);
                C7589i c7589i2 = list.get(i3 - 1);
                if (i8 == c7589i.m597s()) {
                    int i10 = i2 + 1;
                    i4 = i10;
                    i5 = list2.get(i2).intValue();
                    c7589i = list.get(i10);
                } else {
                    i4 = i2;
                    i5 = -1;
                }
                if (c7589i.m606d(i8) == c7589i2.m606d(i8)) {
                    int min = Math.min(c7589i.m597s(), c7589i2.m597s());
                    int i11 = 0;
                    for (int i12 = i8; i12 < min && c7589i.m606d(i12) == c7589i2.m606d(i12); i12++) {
                        i11++;
                    }
                    long m537c = j + m537c(c7584f) + 2 + i11 + 1;
                    c7584f.writeInt(-i11);
                    c7584f.writeInt(i5);
                    int i13 = i8 + i11;
                    while (i8 < i13) {
                        c7584f.writeInt(c7589i.m606d(i8) & 255);
                        i8++;
                    }
                    if (i4 + 1 == i3) {
                        if (!(i13 == list.get(i4).m597s())) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        c7584f.writeInt(list2.get(i4).intValue());
                        return;
                    }
                    C7584f c7584f3 = new C7584f();
                    c7584f.writeInt(((int) (m537c(c7584f3) + m537c)) * (-1));
                    m539a(m537c, c7584f3, i13, list, i4, i3, list2);
                    c7584f.mo533p(c7584f3);
                    return;
                }
                int i14 = 1;
                for (int i15 = i4 + 1; i15 < i3; i15++) {
                    if (list.get(i15 - 1).m606d(i8) != list.get(i15).m606d(i8)) {
                        i14++;
                    }
                }
                long m537c2 = j + m537c(c7584f) + 2 + (i14 * 2);
                c7584f.writeInt(i14);
                c7584f.writeInt(i5);
                for (int i16 = i4; i16 < i3; i16++) {
                    byte m606d = list.get(i16).m606d(i8);
                    if (i16 == i4 || m606d != list.get(i16 - 1).m606d(i8)) {
                        c7584f.writeInt(m606d & 255);
                    }
                }
                C7584f c7584f4 = new C7584f();
                while (i4 < i3) {
                    byte m606d2 = list.get(i4).m606d(i8);
                    int i17 = i4 + 1;
                    int i18 = i17;
                    while (true) {
                        if (i18 >= i3) {
                            i6 = i3;
                            break;
                        } else if (m606d2 != list.get(i18).m606d(i8)) {
                            i6 = i18;
                            break;
                        } else {
                            i18++;
                        }
                    }
                    if (i17 == i6 && i8 + 1 == list.get(i4).m597s()) {
                        c7584f.writeInt(list2.get(i4).intValue());
                        i7 = i6;
                        c7584f2 = c7584f4;
                    } else {
                        c7584f.writeInt(((int) (m537c2 + m537c(c7584f4))) * (-1));
                        i7 = i6;
                        c7584f2 = c7584f4;
                        m539a(m537c2, c7584f4, i8 + 1, list, i4, i6, list2);
                    }
                    c7584f4 = c7584f2;
                    i4 = i7;
                }
                c7584f.mo533p(c7584f4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* renamed from: b */
        static /* synthetic */ void m538b(C7601a c7601a, long j, C7584f c7584f, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            c7601a.m539a((i4 & 1) != 0 ? 0L : j, c7584f, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        /* renamed from: c */
        private final long m537c(C7584f c7584f) {
            return c7584f.m626X() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
            continue;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C7600s m536d(C7589i... c7589iArr) {
            List m2017q;
            List m1976k;
            int m1982e;
            C7261l.m1863e(c7589iArr, "byteStrings");
            int i = 0;
            if (c7589iArr.length == 0) {
                return new C7600s(new C7589i[0], new int[]{0, -1}, null);
            }
            m2017q = C7165h.m2017q(c7589iArr);
            C7174p.m1970q(m2017q);
            ArrayList arrayList = new ArrayList(c7589iArr.length);
            for (C7589i c7589i : c7589iArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Integer[] numArr = (Integer[]) array;
            m1976k = C7170l.m1976k((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = c7589iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                m1982e = C7170l.m1982e(m2017q, c7589iArr[i2], 0, 0, 6, null);
                m1976k.set(m1982e, Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (!(((C7589i) m2017q.get(0)).m597s() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i4 = 0;
            while (i4 < m2017q.size()) {
                C7589i c7589i2 = (C7589i) m2017q.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < m2017q.size()) {
                    C7589i c7589i3 = (C7589i) m2017q.get(i6);
                    if (!c7589i3.m596t(c7589i2)) {
                        break;
                    }
                    if (!(c7589i3.m597s() != c7589i2.m597s())) {
                        throw new IllegalArgumentException(("duplicate option: " + c7589i3).toString());
                    } else if (((Number) m1976k.get(i6)).intValue() > ((Number) m1976k.get(i4)).intValue()) {
                        m2017q.remove(i6);
                        m1976k.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            C7584f c7584f = new C7584f();
            m538b(this, 0L, c7584f, 0, m2017q, 0, 0, m1976k, 53, null);
            int[] iArr = new int[(int) m537c(c7584f)];
            while (!c7584f.mo520h()) {
                iArr[i] = c7584f.readInt();
                i++;
            }
            Object[] copyOf = Arrays.copyOf(c7589iArr, c7589iArr.length);
            C7261l.m1864d(copyOf, "java.util.Arrays.copyOf(this, size)");
            return new C7600s((C7589i[]) copyOf, iArr, null);
        }
    }

    private C7600s(C7589i[] c7589iArr, int[] iArr) {
        this.f30273c = c7589iArr;
        this.f30274d = iArr;
    }

    public /* synthetic */ C7600s(C7589i[] c7589iArr, int[] iArr, C7256g c7256g) {
        this(c7589iArr, iArr);
    }

    @Override // p421f.p425s.AbstractC7146a
    /* renamed from: b */
    public int mo546b() {
        return this.f30273c.length;
    }

    /* renamed from: c */
    public /* bridge */ boolean m545c(C7589i c7589i) {
        return super.contains(c7589i);
    }

    @Override // p421f.p425s.AbstractC7146a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C7589i) {
            return m545c((C7589i) obj);
        }
        return false;
    }

    @Override // p421f.p425s.AbstractC7149b, java.util.List
    /* renamed from: d */
    public C7589i get(int i) {
        return this.f30273c[i];
    }

    /* renamed from: e */
    public final C7589i[] m543e() {
        return this.f30273c;
    }

    /* renamed from: f */
    public final int[] m542f() {
        return this.f30274d;
    }

    /* renamed from: g */
    public /* bridge */ int m541g(C7589i c7589i) {
        return super.indexOf(c7589i);
    }

    /* renamed from: h */
    public /* bridge */ int m540h(C7589i c7589i) {
        return super.lastIndexOf(c7589i);
    }

    @Override // p421f.p425s.AbstractC7149b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C7589i) {
            return m541g((C7589i) obj);
        }
        return -1;
    }

    @Override // p421f.p425s.AbstractC7149b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C7589i) {
            return m540h((C7589i) obj);
        }
        return -1;
    }
}
