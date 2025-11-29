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

/* renamed from: androidx.recyclerview.widget.i */
/* loaded from: classes.dex */
public class DiffUtil {

    /* renamed from: a */
    private static final Comparator<C1016c> f7828a = new Comparator<C1016c>() { // from class: androidx.recyclerview.widget.i.1
        /* renamed from: a */
        public int compare(C1016c cVar, C1016c cVar2) {
            return cVar.f7831a - cVar2.f7831a;
        }
    };

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1014a {
        /* renamed from: a */
        public abstract int mo12262a();

        /* renamed from: a */
        public abstract boolean mo12261a(int i, int i2);

        /* renamed from: b */
        public abstract int mo12259b();

        /* renamed from: b */
        public abstract boolean mo12258b(int i, int i2);

        @Nullable
        /* renamed from: c */
        public Object mo12255c(int i, int i2) {
            return null;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1018e<T> {
        /* renamed from: a */
        public abstract boolean mo27161a(@NonNull T t, @NonNull T t2);

        /* renamed from: b */
        public abstract boolean mo27160b(@NonNull T t, @NonNull T t2);

        @Nullable
        /* renamed from: c */
        public Object mo27159c(@NonNull T t, @NonNull T t2) {
            return null;
        }
    }

    private DiffUtil() {
    }

    @NonNull
    /* renamed from: a */
    public static C1017d m36241a(@NonNull AbstractC1014a aVar) {
        return m36240a(aVar, true);
    }

    @NonNull
    /* renamed from: a */
    public static C1017d m36240a(@NonNull AbstractC1014a aVar, boolean z) {
        int a = aVar.mo12262a();
        int b = aVar.mo12259b();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C1020g(0, a, 0, b));
        int i = ((((a + b) + 1) / 2) * 2) + 1;
        C1015b bVar = new C1015b(i);
        C1015b bVar2 = new C1015b(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C1020g gVar = (C1020g) arrayList2.remove(arrayList2.size() - 1);
            C1021h a2 = m36239a(gVar, aVar, bVar, bVar2);
            if (a2 != null) {
                if (a2.m36216c() > 0) {
                    arrayList.add(a2.m36215d());
                }
                C1020g gVar2 = arrayList3.isEmpty() ? new C1020g() : (C1020g) arrayList3.remove(arrayList3.size() - 1);
                gVar2.f7852a = gVar.f7852a;
                gVar2.f7854c = gVar.f7854c;
                gVar2.f7853b = a2.f7856a;
                gVar2.f7855d = a2.f7857b;
                arrayList2.add(gVar2);
                gVar.f7853b = gVar.f7853b;
                gVar.f7855d = gVar.f7855d;
                gVar.f7852a = a2.f7858c;
                gVar.f7854c = a2.f7859d;
                arrayList2.add(gVar);
            } else {
                arrayList3.add(gVar);
            }
        }
        Collections.sort(arrayList, f7828a);
        return new C1017d(aVar, arrayList, bVar.m36235a(), bVar2.m36235a(), z);
    }

    @Nullable
    /* renamed from: a */
    private static C1021h m36239a(C1020g gVar, AbstractC1014a aVar, C1015b bVar, C1015b bVar2) {
        if (gVar.m36220a() < 1 || gVar.m36219b() < 1) {
            return null;
        }
        int a = ((gVar.m36220a() + gVar.m36219b()) + 1) / 2;
        bVar.m36233a(1, gVar.f7852a);
        bVar2.m36233a(1, gVar.f7853b);
        for (int i = 0; i < a; i++) {
            C1021h a2 = m36238a(gVar, aVar, bVar, bVar2, i);
            if (a2 != null) {
                return a2;
            }
            C1021h b = m36237b(gVar, aVar, bVar, bVar2, i);
            if (b != null) {
                return b;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    private static C1021h m36238a(C1020g gVar, AbstractC1014a aVar, C1015b bVar, C1015b bVar2, int i) {
        int i2;
        int i3;
        boolean z = true;
        if (Math.abs(gVar.m36220a() - gVar.m36219b()) % 2 != 1) {
            z = false;
        }
        int a = gVar.m36220a() - gVar.m36219b();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && bVar.m36234a(i5 + 1) > bVar.m36234a(i5 - 1))) {
                i3 = bVar.m36234a(i5 + 1);
                i2 = i3;
            } else {
                int a2 = bVar.m36234a(i5 - 1);
                i3 = a2 + 1;
                i2 = a2;
            }
            int i6 = (gVar.f7854c + (i3 - gVar.f7852a)) - i5;
            int i7 = (i == 0 || i3 != i2) ? i6 : i6 - 1;
            while (i3 < gVar.f7853b && i6 < gVar.f7855d) {
                if (!aVar.mo12261a(i3, i6)) {
                    break;
                }
                i3++;
                i6++;
            }
            bVar.m36233a(i5, i3);
            if (z) {
                int i8 = a - i5;
                if (i8 >= i4 + 1 && i8 <= i - 1) {
                    if (bVar2.m36234a(i8) <= i3) {
                        C1021h hVar = new C1021h();
                        hVar.f7856a = i2;
                        hVar.f7857b = i7;
                        hVar.f7858c = i3;
                        hVar.f7859d = i6;
                        hVar.f7860e = false;
                        return hVar;
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    private static C1021h m36237b(C1020g gVar, AbstractC1014a aVar, C1015b bVar, C1015b bVar2, int i) {
        int i2;
        int i3;
        boolean z = (gVar.m36220a() - gVar.m36219b()) % 2 == 0;
        int a = gVar.m36220a() - gVar.m36219b();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && bVar2.m36234a(i5 + 1) < bVar2.m36234a(i5 - 1))) {
                i3 = bVar2.m36234a(i5 + 1);
                i2 = i3;
            } else {
                int a2 = bVar2.m36234a(i5 - 1);
                i3 = a2 - 1;
                i2 = a2;
            }
            int i6 = gVar.f7855d - ((gVar.f7853b - i3) - i5);
            int i7 = (i == 0 || i3 != i2) ? i6 : i6 + 1;
            while (i3 > gVar.f7852a && i6 > gVar.f7854c) {
                if (!aVar.mo12261a(i3 - 1, i6 - 1)) {
                    break;
                }
                i3--;
                i6--;
            }
            bVar2.m36233a(i5, i3);
            if (z) {
                int i8 = a - i5;
                if (i8 >= i4 && i8 <= i) {
                    if (bVar.m36234a(i8) >= i3) {
                        C1021h hVar = new C1021h();
                        hVar.f7856a = i3;
                        hVar.f7857b = i6;
                        hVar.f7858c = i2;
                        hVar.f7859d = i7;
                        hVar.f7860e = true;
                        return hVar;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$c */
    /* loaded from: classes.dex */
    public static class C1016c {

        /* renamed from: a */
        public final int f7831a;

        /* renamed from: b */
        public final int f7832b;

        /* renamed from: c */
        public final int f7833c;

        C1016c(int i, int i2, int i3) {
            this.f7831a = i;
            this.f7832b = i2;
            this.f7833c = i3;
        }

        /* renamed from: a */
        int m36231a() {
            return this.f7831a + this.f7833c;
        }

        /* renamed from: b */
        int m36230b() {
            return this.f7832b + this.f7833c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$h */
    /* loaded from: classes.dex */
    public static class C1021h {

        /* renamed from: a */
        public int f7856a;

        /* renamed from: b */
        public int f7857b;

        /* renamed from: c */
        public int f7858c;

        /* renamed from: d */
        public int f7859d;

        /* renamed from: e */
        public boolean f7860e;

        C1021h() {
        }

        /* renamed from: a */
        boolean m36218a() {
            return this.f7859d - this.f7857b != this.f7858c - this.f7856a;
        }

        /* renamed from: b */
        boolean m36217b() {
            return this.f7859d - this.f7857b > this.f7858c - this.f7856a;
        }

        /* renamed from: c */
        int m36216c() {
            return Math.min(this.f7858c - this.f7856a, this.f7859d - this.f7857b);
        }

        @NonNull
        /* renamed from: d */
        C1016c m36215d() {
            if (!m36218a()) {
                int i = this.f7856a;
                return new C1016c(i, this.f7857b, this.f7858c - i);
            } else if (this.f7860e) {
                return new C1016c(this.f7856a, this.f7857b, m36216c());
            } else {
                if (m36217b()) {
                    return new C1016c(this.f7856a, this.f7857b + 1, m36216c());
                }
                return new C1016c(this.f7856a + 1, this.f7857b, m36216c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$g */
    /* loaded from: classes.dex */
    public static class C1020g {

        /* renamed from: a */
        int f7852a;

        /* renamed from: b */
        int f7853b;

        /* renamed from: c */
        int f7854c;

        /* renamed from: d */
        int f7855d;

        public C1020g() {
        }

        public C1020g(int i, int i2, int i3, int i4) {
            this.f7852a = i;
            this.f7853b = i2;
            this.f7854c = i3;
            this.f7855d = i4;
        }

        /* renamed from: a */
        int m36220a() {
            return this.f7853b - this.f7852a;
        }

        /* renamed from: b */
        int m36219b() {
            return this.f7855d - this.f7854c;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$d */
    /* loaded from: classes.dex */
    public static class C1017d {

        /* renamed from: a */
        public static final int f7834a = -1;

        /* renamed from: b */
        private static final int f7835b = 1;

        /* renamed from: c */
        private static final int f7836c = 2;

        /* renamed from: d */
        private static final int f7837d = 4;

        /* renamed from: e */
        private static final int f7838e = 8;

        /* renamed from: f */
        private static final int f7839f = 12;

        /* renamed from: g */
        private static final int f7840g = 4;

        /* renamed from: h */
        private static final int f7841h = 15;

        /* renamed from: i */
        private final List<C1016c> f7842i;

        /* renamed from: j */
        private final int[] f7843j;

        /* renamed from: k */
        private final int[] f7844k;

        /* renamed from: l */
        private final AbstractC1014a f7845l;

        /* renamed from: m */
        private final int f7846m;

        /* renamed from: n */
        private final int f7847n;

        /* renamed from: o */
        private final boolean f7848o;

        C1017d(AbstractC1014a aVar, List<C1016c> list, int[] iArr, int[] iArr2, boolean z) {
            this.f7842i = list;
            this.f7843j = iArr;
            this.f7844k = iArr2;
            Arrays.fill(this.f7843j, 0);
            Arrays.fill(this.f7844k, 0);
            this.f7845l = aVar;
            this.f7846m = aVar.mo12262a();
            this.f7847n = aVar.mo12259b();
            this.f7848o = z;
            m36229a();
            m36224b();
        }

        /* renamed from: a */
        private void m36229a() {
            C1016c cVar = this.f7842i.isEmpty() ? null : this.f7842i.get(0);
            if (!(cVar != null && cVar.f7831a == 0 && cVar.f7832b == 0)) {
                this.f7842i.add(0, new C1016c(0, 0, 0));
            }
            this.f7842i.add(new C1016c(this.f7846m, this.f7847n, 0));
        }

        /* renamed from: b */
        private void m36224b() {
            for (C1016c cVar : this.f7842i) {
                for (int i = 0; i < cVar.f7833c; i++) {
                    int i2 = cVar.f7831a + i;
                    int i3 = cVar.f7832b + i;
                    int i4 = this.f7845l.mo12258b(i2, i3) ? 1 : 2;
                    this.f7843j[i2] = (i3 << 4) | i4;
                    this.f7844k[i3] = (i2 << 4) | i4;
                }
            }
            if (this.f7848o) {
                m36222c();
            }
        }

        /* renamed from: c */
        private void m36222c() {
            int i = 0;
            for (C1016c cVar : this.f7842i) {
                while (i < cVar.f7831a) {
                    if (this.f7843j[i] == 0) {
                        m36221c(i);
                    }
                    i++;
                }
                i = cVar.m36231a();
            }
        }

        /* renamed from: c */
        private void m36221c(int i) {
            int size = this.f7842i.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C1016c cVar = this.f7842i.get(i3);
                while (i2 < cVar.f7832b) {
                    if (this.f7844k[i2] != 0 || !this.f7845l.mo12261a(i, i2)) {
                        i2++;
                    } else {
                        int i4 = this.f7845l.mo12258b(i, i2) ? 8 : 4;
                        this.f7843j[i] = (i2 << 4) | i4;
                        this.f7844k[i2] = (i << 4) | i4;
                        return;
                    }
                }
                i2 = cVar.m36230b();
            }
        }

        /* renamed from: a */
        public int m36228a(@IntRange(from = 0) int i) {
            if (i < 0 || i >= this.f7846m) {
                throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i + ", old list size = " + this.f7846m);
            }
            int i2 = this.f7843j[i];
            if ((i2 & 15) == 0) {
                return -1;
            }
            return i2 >> 4;
        }

        /* renamed from: b */
        public int m36223b(@IntRange(from = 0) int i) {
            if (i < 0 || i >= this.f7847n) {
                throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i + ", new list size = " + this.f7847n);
            }
            int i2 = this.f7844k[i];
            if ((i2 & 15) == 0) {
                return -1;
            }
            return i2 >> 4;
        }

        /* renamed from: a */
        public void m36227a(@NonNull RecyclerView.Adapter adapter) {
            m36226a(new AdapterListUpdateCallback(adapter));
        }

        /* renamed from: a */
        public void m36226a(@NonNull ListUpdateCallback tVar) {
            BatchingListUpdateCallback fVar;
            int i;
            if (tVar instanceof BatchingListUpdateCallback) {
                fVar = (BatchingListUpdateCallback) tVar;
            } else {
                fVar = new BatchingListUpdateCallback(tVar);
            }
            int i2 = this.f7846m;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.f7846m;
            int i4 = this.f7847n;
            for (int size = this.f7842i.size() - 1; size >= 0; size--) {
                C1016c cVar = this.f7842i.get(size);
                int a = cVar.m36231a();
                int b = cVar.m36230b();
                while (true) {
                    if (i3 > a) {
                        i3--;
                        int i5 = this.f7843j[i3];
                        if ((i5 & 12) != 0) {
                            int i6 = i5 >> 4;
                            C1019f a2 = m36225a(arrayDeque, i6, false);
                            if (a2 != null) {
                                int i7 = (i2 - a2.f7850b) - 1;
                                fVar.mo27023c(i3, i7);
                                if ((i5 & 4) != 0) {
                                    fVar.mo27025a(i7, 1, this.f7845l.mo12255c(i3, i6));
                                }
                            } else {
                                arrayDeque.add(new C1019f(i3, (i2 - i3) - 1, true));
                            }
                        } else {
                            fVar.mo27024b(i3, 1);
                            i2--;
                        }
                    }
                }
                while (i4 > b) {
                    i4--;
                    int i8 = this.f7844k[i4];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        C1019f a3 = m36225a(arrayDeque, i9, true);
                        if (a3 == null) {
                            arrayDeque.add(new C1019f(i4, i2 - i3, false));
                        } else {
                            fVar.mo27023c((i2 - a3.f7850b) - 1, i3);
                            if ((i8 & 4) != 0) {
                                fVar.mo27025a(i3, 1, this.f7845l.mo12255c(i9, i4));
                            }
                        }
                    } else {
                        fVar.mo27026a(i3, 1);
                        i2++;
                    }
                }
                int i10 = cVar.f7831a;
                int i11 = cVar.f7832b;
                for (i = 0; i < cVar.f7833c; i++) {
                    if ((this.f7843j[i10] & 15) == 2) {
                        fVar.mo27025a(i10, 1, this.f7845l.mo12255c(i10, i11));
                    }
                    i10++;
                    i11++;
                }
                i3 = cVar.f7831a;
                i4 = cVar.f7832b;
            }
            fVar.m36300a();
        }

        @Nullable
        /* renamed from: a */
        private static C1019f m36225a(Collection<C1019f> collection, int i, boolean z) {
            C1019f fVar;
            Iterator<C1019f> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = it.next();
                if (fVar.f7849a == i && fVar.f7851c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                C1019f next = it.next();
                if (z) {
                    next.f7850b--;
                } else {
                    next.f7850b++;
                }
            }
            return fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$f */
    /* loaded from: classes.dex */
    public static class C1019f {

        /* renamed from: a */
        int f7849a;

        /* renamed from: b */
        int f7850b;

        /* renamed from: c */
        boolean f7851c;

        C1019f(int i, int i2, boolean z) {
            this.f7849a = i;
            this.f7850b = i2;
            this.f7851c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.i$b */
    /* loaded from: classes.dex */
    public static class C1015b {

        /* renamed from: a */
        private final int[] f7829a;

        /* renamed from: b */
        private final int f7830b;

        C1015b(int i) {
            this.f7829a = new int[i];
            this.f7830b = this.f7829a.length / 2;
        }

        /* renamed from: a */
        int m36234a(int i) {
            return this.f7829a[i + this.f7830b];
        }

        /* renamed from: a */
        int[] m36235a() {
            return this.f7829a;
        }

        /* renamed from: a */
        void m36233a(int i, int i2) {
            this.f7829a[i + this.f7830b] = i2;
        }

        /* renamed from: b */
        public void m36232b(int i) {
            Arrays.fill(this.f7829a, i);
        }
    }
}
