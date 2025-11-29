package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.i */
/* loaded from: classes.dex */
public class DiffUtil {

    /* renamed from: a */
    private static final Comparator<C0878f> f6544a = new Comparator<C0878f>() { // from class: androidx.recyclerview.widget.i.1
        /* renamed from: a */
        public int compare(C0878f fVar, C0878f fVar2) {
            int i = fVar.f6567a - fVar2.f6567a;
            return i == 0 ? fVar.f6568b - fVar2.f6568b : i;
        }
    };

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0873a {
        /* renamed from: a */
        public abstract int mo9839a();

        /* renamed from: a */
        public abstract boolean mo9838a(int i, int i2);

        /* renamed from: b */
        public abstract int mo9836b();

        /* renamed from: b */
        public abstract boolean mo9835b(int i, int i2);

        @Nullable
        /* renamed from: c */
        public Object mo9832c(int i, int i2) {
            return null;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0875c<T> {
        /* renamed from: a */
        public abstract boolean m32163a(@NonNull T t, @NonNull T t2);

        /* renamed from: b */
        public abstract boolean m32162b(@NonNull T t, @NonNull T t2);

        @Nullable
        /* renamed from: c */
        public Object m32161c(@NonNull T t, @NonNull T t2) {
            return null;
        }
    }

    private DiffUtil() {
    }

    @NonNull
    /* renamed from: a */
    public static C0874b m32180a(@NonNull AbstractC0873a aVar) {
        return m32178a(aVar, true);
    }

    @NonNull
    /* renamed from: a */
    public static C0874b m32178a(@NonNull AbstractC0873a aVar, boolean z) {
        int a = aVar.mo9839a();
        int b = aVar.mo9836b();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0877e(0, a, 0, b));
        int abs = Math.abs(a - b) + a + b;
        int i = abs * 2;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0877e eVar = (C0877e) arrayList2.remove(arrayList2.size() - 1);
            C0878f a2 = m32179a(aVar, eVar.f6563a, eVar.f6564b, eVar.f6565c, eVar.f6566d, iArr, iArr2, abs);
            if (a2 != null) {
                if (a2.f6569c > 0) {
                    arrayList.add(a2);
                }
                a2.f6567a += eVar.f6563a;
                a2.f6568b += eVar.f6565c;
                C0877e eVar2 = arrayList3.isEmpty() ? new C0877e() : (C0877e) arrayList3.remove(arrayList3.size() - 1);
                eVar2.f6563a = eVar.f6563a;
                eVar2.f6565c = eVar.f6565c;
                if (a2.f6571e) {
                    eVar2.f6564b = a2.f6567a;
                    eVar2.f6566d = a2.f6568b;
                } else if (a2.f6570d) {
                    eVar2.f6564b = a2.f6567a - 1;
                    eVar2.f6566d = a2.f6568b;
                } else {
                    eVar2.f6564b = a2.f6567a;
                    eVar2.f6566d = a2.f6568b - 1;
                }
                arrayList2.add(eVar2);
                if (!a2.f6571e) {
                    eVar.f6563a = a2.f6567a + a2.f6569c;
                    eVar.f6565c = a2.f6568b + a2.f6569c;
                } else if (a2.f6570d) {
                    eVar.f6563a = a2.f6567a + a2.f6569c + 1;
                    eVar.f6565c = a2.f6568b + a2.f6569c;
                } else {
                    eVar.f6563a = a2.f6567a + a2.f6569c;
                    eVar.f6565c = a2.f6568b + a2.f6569c + 1;
                }
                arrayList2.add(eVar);
            } else {
                arrayList3.add(eVar);
            }
        }
        Collections.sort(arrayList, f6544a);
        return new C0874b(aVar, arrayList, iArr, iArr2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (r24[r13 - 1] < r24[r13 + r5]) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bc, code lost:
        if (r25[r13 - 1] < r25[r13 + 1]) goto L_0x00c9;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e5 A[LOOP:4: B:49:0x00d1->B:53:0x00e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0 A[EDGE_INSN: B:85:0x00f0->B:55:0x00f0 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.recyclerview.widget.DiffUtil.C0878f m32179a(androidx.recyclerview.widget.DiffUtil.AbstractC0873a r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.m32179a(androidx.recyclerview.widget.i$a, int, int, int, int, int[], int[], int):androidx.recyclerview.widget.i$f");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$f */
    /* loaded from: classes.dex */
    public static class C0878f {

        /* renamed from: a */
        int f6567a;

        /* renamed from: b */
        int f6568b;

        /* renamed from: c */
        int f6569c;

        /* renamed from: d */
        boolean f6570d;

        /* renamed from: e */
        boolean f6571e;

        C0878f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$e */
    /* loaded from: classes.dex */
    public static class C0877e {

        /* renamed from: a */
        int f6563a;

        /* renamed from: b */
        int f6564b;

        /* renamed from: c */
        int f6565c;

        /* renamed from: d */
        int f6566d;

        public C0877e() {
        }

        public C0877e(int i, int i2, int i3, int i4) {
            this.f6563a = i;
            this.f6564b = i2;
            this.f6565c = i3;
            this.f6566d = i4;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$b */
    /* loaded from: classes.dex */
    public static class C0874b {

        /* renamed from: a */
        public static final int f6545a = -1;

        /* renamed from: b */
        private static final int f6546b = 1;

        /* renamed from: c */
        private static final int f6547c = 2;

        /* renamed from: d */
        private static final int f6548d = 4;

        /* renamed from: e */
        private static final int f6549e = 8;

        /* renamed from: f */
        private static final int f6550f = 16;

        /* renamed from: g */
        private static final int f6551g = 5;

        /* renamed from: h */
        private static final int f6552h = 31;

        /* renamed from: i */
        private final List<C0878f> f6553i;

        /* renamed from: j */
        private final int[] f6554j;

        /* renamed from: k */
        private final int[] f6555k;

        /* renamed from: l */
        private final AbstractC0873a f6556l;

        /* renamed from: m */
        private final int f6557m;

        /* renamed from: n */
        private final int f6558n;

        /* renamed from: o */
        private final boolean f6559o;

        C0874b(AbstractC0873a aVar, List<C0878f> list, int[] iArr, int[] iArr2, boolean z) {
            this.f6553i = list;
            this.f6554j = iArr;
            this.f6555k = iArr2;
            Arrays.fill(this.f6554j, 0);
            Arrays.fill(this.f6555k, 0);
            this.f6556l = aVar;
            this.f6557m = aVar.mo9839a();
            this.f6558n = aVar.mo9836b();
            this.f6559o = z;
            m32168b();
            m32164c();
        }

        /* renamed from: b */
        private void m32168b() {
            C0878f fVar = this.f6553i.isEmpty() ? null : this.f6553i.get(0);
            if (fVar == null || fVar.f6567a != 0 || fVar.f6568b != 0) {
                C0878f fVar2 = new C0878f();
                fVar2.f6567a = 0;
                fVar2.f6568b = 0;
                fVar2.f6570d = false;
                fVar2.f6569c = 0;
                fVar2.f6571e = false;
                this.f6553i.add(0, fVar2);
            }
        }

        /* renamed from: c */
        private void m32164c() {
            int i = this.f6557m;
            int i2 = this.f6558n;
            for (int size = this.f6553i.size() - 1; size >= 0; size--) {
                C0878f fVar = this.f6553i.get(size);
                int i3 = fVar.f6567a + fVar.f6569c;
                int i4 = fVar.f6568b + fVar.f6569c;
                if (this.f6559o) {
                    while (i > i3) {
                        m32174a(i, i2, size);
                        i--;
                    }
                    while (i2 > i4) {
                        m32166b(i, i2, size);
                        i2--;
                    }
                }
                for (int i5 = 0; i5 < fVar.f6569c; i5++) {
                    int i6 = fVar.f6567a + i5;
                    int i7 = fVar.f6568b + i5;
                    int i8 = this.f6556l.mo9835b(i6, i7) ? 1 : 2;
                    this.f6554j[i6] = (i7 << 5) | i8;
                    this.f6555k[i7] = (i6 << 5) | i8;
                }
                i = fVar.f6567a;
                i2 = fVar.f6568b;
            }
        }

        /* renamed from: a */
        private void m32174a(int i, int i2, int i3) {
            if (this.f6554j[i - 1] == 0) {
                m32173a(i, i2, i3, false);
            }
        }

        /* renamed from: b */
        private void m32166b(int i, int i2, int i3) {
            if (this.f6555k[i2 - 1] == 0) {
                m32173a(i, i2, i3, true);
            }
        }

        /* renamed from: a */
        public int m32175a(@IntRange(from = 0) int i) {
            if (i >= 0) {
                int[] iArr = this.f6554j;
                if (i < iArr.length) {
                    int i2 = iArr[i];
                    if ((i2 & 31) == 0) {
                        return -1;
                    }
                    return i2 >> 5;
                }
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i + ", old list size = " + this.f6554j.length);
        }

        /* renamed from: b */
        public int m32167b(@IntRange(from = 0) int i) {
            if (i >= 0) {
                int[] iArr = this.f6555k;
                if (i < iArr.length) {
                    int i2 = iArr[i];
                    if ((i2 & 31) == 0) {
                        return -1;
                    }
                    return i2 >> 5;
                }
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i + ", new list size = " + this.f6555k.length);
        }

        /* renamed from: a */
        private boolean m32173a(int i, int i2, int i3, boolean z) {
            int i4;
            int i5;
            if (z) {
                i2--;
                i5 = i;
                i4 = i2;
            } else {
                i5 = i - 1;
                i4 = i5;
            }
            while (i3 >= 0) {
                C0878f fVar = this.f6553i.get(i3);
                int i6 = fVar.f6567a + fVar.f6569c;
                int i7 = fVar.f6568b + fVar.f6569c;
                int i8 = 8;
                if (z) {
                    for (int i9 = i5 - 1; i9 >= i6; i9--) {
                        if (this.f6556l.mo9838a(i9, i4)) {
                            if (!this.f6556l.mo9835b(i9, i4)) {
                                i8 = 4;
                            }
                            this.f6555k[i4] = (i9 << 5) | 16;
                            this.f6554j[i9] = (i4 << 5) | i8;
                            return true;
                        }
                    }
                    continue;
                } else {
                    for (int i10 = i2 - 1; i10 >= i7; i10--) {
                        if (this.f6556l.mo9838a(i4, i10)) {
                            if (!this.f6556l.mo9835b(i4, i10)) {
                                i8 = 4;
                            }
                            int i11 = i - 1;
                            this.f6554j[i11] = (i10 << 5) | 16;
                            this.f6555k[i10] = (i11 << 5) | i8;
                            return true;
                        }
                    }
                    continue;
                }
                i5 = fVar.f6567a;
                i2 = fVar.f6568b;
                i3--;
            }
            return false;
        }

        /* renamed from: a */
        public void m32172a(@NonNull RecyclerView.AbstractC0805a aVar) {
            m32171a(new AdapterListUpdateCallback(aVar));
        }

        /* renamed from: a */
        public void m32171a(@NonNull ListUpdateCallback tVar) {
            BatchingListUpdateCallback fVar;
            if (tVar instanceof BatchingListUpdateCallback) {
                fVar = (BatchingListUpdateCallback) tVar;
            } else {
                fVar = new BatchingListUpdateCallback(tVar);
            }
            List<C0876d> arrayList = new ArrayList<>();
            int i = this.f6557m;
            int i2 = this.f6558n;
            int i3 = i2;
            for (int size = this.f6553i.size() - 1; size >= 0; size--) {
                C0878f fVar2 = this.f6553i.get(size);
                int i4 = fVar2.f6569c;
                int i5 = fVar2.f6567a + i4;
                int i6 = fVar2.f6568b + i4;
                if (i5 < i) {
                    m32165b(arrayList, fVar, i5, i - i5, i5);
                }
                if (i6 < i3) {
                    m32169a(arrayList, fVar, i5, i3 - i6, i6);
                }
                for (int i7 = i4 - 1; i7 >= 0; i7--) {
                    if ((this.f6554j[fVar2.f6567a + i7] & 31) == 2) {
                        fVar.mo32016a(fVar2.f6567a + i7, 1, this.f6556l.mo9832c(fVar2.f6567a + i7, fVar2.f6568b + i7));
                    }
                }
                i = fVar2.f6567a;
                i3 = fVar2.f6568b;
            }
            fVar.m32239a();
        }

        /* renamed from: a */
        private static C0876d m32170a(List<C0876d> list, int i, boolean z) {
            int size = list.size() - 1;
            while (size >= 0) {
                C0876d dVar = list.get(size);
                if (dVar.f6560a == i && dVar.f6562c == z) {
                    list.remove(size);
                    while (size < list.size()) {
                        list.get(size).f6561b += z ? 1 : -1;
                        size++;
                    }
                    return dVar;
                }
                size--;
            }
            return null;
        }

        /* renamed from: a */
        private void m32169a(List<C0876d> list, ListUpdateCallback tVar, int i, int i2, int i3) {
            if (!this.f6559o) {
                tVar.mo32017a(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.f6555k[i5] & 31;
                if (i6 == 0) {
                    tVar.mo32017a(i, 1);
                    for (C0876d dVar : list) {
                        dVar.f6561b++;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = this.f6555k[i5] >> 5;
                    tVar.mo32014c(m32170a(list, i7, true).f6561b, i);
                    if (i6 == 4) {
                        tVar.mo32016a(i, 1, this.f6556l.mo9832c(i7, i5));
                    }
                } else if (i6 == 16) {
                    list.add(new C0876d(i5, i, false));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }

        /* renamed from: b */
        private void m32165b(List<C0876d> list, ListUpdateCallback tVar, int i, int i2, int i3) {
            if (!this.f6559o) {
                tVar.mo32015b(i, i2);
                return;
            }
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                int i5 = i3 + i4;
                int i6 = this.f6554j[i5] & 31;
                if (i6 == 0) {
                    tVar.mo32015b(i + i4, 1);
                    for (C0876d dVar : list) {
                        dVar.f6561b--;
                    }
                } else if (i6 == 4 || i6 == 8) {
                    int i7 = this.f6554j[i5] >> 5;
                    C0876d a = m32170a(list, i7, false);
                    tVar.mo32014c(i + i4, a.f6561b - 1);
                    if (i6 == 4) {
                        tVar.mo32016a(a.f6561b - 1, 1, this.f6556l.mo9832c(i5, i7));
                    }
                } else if (i6 == 16) {
                    list.add(new C0876d(i5, i + i4, true));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i5 + " " + Long.toBinaryString(i6));
                }
            }
        }

        @VisibleForTesting
        /* renamed from: a */
        List<C0878f> m32176a() {
            return this.f6553i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$d */
    /* loaded from: classes.dex */
    public static class C0876d {

        /* renamed from: a */
        int f6560a;

        /* renamed from: b */
        int f6561b;

        /* renamed from: c */
        boolean f6562c;

        public C0876d(int i, int i2, boolean z) {
            this.f6560a = i;
            this.f6561b = i2;
            this.f6562c = z;
        }
    }
}
