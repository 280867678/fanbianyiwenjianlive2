package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: classes.dex */
public class C0733e {

    /* renamed from: a */
    private static final Comparator<C0737d> f3743a = new C0734a();

    /* renamed from: androidx.recyclerview.widget.e$a */
    /* loaded from: classes.dex */
    class C0734a implements Comparator<C0737d> {
        C0734a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0737d c0737d, C0737d c0737d2) {
            return c0737d.f3746a - c0737d2.f3746a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0735b {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        public abstract Object getChangePayload(int i, int i2);

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* renamed from: androidx.recyclerview.widget.e$c */
    /* loaded from: classes.dex */
    public static class C0736c {

        /* renamed from: a */
        private final int[] f3744a;

        /* renamed from: b */
        private final int f3745b;

        C0736c(int i) {
            int[] iArr = new int[i];
            this.f3744a = iArr;
            this.f3745b = iArr.length / 2;
        }

        /* renamed from: a */
        int[] m24271a() {
            return this.f3744a;
        }

        /* renamed from: b */
        int m24270b(int i) {
            return this.f3744a[i + this.f3745b];
        }

        /* renamed from: c */
        void m24269c(int i, int i2) {
            this.f3744a[i + this.f3745b] = i2;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$d */
    /* loaded from: classes.dex */
    public static class C0737d {

        /* renamed from: a */
        public final int f3746a;

        /* renamed from: b */
        public final int f3747b;

        /* renamed from: c */
        public final int f3748c;

        C0737d(int i, int i2, int i3) {
            this.f3746a = i;
            this.f3747b = i2;
            this.f3748c = i3;
        }

        /* renamed from: a */
        int m24268a() {
            return this.f3746a + this.f3748c;
        }

        /* renamed from: b */
        int m24267b() {
            return this.f3747b + this.f3748c;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$e */
    /* loaded from: classes.dex */
    public static class C0738e {

        /* renamed from: a */
        private final List<C0737d> f3749a;

        /* renamed from: b */
        private final int[] f3750b;

        /* renamed from: c */
        private final int[] f3751c;

        /* renamed from: d */
        private final AbstractC0735b f3752d;

        /* renamed from: e */
        private final int f3753e;

        /* renamed from: f */
        private final int f3754f;

        /* renamed from: g */
        private final boolean f3755g;

        C0738e(AbstractC0735b abstractC0735b, List<C0737d> list, int[] iArr, int[] iArr2, boolean z) {
            this.f3749a = list;
            this.f3750b = iArr;
            this.f3751c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f3752d = abstractC0735b;
            this.f3753e = abstractC0735b.getOldListSize();
            this.f3754f = abstractC0735b.getNewListSize();
            this.f3755g = z;
            m24266a();
            m24263d();
        }

        /* renamed from: a */
        private void m24266a() {
            C0737d c0737d = this.f3749a.isEmpty() ? null : this.f3749a.get(0);
            if (c0737d == null || c0737d.f3746a != 0 || c0737d.f3747b != 0) {
                this.f3749a.add(0, new C0737d(0, 0, 0));
            }
            this.f3749a.add(new C0737d(this.f3753e, this.f3754f, 0));
        }

        /* renamed from: c */
        private void m24264c(int i) {
            int size = this.f3749a.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0737d c0737d = this.f3749a.get(i3);
                while (i2 < c0737d.f3747b) {
                    if (this.f3751c[i2] == 0 && this.f3752d.areItemsTheSame(i, i2)) {
                        int i4 = this.f3752d.areContentsTheSame(i, i2) ? 8 : 4;
                        this.f3750b[i] = (i2 << 4) | i4;
                        this.f3751c[i2] = (i << 4) | i4;
                        return;
                    }
                    i2++;
                }
                i2 = c0737d.m24267b();
            }
        }

        /* renamed from: d */
        private void m24263d() {
            for (C0737d c0737d : this.f3749a) {
                for (int i = 0; i < c0737d.f3748c; i++) {
                    int i2 = c0737d.f3746a + i;
                    int i3 = c0737d.f3747b + i;
                    int i4 = this.f3752d.areContentsTheSame(i2, i3) ? 1 : 2;
                    this.f3750b[i2] = (i3 << 4) | i4;
                    this.f3751c[i3] = (i2 << 4) | i4;
                }
            }
            if (this.f3755g) {
                m24262e();
            }
        }

        /* renamed from: e */
        private void m24262e() {
            int i = 0;
            for (C0737d c0737d : this.f3749a) {
                while (i < c0737d.f3746a) {
                    if (this.f3750b[i] == 0) {
                        m24264c(i);
                    }
                    i++;
                }
                i = c0737d.m24268a();
            }
        }

        /* renamed from: f */
        private static C0739f m24261f(Collection<C0739f> collection, int i, boolean z) {
            C0739f c0739f;
            Iterator<C0739f> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c0739f = null;
                    break;
                }
                c0739f = it.next();
                if (c0739f.f3756a == i && c0739f.f3758c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                C0739f next = it.next();
                int i2 = next.f3757b;
                next.f3757b = z ? i2 - 1 : i2 + 1;
            }
            return c0739f;
        }

        /* renamed from: b */
        public void m24265b(AbstractC0768m abstractC0768m) {
            int i;
            C0718b c0718b = abstractC0768m instanceof C0718b ? (C0718b) abstractC0768m : new C0718b(abstractC0768m);
            int i2 = this.f3753e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.f3753e;
            int i4 = this.f3754f;
            for (int size = this.f3749a.size() - 1; size >= 0; size--) {
                C0737d c0737d = this.f3749a.get(size);
                int m24268a = c0737d.m24268a();
                int m24267b = c0737d.m24267b();
                while (true) {
                    if (i3 > m24268a) {
                        i3--;
                        int i5 = this.f3750b[i3];
                        if ((i5 & 12) != 0) {
                            int i6 = i5 >> 4;
                            C0739f m24261f = m24261f(arrayDeque, i6, false);
                            if (m24261f != null) {
                                int i7 = (i2 - m24261f.f3757b) - 1;
                                c0718b.onMoved(i3, i7);
                                if ((i5 & 4) != 0) {
                                    c0718b.onChanged(i7, 1, this.f3752d.getChangePayload(i3, i6));
                                }
                            } else {
                                arrayDeque.add(new C0739f(i3, (i2 - i3) - 1, true));
                            }
                        } else {
                            c0718b.onRemoved(i3, 1);
                            i2--;
                        }
                    }
                }
                while (i4 > m24267b) {
                    i4--;
                    int i8 = this.f3751c[i4];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        C0739f m24261f2 = m24261f(arrayDeque, i9, true);
                        if (m24261f2 == null) {
                            arrayDeque.add(new C0739f(i4, i2 - i3, false));
                        } else {
                            c0718b.onMoved((i2 - m24261f2.f3757b) - 1, i3);
                            if ((i8 & 4) != 0) {
                                c0718b.onChanged(i3, 1, this.f3752d.getChangePayload(i9, i4));
                            }
                        }
                    } else {
                        c0718b.onInserted(i3, 1);
                        i2++;
                    }
                }
                int i10 = c0737d.f3746a;
                int i11 = c0737d.f3747b;
                for (i = 0; i < c0737d.f3748c; i++) {
                    if ((this.f3750b[i10] & 15) == 2) {
                        c0718b.onChanged(i10, 1, this.f3752d.getChangePayload(i10, i11));
                    }
                    i10++;
                    i11++;
                }
                i3 = c0737d.f3746a;
                i4 = c0737d.f3747b;
            }
            c0718b.m24331a();
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$f */
    /* loaded from: classes.dex */
    public static class C0739f {

        /* renamed from: a */
        int f3756a;

        /* renamed from: b */
        int f3757b;

        /* renamed from: c */
        boolean f3758c;

        C0739f(int i, int i2, boolean z) {
            this.f3756a = i;
            this.f3757b = i2;
            this.f3758c = z;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$g */
    /* loaded from: classes.dex */
    public static class C0740g {

        /* renamed from: a */
        int f3759a;

        /* renamed from: b */
        int f3760b;

        /* renamed from: c */
        int f3761c;

        /* renamed from: d */
        int f3762d;

        public C0740g() {
        }

        public C0740g(int i, int i2, int i3, int i4) {
            this.f3759a = i;
            this.f3760b = i2;
            this.f3761c = i3;
            this.f3762d = i4;
        }

        /* renamed from: a */
        int m24260a() {
            return this.f3762d - this.f3761c;
        }

        /* renamed from: b */
        int m24259b() {
            return this.f3760b - this.f3759a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$h */
    /* loaded from: classes.dex */
    public static class C0741h {

        /* renamed from: a */
        public int f3763a;

        /* renamed from: b */
        public int f3764b;

        /* renamed from: c */
        public int f3765c;

        /* renamed from: d */
        public int f3766d;

        /* renamed from: e */
        public boolean f3767e;

        C0741h() {
        }

        /* renamed from: a */
        int m24258a() {
            return Math.min(this.f3765c - this.f3763a, this.f3766d - this.f3764b);
        }

        /* renamed from: b */
        boolean m24257b() {
            return this.f3766d - this.f3764b != this.f3765c - this.f3763a;
        }

        /* renamed from: c */
        boolean m24256c() {
            return this.f3766d - this.f3764b > this.f3765c - this.f3763a;
        }

        /* renamed from: d */
        C0737d m24255d() {
            if (m24257b()) {
                return this.f3767e ? new C0737d(this.f3763a, this.f3764b, m24258a()) : m24256c() ? new C0737d(this.f3763a, this.f3764b + 1, m24258a()) : new C0737d(this.f3763a + 1, this.f3764b, m24258a());
            }
            int i = this.f3763a;
            return new C0737d(i, this.f3764b, this.f3765c - i);
        }
    }

    /* renamed from: a */
    private static C0741h m24276a(C0740g c0740g, AbstractC0735b abstractC0735b, C0736c c0736c, C0736c c0736c2, int i) {
        int m24270b;
        int i2;
        int i3;
        boolean z = (c0740g.m24259b() - c0740g.m24260a()) % 2 == 0;
        int m24259b = c0740g.m24259b() - c0740g.m24260a();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && c0736c2.m24270b(i5 + 1) < c0736c2.m24270b(i5 - 1))) {
                m24270b = c0736c2.m24270b(i5 + 1);
                i2 = m24270b;
            } else {
                m24270b = c0736c2.m24270b(i5 - 1);
                i2 = m24270b - 1;
            }
            int i6 = c0740g.f3762d - ((c0740g.f3760b - i2) - i5);
            int i7 = (i == 0 || i2 != m24270b) ? i6 : i6 + 1;
            while (i2 > c0740g.f3759a && i6 > c0740g.f3761c && abstractC0735b.areItemsTheSame(i2 - 1, i6 - 1)) {
                i2--;
                i6--;
            }
            c0736c2.m24269c(i5, i2);
            if (z && (i3 = m24259b - i5) >= i4 && i3 <= i && c0736c.m24270b(i3) >= i2) {
                C0741h c0741h = new C0741h();
                c0741h.f3763a = i2;
                c0741h.f3764b = i6;
                c0741h.f3765c = m24270b;
                c0741h.f3766d = i7;
                c0741h.f3767e = true;
                return c0741h;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static C0738e m24275b(AbstractC0735b abstractC0735b, boolean z) {
        int oldListSize = abstractC0735b.getOldListSize();
        int newListSize = abstractC0735b.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0740g(0, oldListSize, 0, newListSize));
        int i = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        C0736c c0736c = new C0736c(i);
        C0736c c0736c2 = new C0736c(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0740g c0740g = (C0740g) arrayList2.remove(arrayList2.size() - 1);
            C0741h m24273d = m24273d(c0740g, abstractC0735b, c0736c, c0736c2);
            if (m24273d != null) {
                if (m24273d.m24258a() > 0) {
                    arrayList.add(m24273d.m24255d());
                }
                C0740g c0740g2 = arrayList3.isEmpty() ? new C0740g() : (C0740g) arrayList3.remove(arrayList3.size() - 1);
                c0740g2.f3759a = c0740g.f3759a;
                c0740g2.f3761c = c0740g.f3761c;
                c0740g2.f3760b = m24273d.f3763a;
                c0740g2.f3762d = m24273d.f3764b;
                arrayList2.add(c0740g2);
                c0740g.f3760b = c0740g.f3760b;
                c0740g.f3762d = c0740g.f3762d;
                c0740g.f3759a = m24273d.f3765c;
                c0740g.f3761c = m24273d.f3766d;
                arrayList2.add(c0740g);
            } else {
                arrayList3.add(c0740g);
            }
        }
        Collections.sort(arrayList, f3743a);
        return new C0738e(abstractC0735b, arrayList, c0736c.m24271a(), c0736c2.m24271a(), z);
    }

    /* renamed from: c */
    private static C0741h m24274c(C0740g c0740g, AbstractC0735b abstractC0735b, C0736c c0736c, C0736c c0736c2, int i) {
        int m24270b;
        int i2;
        int i3;
        boolean z = true;
        if (Math.abs(c0740g.m24259b() - c0740g.m24260a()) % 2 != 1) {
            z = false;
        }
        int m24259b = c0740g.m24259b() - c0740g.m24260a();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && c0736c.m24270b(i5 + 1) > c0736c.m24270b(i5 - 1))) {
                m24270b = c0736c.m24270b(i5 + 1);
                i2 = m24270b;
            } else {
                m24270b = c0736c.m24270b(i5 - 1);
                i2 = m24270b + 1;
            }
            int i6 = (c0740g.f3761c + (i2 - c0740g.f3759a)) - i5;
            int i7 = (i == 0 || i2 != m24270b) ? i6 : i6 - 1;
            while (i2 < c0740g.f3760b && i6 < c0740g.f3762d && abstractC0735b.areItemsTheSame(i2, i6)) {
                i2++;
                i6++;
            }
            c0736c.m24269c(i5, i2);
            if (z && (i3 = m24259b - i5) >= i4 + 1 && i3 <= i - 1 && c0736c2.m24270b(i3) <= i2) {
                C0741h c0741h = new C0741h();
                c0741h.f3763a = m24270b;
                c0741h.f3764b = i7;
                c0741h.f3765c = i2;
                c0741h.f3766d = i6;
                c0741h.f3767e = false;
                return c0741h;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static C0741h m24273d(C0740g c0740g, AbstractC0735b abstractC0735b, C0736c c0736c, C0736c c0736c2) {
        if (c0740g.m24259b() >= 1 && c0740g.m24260a() >= 1) {
            int m24259b = ((c0740g.m24259b() + c0740g.m24260a()) + 1) / 2;
            c0736c.m24269c(1, c0740g.f3759a);
            c0736c2.m24269c(1, c0740g.f3760b);
            for (int i = 0; i < m24259b; i++) {
                C0741h m24274c = m24274c(c0740g, abstractC0735b, c0736c, c0736c2, i);
                if (m24274c != null) {
                    return m24274c;
                }
                C0741h m24276a = m24276a(c0740g, abstractC0735b, c0736c, c0736c2, i);
                if (m24276a != null) {
                    return m24276a;
                }
            }
        }
        return null;
    }
}
