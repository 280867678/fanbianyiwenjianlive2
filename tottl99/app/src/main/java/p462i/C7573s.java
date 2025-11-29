package p462i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import p423f.p427s.AbstractC7122b;
import p423f.p427s.C7138h;
import p423f.p427s.C7143l;
import p423f.p427s.C7147p;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.s */
/* loaded from: classes2.dex */
public final class C7573s extends AbstractC7122b<C7562i> implements RandomAccess {

    /* renamed from: b */
    public static final C7574a f27423b = new C7574a(null);

    /* renamed from: c */
    private final C7562i[] f27424c;

    /* renamed from: d */
    private final int[] f27425d;

    /* renamed from: i.s$a */
    /* loaded from: classes2.dex */
    public static final class C7574a {
        private C7574a() {
        }

        public /* synthetic */ C7574a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        private final void m32223a(long j, C7557f c7557f, int i, List<? extends C7562i> list, int i2, int i3, List<Integer> list2) {
            int i4;
            int i5;
            int i6;
            int i7;
            C7557f c7557f2;
            int i8 = i;
            if (i2 < i3) {
                for (int i9 = i2; i9 < i3; i9++) {
                    if (!(list.get(i9).mo26073s() >= i8)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                C7562i c7562i = list.get(i2);
                C7562i c7562i2 = list.get(i3 - 1);
                if (i8 == c7562i.mo26073s()) {
                    int i10 = i2 + 1;
                    i4 = i10;
                    i5 = list2.get(i2).intValue();
                    c7562i = list.get(i10);
                } else {
                    i4 = i2;
                    i5 = -1;
                }
                if (c7562i.mo26056d(i8) == c7562i2.mo26056d(i8)) {
                    int min = Math.min(c7562i.mo26073s(), c7562i2.mo26073s());
                    int i11 = 0;
                    for (int i12 = i8; i12 < min && c7562i.mo26056d(i12) == c7562i2.mo26056d(i12); i12++) {
                        i11++;
                    }
                    long m32225c = j + m32225c(c7557f) + 2 + i11 + 1;
                    c7557f.writeInt(-i11);
                    c7557f.writeInt(i5);
                    int i13 = i8 + i11;
                    while (i8 < i13) {
                        c7557f.writeInt(c7562i.mo26056d(i8) & 255);
                        i8++;
                    }
                    if (i4 + 1 == i3) {
                        if (!(i13 == list.get(i4).mo26073s())) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        c7557f.writeInt(list2.get(i4).intValue());
                        return;
                    }
                    C7557f c7557f3 = new C7557f();
                    c7557f.writeInt(((int) (m32225c(c7557f3) + m32225c)) * (-1));
                    m32223a(m32225c, c7557f3, i13, list, i4, i3, list2);
                    c7557f.mo26019p(c7557f3);
                    return;
                }
                int i14 = 1;
                for (int i15 = i4 + 1; i15 < i3; i15++) {
                    if (list.get(i15 - 1).mo26056d(i8) != list.get(i15).mo26056d(i8)) {
                        i14++;
                    }
                }
                long m32225c2 = j + m32225c(c7557f) + 2 + (i14 * 2);
                c7557f.writeInt(i14);
                c7557f.writeInt(i5);
                for (int i16 = i4; i16 < i3; i16++) {
                    byte mo26056d = list.get(i16).mo26056d(i8);
                    if (i16 == i4 || mo26056d != list.get(i16 - 1).mo26056d(i8)) {
                        c7557f.writeInt(mo26056d & 255);
                    }
                }
                C7557f c7557f4 = new C7557f();
                while (i4 < i3) {
                    byte mo26056d2 = list.get(i4).mo26056d(i8);
                    int i17 = i4 + 1;
                    int i18 = i17;
                    while (true) {
                        if (i18 >= i3) {
                            i6 = i3;
                            break;
                        } else if (mo26056d2 != list.get(i18).mo26056d(i8)) {
                            i6 = i18;
                            break;
                        } else {
                            i18++;
                        }
                    }
                    if (i17 == i6 && i8 + 1 == list.get(i4).mo26073s()) {
                        c7557f.writeInt(list2.get(i4).intValue());
                        i7 = i6;
                        c7557f2 = c7557f4;
                    } else {
                        c7557f.writeInt(((int) (m32225c2 + m32225c(c7557f4))) * (-1));
                        i7 = i6;
                        c7557f2 = c7557f4;
                        m32223a(m32225c2, c7557f4, i8 + 1, list, i4, i6, list2);
                    }
                    c7557f4 = c7557f2;
                    i4 = i7;
                }
                c7557f.mo26019p(c7557f4);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        /* renamed from: b */
        static /* synthetic */ void m32224b(C7574a c7574a, long j, C7557f c7557f, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            c7574a.m32223a((i4 & 1) != 0 ? 0L : j, c7557f, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        /* renamed from: c */
        private final long m32225c(C7557f c7557f) {
            return c7557f.mo25987X() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
            continue;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C7573s mo26098d(C7562i... c7562iArr) {
            List m30449q;
            List m30490k;
            int m30484e;
            C7234l.m30617e(c7562iArr, "byteStrings");
            int i = 0;
            if (c7562iArr.length == 0) {
                return new C7573s(new C7562i[0], new int[]{0, -1}, null);
            }
            m30449q = C7138h.m30449q(c7562iArr);
            C7147p.m30496q(m30449q);
            ArrayList arrayList = new ArrayList(c7562iArr.length);
            for (C7562i c7562i : c7562iArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Integer[] numArr = (Integer[]) array;
            m30490k = C7143l.m30490k((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = c7562iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                m30484e = C7143l.m30484e(m30449q, c7562iArr[i2], 0, 0, 6, null);
                m30490k.set(m30484e, Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (!(((C7562i) m30449q.get(0)).mo26073s() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i4 = 0;
            while (i4 < m30449q.size()) {
                C7562i c7562i2 = (C7562i) m30449q.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < m30449q.size()) {
                    C7562i c7562i3 = (C7562i) m30449q.get(i6);
                    if (!c7562i3.mo26074t(c7562i2)) {
                        break;
                    }
                    if (!(c7562i3.mo26073s() != c7562i2.mo26073s())) {
                        throw new IllegalArgumentException(("duplicate option: " + c7562i3).toString());
                    } else if (((Number) m30490k.get(i6)).intValue() > ((Number) m30490k.get(i4)).intValue()) {
                        m30449q.remove(i6);
                        m30490k.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            C7557f c7557f = new C7557f();
            m32224b(this, 0L, c7557f, 0, m30449q, 0, 0, m30490k, 53, null);
            int[] iArr = new int[(int) m32225c(c7557f)];
            while (!c7557f.mo26004h()) {
                iArr[i] = c7557f.readInt();
                i++;
            }
            Object[] copyOf = Arrays.copyOf(c7562iArr, c7562iArr.length);
            C7234l.m30616d(copyOf, "java.util.Arrays.copyOf(this, size)");
            return new C7573s((C7562i[]) copyOf, iArr, null);
        }
    }

    private C7573s(C7562i[] c7562iArr, int[] iArr) {
        this.f27424c = c7562iArr;
        this.f27425d = iArr;
    }

    public /* synthetic */ C7573s(C7562i[] c7562iArr, int[] iArr, C7229g c7229g) {
        this(c7562iArr, iArr);
    }

    @Override // p423f.p427s.AbstractC7119a
    /* renamed from: b */
    public int mo24842b() {
        return this.f27424c.length;
    }

    /* renamed from: c */
    public /* bridge */ boolean mo26092c(C7562i c7562i) {
        return super.contains(c7562i);
    }

    @Override // p423f.p427s.AbstractC7119a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C7562i) {
            return mo26092c((C7562i) obj);
        }
        return false;
    }

    @Override // p423f.p427s.AbstractC7122b, java.util.List
    /* renamed from: d */
    public C7562i get(int i) {
        return this.f27424c[i];
    }

    /* renamed from: e */
    public final C7562i[] mo26094e() {
        return this.f27424c;
    }

    /* renamed from: f */
    public final int[] mo26095f() {
        return this.f27425d;
    }

    /* renamed from: g */
    public /* bridge */ int mo26096g(C7562i c7562i) {
        return super.indexOf(c7562i);
    }

    /* renamed from: h */
    public /* bridge */ int mo26097h(C7562i c7562i) {
        return super.lastIndexOf(c7562i);
    }

    @Override // p423f.p427s.AbstractC7122b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C7562i) {
            return mo26096g((C7562i) obj);
        }
        return -1;
    }

    @Override // p423f.p427s.AbstractC7122b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C7562i) {
            return mo26097h((C7562i) obj);
        }
        return -1;
    }
}
