package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p006b.p028g.p034h.C1024d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes.dex */
public final class RunnableC0730g implements Runnable {

    /* renamed from: a */
    static final ThreadLocal<RunnableC0730g> f3801a = new ThreadLocal<>();

    /* renamed from: b */
    static Comparator<C0733c> f3802b = new C0731a();

    /* renamed from: d */
    long f3804d;

    /* renamed from: e */
    long f3805e;

    /* renamed from: c */
    ArrayList<RecyclerView> f3803c = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C0733c> f3806f = new ArrayList<>();

    /* renamed from: androidx.recyclerview.widget.g$a */
    /* loaded from: classes.dex */
    class C0731a implements Comparator<C0733c> {
        C0731a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0733c c0733c, C0733c c0733c2) {
            RecyclerView recyclerView = c0733c.f3814d;
            if ((recyclerView == null) != (c0733c2.f3814d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = c0733c.f3811a;
            if (z != c0733c2.f3811a) {
                return z ? -1 : 1;
            }
            int i = c0733c2.f3812b - c0733c.f3812b;
            if (i != 0) {
                return i;
            }
            int i2 = c0733c.f3813c - c0733c2.f3813c;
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
    public static class C0732b implements RecyclerView.LayoutManager.AbstractC0650c {

        /* renamed from: a */
        int f3807a;

        /* renamed from: b */
        int f3808b;

        /* renamed from: c */
        int[] f3809c;

        /* renamed from: d */
        int f3810d;

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.AbstractC0650c
        /* renamed from: a */
        public void mo4024a(int i, int i2) {
            if (i >= 0) {
                if (i2 < 0) {
                    throw new IllegalArgumentException("Pixel distance must be non-negative");
                }
                int i3 = this.f3810d * 2;
                int[] iArr = this.f3809c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f3809c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i3 >= iArr.length) {
                    int[] iArr3 = new int[i3 * 2];
                    this.f3809c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f3809c;
                iArr4[i3] = i;
                iArr4[i3 + 1] = i2;
                this.f3810d++;
                return;
            }
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void mo4475b() {
            int[] iArr = this.f3809c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3810d = 0;
        }

        /* renamed from: c */
        void mo4476c(RecyclerView recyclerView, boolean z) {
            this.f3810d = 0;
            int[] iArr = this.f3809c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f3504v;
            if (recyclerView.f3502u == null || layoutManager == null || !layoutManager.mo3921B0()) {
                return;
            }
            if (z) {
                if (!recyclerView.f3486m.mo4368p()) {
                    layoutManager.mo3688A(recyclerView.f3502u.getItemCount(), this);
                }
            } else if (!recyclerView.mo3867p0()) {
                layoutManager.mo3725z(this.f3807a, this.f3808b, recyclerView.f3501t0, this);
            }
            int i = this.f3810d;
            if (i <= layoutManager.f3526m) {
                return;
            }
            layoutManager.f3526m = i;
            layoutManager.f3527n = z;
            recyclerView.f3482k.mo4221K();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public boolean mo4477d(int i) {
            if (this.f3809c != null) {
                int i2 = this.f3810d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f3809c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: e */
        void mo4478e(int i, int i2) {
            this.f3807a = i;
            this.f3808b = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.g$c */
    /* loaded from: classes.dex */
    public static class C0733c {

        /* renamed from: a */
        public boolean f3811a;

        /* renamed from: b */
        public int f3812b;

        /* renamed from: c */
        public int f3813c;

        /* renamed from: d */
        public RecyclerView f3814d;

        /* renamed from: e */
        public int f3815e;

        C0733c() {
        }

        /* renamed from: a */
        public void mo4479a() {
            this.f3811a = false;
            this.f3812b = 0;
            this.f3813c = 0;
            this.f3814d = null;
            this.f3815e = 0;
        }
    }

    /* renamed from: b */
    private void m4257b() {
        C0733c c0733c;
        int size = this.f3803c.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3803c.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f3499s0.mo4476c(recyclerView, false);
                i += recyclerView.f3499s0.f3810d;
            }
        }
        this.f3806f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f3803c.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0732b c0732b = recyclerView2.f3499s0;
                int abs = Math.abs(c0732b.f3807a) + Math.abs(c0732b.f3808b);
                for (int i5 = 0; i5 < c0732b.f3810d * 2; i5 += 2) {
                    if (i3 >= this.f3806f.size()) {
                        c0733c = new C0733c();
                        this.f3806f.add(c0733c);
                    } else {
                        c0733c = this.f3806f.get(i3);
                    }
                    int[] iArr = c0732b.f3809c;
                    int i6 = iArr[i5 + 1];
                    c0733c.f3811a = i6 <= abs;
                    c0733c.f3812b = abs;
                    c0733c.f3813c = i6;
                    c0733c.f3814d = recyclerView2;
                    c0733c.f3815e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f3806f, f3802b);
    }

    /* renamed from: c */
    private void m4258c(C0733c c0733c, long j) {
        RecyclerView.AbstractC0658d0 m4262i = m4262i(c0733c.f3814d, c0733c.f3815e, c0733c.f3811a ? Long.MAX_VALUE : j);
        if (m4262i == null || m4262i.mNestedRecyclerView == null || !m4262i.isBound() || m4262i.isInvalid()) {
            return;
        }
        m4261h(m4262i.mNestedRecyclerView.get(), j);
    }

    /* renamed from: d */
    private void m4259d(long j) {
        for (int i = 0; i < this.f3806f.size(); i++) {
            C0733c c0733c = this.f3806f.get(i);
            if (c0733c.f3814d == null) {
                return;
            }
            m4258c(c0733c, j);
            c0733c.mo4479a();
        }
    }

    /* renamed from: e */
    static boolean m4260e(RecyclerView recyclerView, int i) {
        int mo4394j = recyclerView.f3488n.mo4394j();
        for (int i2 = 0; i2 < mo4394j; i2++) {
            RecyclerView.AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(recyclerView.f3488n.mo4393i(i2));
            if (m3529j0.mPosition == i && !m3529j0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m4261h(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f3463P && recyclerView.f3488n.mo4394j() != 0) {
            recyclerView.mo3782Y0();
        }
        C0732b c0732b = recyclerView.f3499s0;
        c0732b.mo4476c(recyclerView, true);
        if (c0732b.f3810d == 0) {
            return;
        }
        try {
            C1024d.m5866a("RV Nested Prefetch");
            recyclerView.f3501t0.mo4031f(recyclerView.f3502u);
            for (int i = 0; i < c0732b.f3810d * 2; i += 2) {
                m4262i(recyclerView, c0732b.f3809c[i], j);
            }
        } finally {
            C1024d.m5867b();
        }
    }

    /* renamed from: i */
    private RecyclerView.AbstractC0658d0 m4262i(RecyclerView recyclerView, int i, long j) {
        if (m4260e(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0681v c0681v = recyclerView.f3482k;
        try {
            recyclerView.mo3765K0();
            RecyclerView.AbstractC0658d0 mo4219I = c0681v.mo4219I(i, false, j);
            if (mo4219I != null) {
                if (!mo4219I.isBound() || mo4219I.isInvalid()) {
                    c0681v.mo4224a(mo4219I, false);
                } else {
                    c0681v.mo4213B(mo4219I.itemView);
                }
            }
            return mo4219I;
        } finally {
            recyclerView.mo3768M0(false);
        }
    }

    /* renamed from: a */
    public void mo4468a(RecyclerView recyclerView) {
        this.f3803c.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo4469f(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3804d == 0) {
            this.f3804d = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f3499s0.mo4478e(i, i2);
    }

    /* renamed from: g */
    void mo4470g(long j) {
        m4257b();
        m4259d(j);
    }

    /* renamed from: j */
    public void mo4471j(RecyclerView recyclerView) {
        this.f3803c.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C1024d.m5866a("RV Prefetch");
            if (!this.f3803c.isEmpty()) {
                int size = this.f3803c.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f3803c.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    mo4470g(TimeUnit.MILLISECONDS.toNanos(j) + this.f3805e);
                }
            }
        } finally {
            this.f3804d = 0L;
            C1024d.m5867b();
        }
    }
}
