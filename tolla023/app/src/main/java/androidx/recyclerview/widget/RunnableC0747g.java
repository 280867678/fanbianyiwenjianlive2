package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p006b.p028g.p034h.C1050d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes.dex */
public final class RunnableC0747g implements Runnable {

    /* renamed from: a */
    static final ThreadLocal<RunnableC0747g> f3804a = new ThreadLocal<>();

    /* renamed from: b */
    static Comparator<C0750c> f3805b = new C0748a();

    /* renamed from: d */
    long f3807d;

    /* renamed from: e */
    long f3808e;

    /* renamed from: c */
    ArrayList<RecyclerView> f3806c = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C0750c> f3809f = new ArrayList<>();

    /* renamed from: androidx.recyclerview.widget.g$a */
    /* loaded from: classes.dex */
    class C0748a implements Comparator<C0750c> {
        C0748a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0750c c0750c, C0750c c0750c2) {
            RecyclerView recyclerView = c0750c.f3817d;
            if ((recyclerView == null) != (c0750c2.f3817d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = c0750c.f3814a;
            if (z != c0750c2.f3814a) {
                return z ? -1 : 1;
            }
            int i = c0750c2.f3815b - c0750c.f3815b;
            if (i != 0) {
                return i;
            }
            int i2 = c0750c.f3816c - c0750c2.f3816c;
            if (i2 == 0) {
                return 0;
            }
            return i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"VisibleForTests"})
    /* renamed from: androidx.recyclerview.widget.g$b */
    /* loaded from: classes.dex */
    public static class C0749b implements RecyclerView.LayoutManager.AbstractC0667c {

        /* renamed from: a */
        int f3810a;

        /* renamed from: b */
        int f3811b;

        /* renamed from: c */
        int[] f3812c;

        /* renamed from: d */
        int f3813d;

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.AbstractC0667c
        /* renamed from: a */
        public void mo24223a(int i, int i2) {
            if (i >= 0) {
                if (i2 < 0) {
                    throw new IllegalArgumentException("Pixel distance must be non-negative");
                }
                int i3 = this.f3813d * 2;
                int[] iArr = this.f3812c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f3812c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i3 >= iArr.length) {
                    int[] iArr3 = new int[i3 * 2];
                    this.f3812c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f3812c;
                iArr4[i3] = i;
                iArr4[i3 + 1] = i2;
                this.f3813d++;
                return;
            }
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m24222b() {
            int[] iArr = this.f3812c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3813d = 0;
        }

        /* renamed from: c */
        void m24221c(RecyclerView recyclerView, boolean z) {
            this.f3813d = 0;
            int[] iArr = this.f3812c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f3505v;
            if (recyclerView.f3503u == null || layoutManager == null || !layoutManager.m24707B0()) {
                return;
            }
            if (z) {
                if (!recyclerView.f3487m.m24351p()) {
                    layoutManager.mo24710A(recyclerView.f3503u.getItemCount(), this);
                }
            } else if (!recyclerView.m24742p0()) {
                layoutManager.mo5315z(this.f3810a, this.f3811b, recyclerView.f3502t0, this);
            }
            int i = this.f3813d;
            if (i <= layoutManager.f3527m) {
                return;
            }
            layoutManager.f3527m = i;
            layoutManager.f3528n = z;
            recyclerView.f3483k.m24542K();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public boolean m24220d(int i) {
            if (this.f3812c != null) {
                int i2 = this.f3813d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f3812c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: e */
        void m24219e(int i, int i2) {
            this.f3810a = i;
            this.f3811b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.g$c */
    /* loaded from: classes.dex */
    public static class C0750c {

        /* renamed from: a */
        public boolean f3814a;

        /* renamed from: b */
        public int f3815b;

        /* renamed from: c */
        public int f3816c;

        /* renamed from: d */
        public RecyclerView f3817d;

        /* renamed from: e */
        public int f3818e;

        C0750c() {
        }

        /* renamed from: a */
        public void m24218a() {
            this.f3814a = false;
            this.f3815b = 0;
            this.f3816c = 0;
            this.f3817d = null;
            this.f3818e = 0;
        }
    }

    /* renamed from: b */
    private void m24233b() {
        C0750c c0750c;
        int size = this.f3806c.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3806c.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f3500s0.m24221c(recyclerView, false);
                i += recyclerView.f3500s0.f3813d;
            }
        }
        this.f3809f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f3806c.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0749b c0749b = recyclerView2.f3500s0;
                int abs = Math.abs(c0749b.f3810a) + Math.abs(c0749b.f3811b);
                for (int i5 = 0; i5 < c0749b.f3813d * 2; i5 += 2) {
                    if (i3 >= this.f3809f.size()) {
                        c0750c = new C0750c();
                        this.f3809f.add(c0750c);
                    } else {
                        c0750c = this.f3809f.get(i3);
                    }
                    int[] iArr = c0749b.f3812c;
                    int i6 = iArr[i5 + 1];
                    c0750c.f3814a = i6 <= abs;
                    c0750c.f3815b = abs;
                    c0750c.f3816c = i6;
                    c0750c.f3817d = recyclerView2;
                    c0750c.f3818e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f3809f, f3805b);
    }

    /* renamed from: c */
    private void m24232c(C0750c c0750c, long j) {
        RecyclerView.AbstractC0675d0 m24226i = m24226i(c0750c.f3817d, c0750c.f3818e, c0750c.f3814a ? Long.MAX_VALUE : j);
        if (m24226i == null || m24226i.mNestedRecyclerView == null || !m24226i.isBound() || m24226i.isInvalid()) {
            return;
        }
        m24227h(m24226i.mNestedRecyclerView.get(), j);
    }

    /* renamed from: d */
    private void m24231d(long j) {
        for (int i = 0; i < this.f3809f.size(); i++) {
            C0750c c0750c = this.f3809f.get(i);
            if (c0750c.f3817d == null) {
                return;
            }
            m24232c(c0750c, j);
            c0750c.m24218a();
        }
    }

    /* renamed from: e */
    static boolean m24230e(RecyclerView recyclerView, int i) {
        int m24321j = recyclerView.f3489n.m24321j();
        for (int i2 = 0; i2 < m24321j; i2++) {
            RecyclerView.AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(recyclerView.f3489n.m24322i(i2));
            if (m24760j0.mPosition == i && !m24760j0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m24227h(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f3464P && recyclerView.f3489n.m24321j() != 0) {
            recyclerView.m24790Y0();
        }
        C0749b c0749b = recyclerView.f3500s0;
        c0749b.m24221c(recyclerView, true);
        if (c0749b.f3813d == 0) {
            return;
        }
        try {
            C1050d.m22982a("RV Nested Prefetch");
            recyclerView.f3502t0.m24606f(recyclerView.f3503u);
            for (int i = 0; i < c0749b.f3813d * 2; i += 2) {
                m24226i(recyclerView, c0749b.f3812c[i], j);
            }
        } finally {
            C1050d.m22981b();
        }
    }

    /* renamed from: i */
    private RecyclerView.AbstractC0675d0 m24226i(RecyclerView recyclerView, int i, long j) {
        if (m24230e(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0698v c0698v = recyclerView.f3483k;
        try {
            recyclerView.m24817K0();
            RecyclerView.AbstractC0675d0 m24544I = c0698v.m24544I(i, false, j);
            if (m24544I != null) {
                if (!m24544I.isBound() || m24544I.isInvalid()) {
                    c0698v.m24539a(m24544I, false);
                } else {
                    c0698v.m24551B(m24544I.itemView);
                }
            }
            return m24544I;
        } finally {
            recyclerView.m24813M0(false);
        }
    }

    /* renamed from: a */
    public void m24234a(RecyclerView recyclerView) {
        this.f3806c.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m24229f(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3807d == 0) {
            this.f3807d = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f3500s0.m24219e(i, i2);
    }

    /* renamed from: g */
    void m24228g(long j) {
        m24233b();
        m24231d(j);
    }

    /* renamed from: j */
    public void m24225j(RecyclerView recyclerView) {
        this.f3806c.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C1050d.m22982a("RV Prefetch");
            if (!this.f3806c.isEmpty()) {
                int size = this.f3806c.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f3806c.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m24228g(TimeUnit.MILLISECONDS.toNanos(j) + this.f3808e);
                }
            }
        } finally {
            this.f3807d = 0L;
            C1050d.m22981b();
        }
    }
}
