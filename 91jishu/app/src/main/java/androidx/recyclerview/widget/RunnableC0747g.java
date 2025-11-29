package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p006b.p028g.p034h.C1042d;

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
        public void mo23189a(int i, int i2) {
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
        public void m23188b() {
            int[] iArr = this.f3812c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3813d = 0;
        }

        /* renamed from: c */
        void m23187c(RecyclerView recyclerView, boolean z) {
            this.f3813d = 0;
            int[] iArr = this.f3812c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f3505v;
            if (recyclerView.f3503u == null || layoutManager == null || !layoutManager.m23673B0()) {
                return;
            }
            if (z) {
                if (!recyclerView.f3487m.m23317p()) {
                    layoutManager.mo23676A(recyclerView.f3503u.getItemCount(), this);
                }
            } else if (!recyclerView.m23708p0()) {
                layoutManager.mo5186z(this.f3810a, this.f3811b, recyclerView.f3502t0, this);
            }
            int i = this.f3813d;
            if (i <= layoutManager.f3527m) {
                return;
            }
            layoutManager.f3527m = i;
            layoutManager.f3528n = z;
            recyclerView.f3483k.m23508K();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public boolean m23186d(int i) {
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
        void m23185e(int i, int i2) {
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
        public void m23184a() {
            this.f3814a = false;
            this.f3815b = 0;
            this.f3816c = 0;
            this.f3817d = null;
            this.f3818e = 0;
        }
    }

    /* renamed from: b */
    private void m23199b() {
        C0750c c0750c;
        int size = this.f3806c.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3806c.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f3500s0.m23187c(recyclerView, false);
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
    private void m23198c(C0750c c0750c, long j) {
        RecyclerView.AbstractC0675d0 m23192i = m23192i(c0750c.f3817d, c0750c.f3818e, c0750c.f3814a ? Long.MAX_VALUE : j);
        if (m23192i == null || m23192i.mNestedRecyclerView == null || !m23192i.isBound() || m23192i.isInvalid()) {
            return;
        }
        m23193h(m23192i.mNestedRecyclerView.get(), j);
    }

    /* renamed from: d */
    private void m23197d(long j) {
        for (int i = 0; i < this.f3809f.size(); i++) {
            C0750c c0750c = this.f3809f.get(i);
            if (c0750c.f3817d == null) {
                return;
            }
            m23198c(c0750c, j);
            c0750c.m23184a();
        }
    }

    /* renamed from: e */
    static boolean m23196e(RecyclerView recyclerView, int i) {
        int m23287j = recyclerView.f3489n.m23287j();
        for (int i2 = 0; i2 < m23287j; i2++) {
            RecyclerView.AbstractC0675d0 m23726j0 = RecyclerView.m23726j0(recyclerView.f3489n.m23288i(i2));
            if (m23726j0.mPosition == i && !m23726j0.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m23193h(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f3464P && recyclerView.f3489n.m23287j() != 0) {
            recyclerView.m23756Y0();
        }
        C0749b c0749b = recyclerView.f3500s0;
        c0749b.m23187c(recyclerView, true);
        if (c0749b.f3813d == 0) {
            return;
        }
        try {
            C1042d.m21937a("RV Nested Prefetch");
            recyclerView.f3502t0.m23572f(recyclerView.f3503u);
            for (int i = 0; i < c0749b.f3813d * 2; i += 2) {
                m23192i(recyclerView, c0749b.f3812c[i], j);
            }
        } finally {
            C1042d.m21936b();
        }
    }

    /* renamed from: i */
    private RecyclerView.AbstractC0675d0 m23192i(RecyclerView recyclerView, int i, long j) {
        if (m23196e(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0698v c0698v = recyclerView.f3483k;
        try {
            recyclerView.m23783K0();
            RecyclerView.AbstractC0675d0 m23510I = c0698v.m23510I(i, false, j);
            if (m23510I != null) {
                if (!m23510I.isBound() || m23510I.isInvalid()) {
                    c0698v.m23505a(m23510I, false);
                } else {
                    c0698v.m23517B(m23510I.itemView);
                }
            }
            return m23510I;
        } finally {
            recyclerView.m23779M0(false);
        }
    }

    /* renamed from: a */
    public void m23200a(RecyclerView recyclerView) {
        this.f3806c.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m23195f(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3807d == 0) {
            this.f3807d = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f3500s0.m23185e(i, i2);
    }

    /* renamed from: g */
    void m23194g(long j) {
        m23199b();
        m23197d(j);
    }

    /* renamed from: j */
    public void m23191j(RecyclerView recyclerView) {
        this.f3806c.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C1042d.m21937a("RV Prefetch");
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
                    m23194g(TimeUnit.MILLISECONDS.toNanos(j) + this.f3808e);
                }
            }
        } finally {
            this.f3807d = 0L;
            C1042d.m21936b();
        }
    }
}
