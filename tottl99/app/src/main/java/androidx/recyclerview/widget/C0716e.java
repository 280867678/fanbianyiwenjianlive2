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
public class C0716e {

    /* renamed from: a */
    private static final Comparator<C0720d> f3740a = new C0717a();

    /* renamed from: androidx.recyclerview.widget.e$a */
    /* loaded from: classes.dex */
    class C0717a implements Comparator<C0720d> {
        C0717a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0720d c0720d, C0720d c0720d2) {
            return c0720d.f3743a - c0720d2.f3743a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0718b {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        public abstract Object getChangePayload(int i, int i2);

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* renamed from: androidx.recyclerview.widget.e$c */
    /* loaded from: classes.dex */
    public static class C0719c {

        /* renamed from: a */
        private final int[] f3741a;

        /* renamed from: b */
        private final int f3742b;

        C0719c(int i) {
            int[] iArr = new int[i];
            this.f3741a = iArr;
            this.f3742b = iArr.length / 2;
        }

        /* renamed from: a */
        int[] mo4444a() {
            return this.f3741a;
        }

        /* renamed from: b */
        int mo4445b(int i) {
            return this.f3741a[i + this.f3742b];
        }

        /* renamed from: c */
        void mo4446c(int i, int i2) {
            this.f3741a[i + this.f3742b] = i2;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$d */
    /* loaded from: classes.dex */
    public static class C0720d {

        /* renamed from: a */
        public final int f3743a;

        /* renamed from: b */
        public final int f3744b;

        /* renamed from: c */
        public final int f3745c;

        C0720d(int i, int i2, int i3) {
            this.f3743a = i;
            this.f3744b = i2;
            this.f3745c = i3;
        }

        /* renamed from: a */
        int mo4447a() {
            return this.f3743a + this.f3745c;
        }

        /* renamed from: b */
        int mo4448b() {
            return this.f3744b + this.f3745c;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$e */
    /* loaded from: classes.dex */
    public static class C0721e {

        /* renamed from: a */
        private final List<C0720d> f3746a;

        /* renamed from: b */
        private final int[] f3747b;

        /* renamed from: c */
        private final int[] f3748c;

        /* renamed from: d */
        private final AbstractC0718b f3749d;

        /* renamed from: e */
        private final int f3750e;

        /* renamed from: f */
        private final int f3751f;

        /* renamed from: g */
        private final boolean f3752g;

        C0721e(AbstractC0718b abstractC0718b, List<C0720d> list, int[] iArr, int[] iArr2, boolean z) {
            this.f3746a = list;
            this.f3747b = iArr;
            this.f3748c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f3749d = abstractC0718b;
            this.f3750e = abstractC0718b.getOldListSize();
            this.f3751f = abstractC0718b.getNewListSize();
            this.f3752g = z;
            m4223a();
            m4225d();
        }

        /* renamed from: a */
        private void m4223a() {
            C0720d c0720d = this.f3746a.isEmpty() ? null : this.f3746a.get(0);
            if (c0720d == null || c0720d.f3743a != 0 || c0720d.f3744b != 0) {
                this.f3746a.add(0, new C0720d(0, 0, 0));
            }
            this.f3746a.add(new C0720d(this.f3750e, this.f3751f, 0));
        }

        /* renamed from: c */
        private void m4224c(int i) {
            int size = this.f3746a.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0720d c0720d = this.f3746a.get(i3);
                while (i2 < c0720d.f3744b) {
                    if (this.f3748c[i2] == 0 && this.f3749d.areItemsTheSame(i, i2)) {
                        int i4 = this.f3749d.areContentsTheSame(i, i2) ? 8 : 4;
                        this.f3747b[i] = (i2 << 4) | i4;
                        this.f3748c[i2] = (i << 4) | i4;
                        return;
                    }
                    i2++;
                }
                i2 = c0720d.mo4448b();
            }
        }

        /* renamed from: d */
        private void m4225d() {
            for (C0720d c0720d : this.f3746a) {
                for (int i = 0; i < c0720d.f3745c; i++) {
                    int i2 = c0720d.f3743a + i;
                    int i3 = c0720d.f3744b + i;
                    int i4 = this.f3749d.areContentsTheSame(i2, i3) ? 1 : 2;
                    this.f3747b[i2] = (i3 << 4) | i4;
                    this.f3748c[i3] = (i2 << 4) | i4;
                }
            }
            if (this.f3752g) {
                m4226e();
            }
        }

        /* renamed from: e */
        private void m4226e() {
            int i = 0;
            for (C0720d c0720d : this.f3746a) {
                while (i < c0720d.f3743a) {
                    if (this.f3747b[i] == 0) {
                        m4224c(i);
                    }
                    i++;
                }
                i = c0720d.mo4447a();
            }
        }

        /* renamed from: f */
        private static C0722f m4227f(Collection<C0722f> collection, int i, boolean z) {
            C0722f c0722f;
            Iterator<C0722f> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c0722f = null;
                    break;
                }
                c0722f = it.next();
                if (c0722f.f3753a == i && c0722f.f3755c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                C0722f next = it.next();
                int i2 = next.f3754b;
                next.f3754b = z ? i2 - 1 : i2 + 1;
            }
            return c0722f;
        }

        /* renamed from: b */
        public void mo4449b(AbstractC0744m abstractC0744m) {
            int i;
            C0701b c0701b = abstractC0744m instanceof C0701b ? (C0701b) abstractC0744m : new C0701b(abstractC0744m);
            int i2 = this.f3750e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.f3750e;
            int i4 = this.f3751f;
            for (int size = this.f3746a.size() - 1; size >= 0; size--) {
                C0720d c0720d = this.f3746a.get(size);
                int mo4447a = c0720d.mo4447a();
                int mo4448b = c0720d.mo4448b();
                while (true) {
                    if (i3 > mo4447a) {
                        i3--;
                        int i5 = this.f3747b[i3];
                        if ((i5 & 12) != 0) {
                            int i6 = i5 >> 4;
                            C0722f m4227f = m4227f(arrayDeque, i6, false);
                            if (m4227f != null) {
                                int i7 = (i2 - m4227f.f3754b) - 1;
                                c0701b.onMoved(i3, i7);
                                if ((i5 & 4) != 0) {
                                    c0701b.onChanged(i7, 1, this.f3749d.getChangePayload(i3, i6));
                                }
                            } else {
                                arrayDeque.add(new C0722f(i3, (i2 - i3) - 1, true));
                            }
                        } else {
                            c0701b.onRemoved(i3, 1);
                            i2--;
                        }
                    }
                }
                while (i4 > mo4448b) {
                    i4--;
                    int i8 = this.f3748c[i4];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        C0722f m4227f2 = m4227f(arrayDeque, i9, true);
                        if (m4227f2 == null) {
                            arrayDeque.add(new C0722f(i4, i2 - i3, false));
                        } else {
                            c0701b.onMoved((i2 - m4227f2.f3754b) - 1, i3);
                            if ((i8 & 4) != 0) {
                                c0701b.onChanged(i3, 1, this.f3749d.getChangePayload(i9, i4));
                            }
                        }
                    } else {
                        c0701b.onInserted(i3, 1);
                        i2++;
                    }
                }
                int i10 = c0720d.f3743a;
                int i11 = c0720d.f3744b;
                for (i = 0; i < c0720d.f3745c; i++) {
                    if ((this.f3747b[i10] & 15) == 2) {
                        c0701b.onChanged(i10, 1, this.f3749d.getChangePayload(i10, i11));
                    }
                    i10++;
                    i11++;
                }
                i3 = c0720d.f3743a;
                i4 = c0720d.f3744b;
            }
            c0701b.mo4381a();
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$f */
    /* loaded from: classes.dex */
    public static class C0722f {

        /* renamed from: a */
        int f3753a;

        /* renamed from: b */
        int f3754b;

        /* renamed from: c */
        boolean f3755c;

        C0722f(int i, int i2, boolean z) {
            this.f3753a = i;
            this.f3754b = i2;
            this.f3755c = z;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$g */
    /* loaded from: classes.dex */
    public static class C0723g {

        /* renamed from: a */
        int f3756a;

        /* renamed from: b */
        int f3757b;

        /* renamed from: c */
        int f3758c;

        /* renamed from: d */
        int f3759d;

        public C0723g() {
        }

        public C0723g(int i, int i2, int i3, int i4) {
            this.f3756a = i;
            this.f3757b = i2;
            this.f3758c = i3;
            this.f3759d = i4;
        }

        /* renamed from: a */
        int mo4450a() {
            return this.f3759d - this.f3758c;
        }

        /* renamed from: b */
        int mo4451b() {
            return this.f3757b - this.f3756a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$h */
    /* loaded from: classes.dex */
    public static class C0724h {

        /* renamed from: a */
        public int f3760a;

        /* renamed from: b */
        public int f3761b;

        /* renamed from: c */
        public int f3762c;

        /* renamed from: d */
        public int f3763d;

        /* renamed from: e */
        public boolean f3764e;

        C0724h() {
        }

        /* renamed from: a */
        int mo4452a() {
            return Math.min(this.f3762c - this.f3760a, this.f3763d - this.f3761b);
        }

        /* renamed from: b */
        boolean mo4453b() {
            return this.f3763d - this.f3761b != this.f3762c - this.f3760a;
        }

        /* renamed from: c */
        boolean mo4454c() {
            return this.f3763d - this.f3761b > this.f3762c - this.f3760a;
        }

        /* renamed from: d */
        C0720d mo4455d() {
            if (mo4453b()) {
                return this.f3764e ? new C0720d(this.f3760a, this.f3761b, mo4452a()) : mo4454c() ? new C0720d(this.f3760a, this.f3761b + 1, mo4452a()) : new C0720d(this.f3760a + 1, this.f3761b, mo4452a());
            }
            int i = this.f3760a;
            return new C0720d(i, this.f3761b, this.f3762c - i);
        }
    }

    /* renamed from: a */
    private static C0724h m4213a(C0723g c0723g, AbstractC0718b abstractC0718b, C0719c c0719c, C0719c c0719c2, int i) {
        int mo4445b;
        int i2;
        int i3;
        boolean z = (c0723g.mo4451b() - c0723g.mo4450a()) % 2 == 0;
        int mo4451b = c0723g.mo4451b() - c0723g.mo4450a();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && c0719c2.mo4445b(i5 + 1) < c0719c2.mo4445b(i5 - 1))) {
                mo4445b = c0719c2.mo4445b(i5 + 1);
                i2 = mo4445b;
            } else {
                mo4445b = c0719c2.mo4445b(i5 - 1);
                i2 = mo4445b - 1;
            }
            int i6 = c0723g.f3759d - ((c0723g.f3757b - i2) - i5);
            int i7 = (i == 0 || i2 != mo4445b) ? i6 : i6 + 1;
            while (i2 > c0723g.f3756a && i6 > c0723g.f3758c && abstractC0718b.areItemsTheSame(i2 - 1, i6 - 1)) {
                i2--;
                i6--;
            }
            c0719c2.mo4446c(i5, i2);
            if (z && (i3 = mo4451b - i5) >= i4 && i3 <= i && c0719c.mo4445b(i3) >= i2) {
                C0724h c0724h = new C0724h();
                c0724h.f3760a = i2;
                c0724h.f3761b = i6;
                c0724h.f3762c = mo4445b;
                c0724h.f3763d = i7;
                c0724h.f3764e = true;
                return c0724h;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static C0721e m4214b(AbstractC0718b abstractC0718b, boolean z) {
        int oldListSize = abstractC0718b.getOldListSize();
        int newListSize = abstractC0718b.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0723g(0, oldListSize, 0, newListSize));
        int i = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        C0719c c0719c = new C0719c(i);
        C0719c c0719c2 = new C0719c(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0723g c0723g = (C0723g) arrayList2.remove(arrayList2.size() - 1);
            C0724h m4216d = m4216d(c0723g, abstractC0718b, c0719c, c0719c2);
            if (m4216d != null) {
                if (m4216d.mo4452a() > 0) {
                    arrayList.add(m4216d.mo4455d());
                }
                C0723g c0723g2 = arrayList3.isEmpty() ? new C0723g() : (C0723g) arrayList3.remove(arrayList3.size() - 1);
                c0723g2.f3756a = c0723g.f3756a;
                c0723g2.f3758c = c0723g.f3758c;
                c0723g2.f3757b = m4216d.f3760a;
                c0723g2.f3759d = m4216d.f3761b;
                arrayList2.add(c0723g2);
                c0723g.f3757b = c0723g.f3757b;
                c0723g.f3759d = c0723g.f3759d;
                c0723g.f3756a = m4216d.f3762c;
                c0723g.f3758c = m4216d.f3763d;
                arrayList2.add(c0723g);
            } else {
                arrayList3.add(c0723g);
            }
        }
        Collections.sort(arrayList, f3740a);
        return new C0721e(abstractC0718b, arrayList, c0719c.mo4444a(), c0719c2.mo4444a(), z);
    }

    /* renamed from: c */
    private static C0724h m4215c(C0723g c0723g, AbstractC0718b abstractC0718b, C0719c c0719c, C0719c c0719c2, int i) {
        int mo4445b;
        int i2;
        int i3;
        boolean z = true;
        if (Math.abs(c0723g.mo4451b() - c0723g.mo4450a()) % 2 != 1) {
            z = false;
        }
        int mo4451b = c0723g.mo4451b() - c0723g.mo4450a();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && c0719c.mo4445b(i5 + 1) > c0719c.mo4445b(i5 - 1))) {
                mo4445b = c0719c.mo4445b(i5 + 1);
                i2 = mo4445b;
            } else {
                mo4445b = c0719c.mo4445b(i5 - 1);
                i2 = mo4445b + 1;
            }
            int i6 = (c0723g.f3758c + (i2 - c0723g.f3756a)) - i5;
            int i7 = (i == 0 || i2 != mo4445b) ? i6 : i6 - 1;
            while (i2 < c0723g.f3757b && i6 < c0723g.f3759d && abstractC0718b.areItemsTheSame(i2, i6)) {
                i2++;
                i6++;
            }
            c0719c.mo4446c(i5, i2);
            if (z && (i3 = mo4451b - i5) >= i4 + 1 && i3 <= i - 1 && c0719c2.mo4445b(i3) <= i2) {
                C0724h c0724h = new C0724h();
                c0724h.f3760a = mo4445b;
                c0724h.f3761b = i7;
                c0724h.f3762c = i2;
                c0724h.f3763d = i6;
                c0724h.f3764e = false;
                return c0724h;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static C0724h m4216d(C0723g c0723g, AbstractC0718b abstractC0718b, C0719c c0719c, C0719c c0719c2) {
        if (c0723g.mo4451b() >= 1 && c0723g.mo4450a() >= 1) {
            int mo4451b = ((c0723g.mo4451b() + c0723g.mo4450a()) + 1) / 2;
            c0719c.mo4446c(1, c0723g.f3756a);
            c0719c2.mo4446c(1, c0723g.f3757b);
            for (int i = 0; i < mo4451b; i++) {
                C0724h m4215c = m4215c(c0723g, abstractC0718b, c0719c, c0719c2, i);
                if (m4215c != null) {
                    return m4215c;
                }
                C0724h m4213a = m4213a(c0723g, abstractC0718b, c0719c, c0719c2, i);
                if (m4213a != null) {
                    return m4213a;
                }
            }
        }
        return null;
    }
}
