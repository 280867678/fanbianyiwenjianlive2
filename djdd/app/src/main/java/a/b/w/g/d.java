package a.b.w.g;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import a.b.a.x;
import android.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: DiffUtil.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<g> f774a = new a();

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    static class a implements Comparator<g> {
        a() {
        }

        /* renamed from: a */
        public int compare(g gVar, g gVar2) {
            int i2 = gVar.f793a - gVar2.f793a;
            return i2 == 0 ? gVar.f794b - gVar2.f794b : i2;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract int a();

        public abstract boolean a(int i2, int i3);

        public abstract int b();

        public abstract boolean b(int i2, int i3);

        @h0
        public Object c(int i2, int i3) {
            return null;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: a.b.w.g.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0046d<T> {
        public abstract boolean a(@g0 T t, @g0 T t2);

        public abstract boolean b(@g0 T t, @g0 T t2);

        @h0
        public Object c(@g0 T t, @g0 T t2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        int f786a;

        /* renamed from: b  reason: collision with root package name */
        int f787b;

        /* renamed from: c  reason: collision with root package name */
        boolean f788c;

        public e(int i2, int i3, boolean z) {
            this.f786a = i2;
            this.f787b = i3;
            this.f788c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        int f789a;

        /* renamed from: b  reason: collision with root package name */
        int f790b;

        /* renamed from: c  reason: collision with root package name */
        int f791c;

        /* renamed from: d  reason: collision with root package name */
        int f792d;

        public f() {
        }

        public f(int i2, int i3, int i4, int i5) {
            this.f789a = i2;
            this.f790b = i3;
            this.f791c = i4;
            this.f792d = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        int f793a;

        /* renamed from: b  reason: collision with root package name */
        int f794b;

        /* renamed from: c  reason: collision with root package name */
        int f795c;

        /* renamed from: d  reason: collision with root package name */
        boolean f796d;

        /* renamed from: e  reason: collision with root package name */
        boolean f797e;

        g() {
        }
    }

    private d() {
    }

    @g0
    public static c a(@g0 b bVar) {
        return a(bVar, true);
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class c {
        public static final int NO_POSITION = -1;

        /* renamed from: h  reason: collision with root package name */
        private static final int f775h = 1;

        /* renamed from: i  reason: collision with root package name */
        private static final int f776i = 2;

        /* renamed from: j  reason: collision with root package name */
        private static final int f777j = 4;

        /* renamed from: k  reason: collision with root package name */
        private static final int f778k = 8;
        private static final int l = 16;
        private static final int m = 5;
        private static final int n = 31;

        /* renamed from: a  reason: collision with root package name */
        private final List<g> f779a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f780b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f781c;

        /* renamed from: d  reason: collision with root package name */
        private final b f782d;

        /* renamed from: e  reason: collision with root package name */
        private final int f783e;

        /* renamed from: f  reason: collision with root package name */
        private final int f784f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f785g;

        c(b bVar, List<g> list, int[] iArr, int[] iArr2, boolean z) {
            this.f779a = list;
            this.f780b = iArr;
            this.f781c = iArr2;
            Arrays.fill(this.f780b, 0);
            Arrays.fill(this.f781c, 0);
            this.f782d = bVar;
            this.f783e = bVar.b();
            this.f784f = bVar.a();
            this.f785g = z;
            b();
            c();
        }

        private void a(int i2, int i3, int i4) {
            if (this.f780b[i2 - 1] == 0) {
                a(i2, i3, i4, false);
            }
        }

        private void b() {
            g gVar = this.f779a.isEmpty() ? null : this.f779a.get(0);
            if (gVar == null || gVar.f793a != 0 || gVar.f794b != 0) {
                g gVar2 = new g();
                gVar2.f793a = 0;
                gVar2.f794b = 0;
                gVar2.f796d = false;
                gVar2.f795c = 0;
                gVar2.f797e = false;
                this.f779a.add(0, gVar2);
            }
        }

        private void c() {
            int i2 = this.f783e;
            int i3 = this.f784f;
            for (int size = this.f779a.size() - 1; size >= 0; size--) {
                g gVar = this.f779a.get(size);
                int i4 = gVar.f793a;
                int i5 = gVar.f795c;
                int i6 = i4 + i5;
                int i7 = gVar.f794b + i5;
                if (this.f785g) {
                    while (i2 > i6) {
                        a(i2, i3, size);
                        i2--;
                    }
                    while (i3 > i7) {
                        b(i2, i3, size);
                        i3--;
                    }
                }
                for (int i8 = 0; i8 < gVar.f795c; i8++) {
                    int i9 = gVar.f793a + i8;
                    int i10 = gVar.f794b + i8;
                    int i11 = this.f782d.a(i9, i10) ? 1 : 2;
                    this.f780b[i9] = (i10 << 5) | i11;
                    this.f781c[i10] = (i9 << 5) | i11;
                }
                i2 = gVar.f793a;
                i3 = gVar.f794b;
            }
        }

        public int a(@x(from = 0) int i2) {
            if (i2 >= 0) {
                int[] iArr = this.f781c;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    if ((i3 & 31) == 0) {
                        return -1;
                    }
                    return i3 >> 5;
                }
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i2 + ", new list size = " + this.f781c.length);
        }

        private boolean a(int i2, int i3, int i4, boolean z) {
            int i5;
            int i6;
            if (z) {
                i3--;
                i6 = i2;
                i5 = i3;
            } else {
                i6 = i2 - 1;
                i5 = i6;
            }
            while (i4 >= 0) {
                g gVar = this.f779a.get(i4);
                int i7 = gVar.f793a;
                int i8 = gVar.f795c;
                int i9 = i7 + i8;
                int i10 = gVar.f794b + i8;
                int i11 = 8;
                if (z) {
                    for (int i12 = i6 - 1; i12 >= i9; i12--) {
                        if (this.f782d.b(i12, i5)) {
                            if (!this.f782d.a(i12, i5)) {
                                i11 = 4;
                            }
                            this.f781c[i5] = (i12 << 5) | 16;
                            this.f780b[i12] = (i5 << 5) | i11;
                            return true;
                        }
                    }
                    continue;
                } else {
                    for (int i13 = i3 - 1; i13 >= i10; i13--) {
                        if (this.f782d.b(i5, i13)) {
                            if (!this.f782d.a(i5, i13)) {
                                i11 = 4;
                            }
                            int i14 = i2 - 1;
                            this.f780b[i14] = (i13 << 5) | 16;
                            this.f781c[i13] = (i14 << 5) | i11;
                            return true;
                        }
                    }
                    continue;
                }
                i6 = gVar.f793a;
                i3 = gVar.f794b;
                i4--;
            }
            return false;
        }

        private void b(int i2, int i3, int i4) {
            if (this.f781c[i3 - 1] == 0) {
                a(i2, i3, i4, true);
            }
        }

        public int b(@x(from = 0) int i2) {
            if (i2 >= 0) {
                int[] iArr = this.f780b;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    if ((i3 & 31) == 0) {
                        return -1;
                    }
                    return i3 >> 5;
                }
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i2 + ", old list size = " + this.f780b.length);
        }

        private void b(List<e> list, a.b.w.g.e eVar, int i2, int i3, int i4) {
            if (!this.f785g) {
                eVar.c(i2, i3);
                return;
            }
            for (int i5 = i3 - 1; i5 >= 0; i5--) {
                int i6 = i4 + i5;
                int i7 = this.f780b[i6] & 31;
                if (i7 == 0) {
                    eVar.c(i2 + i5, 1);
                    for (e eVar2 : list) {
                        eVar2.f787b--;
                    }
                } else if (i7 == 4 || i7 == 8) {
                    int i8 = this.f780b[i6] >> 5;
                    e a2 = a(list, i8, false);
                    eVar.a(i2 + i5, a2.f787b - 1);
                    if (i7 == 4) {
                        eVar.a(a2.f787b - 1, 1, this.f782d.c(i6, i8));
                    }
                } else if (i7 == 16) {
                    list.add(new e(i6, i2 + i5, true));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i6 + " " + Long.toBinaryString(i7));
                }
            }
        }

        public void a(@g0 RecyclerView.g gVar) {
            a(new a.b.w.g.a(gVar));
        }

        public void a(@g0 a.b.w.g.e eVar) {
            a.b.w.g.c cVar;
            if (eVar instanceof a.b.w.g.c) {
                cVar = (a.b.w.g.c) eVar;
            } else {
                cVar = new a.b.w.g.c(eVar);
            }
            List<e> arrayList = new ArrayList<>();
            int i2 = this.f783e;
            int i3 = this.f784f;
            int i4 = i3;
            for (int size = this.f779a.size() - 1; size >= 0; size--) {
                g gVar = this.f779a.get(size);
                int i5 = gVar.f795c;
                int i6 = gVar.f793a + i5;
                int i7 = gVar.f794b + i5;
                if (i6 < i2) {
                    b(arrayList, cVar, i6, i2 - i6, i6);
                }
                if (i7 < i4) {
                    a(arrayList, cVar, i6, i4 - i7, i7);
                }
                for (int i8 = i5 - 1; i8 >= 0; i8--) {
                    int[] iArr = this.f780b;
                    int i9 = gVar.f793a;
                    if ((iArr[i9 + i8] & 31) == 2) {
                        cVar.a(i9 + i8, 1, this.f782d.c(i9 + i8, gVar.f794b + i8));
                    }
                }
                i2 = gVar.f793a;
                i4 = gVar.f794b;
            }
            cVar.a();
        }

        private static e a(List<e> list, int i2, boolean z) {
            int size = list.size() - 1;
            while (size >= 0) {
                e eVar = list.get(size);
                if (eVar.f786a == i2 && eVar.f788c == z) {
                    list.remove(size);
                    while (size < list.size()) {
                        list.get(size).f787b += z ? 1 : -1;
                        size++;
                    }
                    return eVar;
                }
                size--;
            }
            return null;
        }

        private void a(List<e> list, a.b.w.g.e eVar, int i2, int i3, int i4) {
            if (!this.f785g) {
                eVar.b(i2, i3);
                return;
            }
            for (int i5 = i3 - 1; i5 >= 0; i5--) {
                int i6 = i4 + i5;
                int i7 = this.f781c[i6] & 31;
                if (i7 == 0) {
                    eVar.b(i2, 1);
                    for (e eVar2 : list) {
                        eVar2.f787b++;
                    }
                } else if (i7 == 4 || i7 == 8) {
                    int i8 = this.f781c[i6] >> 5;
                    eVar.a(a(list, i8, true).f787b, i2);
                    if (i7 == 4) {
                        eVar.a(i2, 1, this.f782d.c(i8, i6));
                    }
                } else if (i7 == 16) {
                    list.add(new e(i6, i2, false));
                } else {
                    throw new IllegalStateException("unknown flag for pos " + i6 + " " + Long.toBinaryString(i7));
                }
            }
        }

        @w0
        List<g> a() {
            return this.f779a;
        }
    }

    @g0
    public static c a(@g0 b bVar, boolean z) {
        int b2 = bVar.b();
        int a2 = bVar.a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f(0, b2, 0, a2));
        int abs = Math.abs(b2 - a2) + b2 + a2;
        int i2 = abs * 2;
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            f fVar = (f) arrayList2.remove(arrayList2.size() - 1);
            g a3 = a(bVar, fVar.f789a, fVar.f790b, fVar.f791c, fVar.f792d, iArr, iArr2, abs);
            if (a3 != null) {
                if (a3.f795c > 0) {
                    arrayList.add(a3);
                }
                a3.f793a += fVar.f789a;
                a3.f794b += fVar.f791c;
                f fVar2 = arrayList3.isEmpty() ? new f() : (f) arrayList3.remove(arrayList3.size() - 1);
                fVar2.f789a = fVar.f789a;
                fVar2.f791c = fVar.f791c;
                if (a3.f797e) {
                    fVar2.f790b = a3.f793a;
                    fVar2.f792d = a3.f794b;
                } else if (a3.f796d) {
                    fVar2.f790b = a3.f793a - 1;
                    fVar2.f792d = a3.f794b;
                } else {
                    fVar2.f790b = a3.f793a;
                    fVar2.f792d = a3.f794b - 1;
                }
                arrayList2.add(fVar2);
                if (!a3.f797e) {
                    int i3 = a3.f793a;
                    int i4 = a3.f795c;
                    fVar.f789a = i3 + i4;
                    fVar.f791c = a3.f794b + i4;
                } else if (a3.f796d) {
                    int i5 = a3.f793a;
                    int i6 = a3.f795c;
                    fVar.f789a = i5 + i6 + 1;
                    fVar.f791c = a3.f794b + i6;
                } else {
                    int i7 = a3.f793a;
                    int i8 = a3.f795c;
                    fVar.f789a = i7 + i8;
                    fVar.f791c = a3.f794b + i8 + 1;
                }
                arrayList2.add(fVar);
            } else {
                arrayList3.add(fVar);
            }
        }
        Collections.sort(arrayList, f774a);
        return new c(bVar, arrayList, iArr, iArr2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (r24[r13 - 1] < r24[r13 + r5]) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ba, code lost:
        if (r25[r13 - 1] < r25[r13 + 1]) goto L_0x00c7;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3 A[LOOP:4: B:49:0x00cf->B:53:0x00e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ee A[EDGE_INSN: B:84:0x00ee->B:55:0x00ee ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static a.b.w.g.d.g a(a.b.w.g.d.b r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.w.g.d.a(a.b.w.g.d$b, int, int, int, int, int[], int[], int):a.b.w.g.d$g");
    }
}
