package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: DiffUtil.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<d> f1677a = new a();

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    class a implements Comparator<d> {
        a() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f1680a - dVar2.f1680a;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract int a();

        public abstract boolean a(int i, int i2);

        public abstract int b();

        public abstract boolean b(int i, int i2);

        @Nullable
        public Object c(int i, int i2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1678a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1679b;

        c(int i) {
            this.f1678a = new int[i];
            this.f1679b = this.f1678a.length / 2;
        }

        int[] a() {
            return this.f1678a;
        }

        int b(int i) {
            return this.f1678a[i + this.f1679b];
        }

        void a(int i, int i2) {
            this.f1678a[i + this.f1679b] = i2;
        }

        public void a(int i) {
            Arrays.fill(this.f1678a, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f1680a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1681b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1682c;

        d(int i, int i2, int i3) {
            this.f1680a = i;
            this.f1681b = i2;
            this.f1682c = i3;
        }

        int a() {
            return this.f1680a + this.f1682c;
        }

        int b() {
            return this.f1681b + this.f1682c;
        }
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static abstract class f<T> {
        public abstract boolean a(@NonNull T t, @NonNull T t2);

        public abstract boolean b(@NonNull T t, @NonNull T t2);

        @Nullable
        public Object c(@NonNull T t, @NonNull T t2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        int f1687a;

        /* renamed from: b  reason: collision with root package name */
        int f1688b;

        /* renamed from: c  reason: collision with root package name */
        boolean f1689c;

        g(int i, int i2, boolean z) {
            this.f1687a = i;
            this.f1688b = i2;
            this.f1689c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        int f1690a;

        /* renamed from: b  reason: collision with root package name */
        int f1691b;

        /* renamed from: c  reason: collision with root package name */
        int f1692c;

        /* renamed from: d  reason: collision with root package name */
        int f1693d;

        public h() {
        }

        int a() {
            return this.f1693d - this.f1692c;
        }

        int b() {
            return this.f1691b - this.f1690a;
        }

        public h(int i, int i2, int i3, int i4) {
            this.f1690a = i;
            this.f1691b = i2;
            this.f1692c = i3;
            this.f1693d = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$i  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0052i {

        /* renamed from: a  reason: collision with root package name */
        public int f1694a;

        /* renamed from: b  reason: collision with root package name */
        public int f1695b;

        /* renamed from: c  reason: collision with root package name */
        public int f1696c;

        /* renamed from: d  reason: collision with root package name */
        public int f1697d;
        public boolean e;

        C0052i() {
        }

        int a() {
            return Math.min(this.f1696c - this.f1694a, this.f1697d - this.f1695b);
        }

        boolean b() {
            return this.f1697d - this.f1695b != this.f1696c - this.f1694a;
        }

        boolean c() {
            return this.f1697d - this.f1695b > this.f1696c - this.f1694a;
        }

        @NonNull
        d d() {
            if (!b()) {
                int i = this.f1694a;
                return new d(i, this.f1695b, this.f1696c - i);
            } else if (this.e) {
                return new d(this.f1694a, this.f1695b, a());
            } else {
                if (c()) {
                    return new d(this.f1694a, this.f1695b + 1, a());
                }
                return new d(this.f1694a + 1, this.f1695b, a());
            }
        }
    }

    private i() {
    }

    @NonNull
    public static e a(@NonNull b bVar) {
        return a(bVar, true);
    }

    @Nullable
    private static C0052i b(h hVar, b bVar, c cVar, c cVar2, int i) {
        int i2;
        int i3;
        int i4;
        boolean z = true;
        if (Math.abs(hVar.b() - hVar.a()) % 2 != 1) {
            z = false;
        }
        int b2 = hVar.b() - hVar.a();
        int i5 = -i;
        for (int i6 = i5; i6 <= i; i6 += 2) {
            if (i6 == i5 || (i6 != i && cVar.b(i6 + 1) > cVar.b(i6 - 1))) {
                i3 = cVar.b(i6 + 1);
                i2 = i3;
            } else {
                int b3 = cVar.b(i6 - 1);
                i3 = b3 + 1;
                i2 = b3;
            }
            int i7 = (hVar.f1692c + (i3 - hVar.f1690a)) - i6;
            int i8 = (i == 0 || i3 != i2) ? i7 : i7 - 1;
            while (i3 < hVar.f1691b && i7 < hVar.f1693d) {
                if (!bVar.b(i3, i7)) {
                    break;
                }
                i3++;
                i7++;
            }
            cVar.a(i6, i3);
            if (z && (i4 = b2 - i6) >= i5 + 1 && i4 <= i - 1) {
                if (cVar2.b(i4) <= i3) {
                    C0052i iVar = new C0052i();
                    iVar.f1694a = i2;
                    iVar.f1695b = i8;
                    iVar.f1696c = i3;
                    iVar.f1697d = i7;
                    iVar.e = false;
                    return iVar;
                }
            }
        }
        return null;
    }

    @NonNull
    public static e a(@NonNull b bVar, boolean z) {
        int b2 = bVar.b();
        int a2 = bVar.a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, b2, 0, a2));
        int i = ((((b2 + a2) + 1) / 2) * 2) + 1;
        c cVar = new c(i);
        c cVar2 = new c(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            C0052i a3 = a(hVar, bVar, cVar, cVar2);
            if (a3 != null) {
                if (a3.a() > 0) {
                    arrayList.add(a3.d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f1690a = hVar.f1690a;
                hVar2.f1692c = hVar.f1692c;
                hVar2.f1691b = a3.f1694a;
                hVar2.f1693d = a3.f1695b;
                arrayList2.add(hVar2);
                hVar.f1691b = hVar.f1691b;
                hVar.f1693d = hVar.f1693d;
                hVar.f1690a = a3.f1696c;
                hVar.f1692c = a3.f1697d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f1677a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z);
    }

    /* compiled from: DiffUtil.java */
    /* loaded from: classes.dex */
    public static class e {
        public static final int h = -1;
        private static final int i = 1;
        private static final int j = 2;
        private static final int k = 4;
        private static final int l = 8;
        private static final int m = 12;
        private static final int n = 4;
        private static final int o = 15;

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f1683a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f1684b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f1685c;

        /* renamed from: d  reason: collision with root package name */
        private final b f1686d;
        private final int e;
        private final int f;
        private final boolean g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z) {
            this.f1683a = list;
            this.f1684b = iArr;
            this.f1685c = iArr2;
            Arrays.fill(this.f1684b, 0);
            Arrays.fill(this.f1685c, 0);
            this.f1686d = bVar;
            this.e = bVar.b();
            this.f = bVar.a();
            this.g = z;
            a();
            b();
        }

        private void a() {
            d dVar = this.f1683a.isEmpty() ? null : this.f1683a.get(0);
            if (!(dVar != null && dVar.f1680a == 0 && dVar.f1681b == 0)) {
                this.f1683a.add(0, new d(0, 0, 0));
            }
            this.f1683a.add(new d(this.e, this.f, 0));
        }

        private void b() {
            for (d dVar : this.f1683a) {
                for (int i2 = 0; i2 < dVar.f1682c; i2++) {
                    int i3 = dVar.f1680a + i2;
                    int i4 = dVar.f1681b + i2;
                    int i5 = this.f1686d.a(i3, i4) ? 1 : 2;
                    this.f1684b[i3] = (i4 << 4) | i5;
                    this.f1685c[i4] = (i3 << 4) | i5;
                }
            }
            if (this.g) {
                c();
            }
        }

        private void c() {
            int i2 = 0;
            for (d dVar : this.f1683a) {
                while (i2 < dVar.f1680a) {
                    if (this.f1684b[i2] == 0) {
                        c(i2);
                    }
                    i2++;
                }
                i2 = dVar.a();
            }
        }

        public int a(@IntRange(from = 0) int i2) {
            if (i2 < 0 || i2 >= this.f) {
                throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i2 + ", new list size = " + this.f);
            }
            int i3 = this.f1685c[i2];
            if ((i3 & 15) == 0) {
                return -1;
            }
            return i3 >> 4;
        }

        private void c(int i2) {
            int size = this.f1683a.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                d dVar = this.f1683a.get(i4);
                while (i3 < dVar.f1681b) {
                    if (this.f1685c[i3] != 0 || !this.f1686d.b(i2, i3)) {
                        i3++;
                    } else {
                        int i5 = this.f1686d.a(i2, i3) ? 8 : 4;
                        this.f1684b[i2] = (i3 << 4) | i5;
                        this.f1685c[i3] = (i2 << 4) | i5;
                        return;
                    }
                }
                i3 = dVar.b();
            }
        }

        public void a(@NonNull RecyclerView.Adapter adapter) {
            a(new androidx.recyclerview.widget.b(adapter));
        }

        public void a(@NonNull t tVar) {
            androidx.recyclerview.widget.f fVar;
            int i2;
            if (tVar instanceof androidx.recyclerview.widget.f) {
                fVar = (androidx.recyclerview.widget.f) tVar;
            } else {
                fVar = new androidx.recyclerview.widget.f(tVar);
            }
            int i3 = this.e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i4 = this.e;
            int i5 = this.f;
            for (int size = this.f1683a.size() - 1; size >= 0; size--) {
                d dVar = this.f1683a.get(size);
                int a2 = dVar.a();
                int b2 = dVar.b();
                while (true) {
                    if (i4 > a2) {
                        i4--;
                        int i6 = this.f1684b[i4];
                        if ((i6 & 12) != 0) {
                            int i7 = i6 >> 4;
                            g a3 = a(arrayDeque, i7, false);
                            if (a3 != null) {
                                int i8 = (i3 - a3.f1688b) - 1;
                                fVar.a(i4, i8);
                                if ((i6 & 4) != 0) {
                                    fVar.a(i8, 1, this.f1686d.c(i4, i7));
                                }
                            } else {
                                arrayDeque.add(new g(i4, (i3 - i4) - 1, true));
                            }
                        } else {
                            fVar.c(i4, 1);
                            i3--;
                        }
                    }
                }
                while (i5 > b2) {
                    i5--;
                    int i9 = this.f1685c[i5];
                    if ((i9 & 12) != 0) {
                        int i10 = i9 >> 4;
                        g a4 = a(arrayDeque, i10, true);
                        if (a4 == null) {
                            arrayDeque.add(new g(i5, i3 - i4, false));
                        } else {
                            fVar.a((i3 - a4.f1688b) - 1, i4);
                            if ((i9 & 4) != 0) {
                                fVar.a(i4, 1, this.f1686d.c(i10, i5));
                            }
                        }
                    } else {
                        fVar.b(i4, 1);
                        i3++;
                    }
                }
                int i11 = dVar.f1680a;
                int i12 = dVar.f1681b;
                for (i2 = 0; i2 < dVar.f1682c; i2++) {
                    if ((this.f1684b[i11] & 15) == 2) {
                        fVar.a(i11, 1, this.f1686d.c(i11, i12));
                    }
                    i11++;
                    i12++;
                }
                i4 = dVar.f1680a;
                i5 = dVar.f1681b;
            }
            fVar.a();
        }

        public int b(@IntRange(from = 0) int i2) {
            if (i2 < 0 || i2 >= this.e) {
                throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i2 + ", old list size = " + this.e);
            }
            int i3 = this.f1684b[i2];
            if ((i3 & 15) == 0) {
                return -1;
            }
            return i3 >> 4;
        }

        @Nullable
        private static g a(Collection<g> collection, int i2, boolean z) {
            g gVar;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = it.next();
                if (gVar.f1687a == i2 && gVar.f1689c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next = it.next();
                if (z) {
                    next.f1688b--;
                } else {
                    next.f1688b++;
                }
            }
            return gVar;
        }
    }

    @Nullable
    private static C0052i a(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.b() >= 1 && hVar.a() >= 1) {
            int b2 = ((hVar.b() + hVar.a()) + 1) / 2;
            cVar.a(1, hVar.f1690a);
            cVar2.a(1, hVar.f1691b);
            for (int i = 0; i < b2; i++) {
                C0052i b3 = b(hVar, bVar, cVar, cVar2, i);
                if (b3 != null) {
                    return b3;
                }
                C0052i a2 = a(hVar, bVar, cVar, cVar2, i);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return null;
    }

    @Nullable
    private static C0052i a(h hVar, b bVar, c cVar, c cVar2, int i) {
        int i2;
        int i3;
        int i4;
        boolean z = (hVar.b() - hVar.a()) % 2 == 0;
        int b2 = hVar.b() - hVar.a();
        int i5 = -i;
        for (int i6 = i5; i6 <= i; i6 += 2) {
            if (i6 == i5 || (i6 != i && cVar2.b(i6 + 1) < cVar2.b(i6 - 1))) {
                i3 = cVar2.b(i6 + 1);
                i2 = i3;
            } else {
                int b3 = cVar2.b(i6 - 1);
                i3 = b3 - 1;
                i2 = b3;
            }
            int i7 = hVar.f1693d - ((hVar.f1691b - i3) - i6);
            int i8 = (i == 0 || i3 != i2) ? i7 : i7 + 1;
            while (i3 > hVar.f1690a && i7 > hVar.f1692c) {
                if (!bVar.b(i3 - 1, i7 - 1)) {
                    break;
                }
                i3--;
                i7--;
            }
            cVar2.a(i6, i3);
            if (z && (i4 = b2 - i6) >= i5 && i4 <= i) {
                if (cVar.b(i4) >= i3) {
                    C0052i iVar = new C0052i();
                    iVar.f1694a = i3;
                    iVar.f1695b = i7;
                    iVar.f1696c = i2;
                    iVar.f1697d = i8;
                    iVar.e = true;
                    return iVar;
                }
            }
        }
        return null;
    }
}
