package androidx.recyclerview.widget;

import androidx.annotation.Nullable;
import androidx.core.p030os.TraceCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: classes.dex */
public final class GapWorker implements Runnable {

    /* renamed from: a */
    static final ThreadLocal<GapWorker> f6630a = new ThreadLocal<>();

    /* renamed from: e */
    static Comparator<C0885b> f6631e = new Comparator<C0885b>() { // from class: androidx.recyclerview.widget.l.1
        /* renamed from: a */
        public int compare(C0885b bVar, C0885b bVar2) {
            if ((bVar.f6643d == null) != (bVar2.f6643d == null)) {
                return bVar.f6643d == null ? 1 : -1;
            }
            if (bVar.f6640a != bVar2.f6640a) {
                return bVar.f6640a ? -1 : 1;
            }
            int i = bVar2.f6641b - bVar.f6641b;
            if (i != 0) {
                return i;
            }
            int i2 = bVar.f6642c - bVar2.f6642c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* renamed from: c */
    long f6633c;

    /* renamed from: d */
    long f6634d;

    /* renamed from: b */
    ArrayList<RecyclerView> f6632b = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C0885b> f6635f = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* renamed from: androidx.recyclerview.widget.l$b */
    /* loaded from: classes.dex */
    public static class C0885b {

        /* renamed from: a */
        public boolean f6640a;

        /* renamed from: b */
        public int f6641b;

        /* renamed from: c */
        public int f6642c;

        /* renamed from: d */
        public RecyclerView f6643d;

        /* renamed from: e */
        public int f6644e;

        C0885b() {
        }

        /* renamed from: a */
        public void m32112a() {
            this.f6640a = false;
            this.f6641b = 0;
            this.f6642c = 0;
            this.f6643d = null;
            this.f6644e = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* renamed from: androidx.recyclerview.widget.l$a */
    /* loaded from: classes.dex */
    public static class C0884a implements RecyclerView.AbstractC0811g.AbstractC0814a {

        /* renamed from: a */
        int f6636a;

        /* renamed from: b */
        int f6637b;

        /* renamed from: c */
        int[] f6638c;

        /* renamed from: d */
        int f6639d;

        /* renamed from: a */
        void m32115a(int i, int i2) {
            this.f6636a = i;
            this.f6637b = i2;
        }

        /* renamed from: a */
        void m32114a(RecyclerView recyclerView, boolean z) {
            this.f6639d = 0;
            int[] iArr = this.f6638c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0811g gVar = recyclerView.f6035F;
            if (recyclerView.f6034E != null && gVar != null && gVar.m32716z()) {
                if (z) {
                    if (!recyclerView.f6101x.m32389d()) {
                        gVar.mo32801a(recyclerView.f6034E.getItemCount(), this);
                    }
                } else if (!recyclerView.m33016B()) {
                    gVar.mo32556a(this.f6636a, this.f6637b, recyclerView.f6076ac, this);
                }
                if (this.f6639d > gVar.f6137C) {
                    gVar.f6137C = this.f6639d;
                    gVar.f6138D = z;
                    recyclerView.f6100w.m32684b();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g.AbstractC0814a
        /* renamed from: b */
        public void mo32113b(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f6639d * 2;
                int[] iArr = this.f6638c;
                if (iArr == null) {
                    this.f6638c = new int[4];
                    Arrays.fill(this.f6638c, -1);
                } else if (i3 >= iArr.length) {
                    this.f6638c = new int[i3 * 2];
                    System.arraycopy(iArr, 0, this.f6638c, 0, iArr.length);
                }
                int[] iArr2 = this.f6638c;
                iArr2[i3] = i;
                iArr2[i3 + 1] = i2;
                this.f6639d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m32116a(int i) {
            if (this.f6638c != null) {
                int i2 = this.f6639d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f6638c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32117a() {
            int[] iArr = this.f6638c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f6639d = 0;
        }
    }

    /* renamed from: a */
    public void m32126a(RecyclerView recyclerView) {
        this.f6632b.add(recyclerView);
    }

    /* renamed from: b */
    public void m32119b(RecyclerView recyclerView) {
        this.f6632b.remove(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32124a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f6633c == 0) {
            this.f6633c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f6075ab.m32115a(i, i2);
    }

    /* renamed from: a */
    private void m32128a() {
        C0885b bVar;
        int size = this.f6632b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f6632b.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f6075ab.m32114a(recyclerView, false);
                i += recyclerView.f6075ab.f6639d;
            }
        }
        this.f6635f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f6632b.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0884a aVar = recyclerView2.f6075ab;
                int abs = Math.abs(aVar.f6636a) + Math.abs(aVar.f6637b);
                int i5 = i3;
                for (int i6 = 0; i6 < aVar.f6639d * 2; i6 += 2) {
                    if (i5 >= this.f6635f.size()) {
                        bVar = new C0885b();
                        this.f6635f.add(bVar);
                    } else {
                        bVar = this.f6635f.get(i5);
                    }
                    int i7 = aVar.f6638c[i6 + 1];
                    bVar.f6640a = i7 <= abs;
                    bVar.f6641b = abs;
                    bVar.f6642c = i7;
                    bVar.f6643d = recyclerView2;
                    bVar.f6644e = aVar.f6638c[i6];
                    i5++;
                }
                i3 = i5;
            }
        }
        Collections.sort(this.f6635f, f6631e);
    }

    /* renamed from: a */
    static boolean m32125a(RecyclerView recyclerView, int i) {
        int c = recyclerView.f6102y.m32229c();
        for (int i2 = 0; i2 < c; i2++) {
            RecyclerView.AbstractC0832u e = RecyclerView.m32924e(recyclerView.f6102y.m32226d(i2));
            if (e.f6245c == i && !e.m32569p()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0832u m32123a(RecyclerView recyclerView, int i, long j) {
        if (m32125a(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0822m mVar = recyclerView.f6100w;
        try {
            recyclerView.m32889p();
            RecyclerView.AbstractC0832u a = mVar.m32695a(i, false, j);
            if (a != null) {
                if (!a.m32567r() || a.m32569p()) {
                    mVar.m32685a(a, false);
                } else {
                    mVar.m32693a(a.f6243a);
                }
            }
            return a;
        } finally {
            recyclerView.m32940b(false);
        }
    }

    /* renamed from: a */
    private void m32122a(@Nullable RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.f6045P && recyclerView.f6102y.m32229c() != 0) {
                recyclerView.m32932d();
            }
            C0884a aVar = recyclerView.f6075ab;
            aVar.m32114a(recyclerView, true);
            if (aVar.f6639d != 0) {
                try {
                    TraceCompat.m35485a("RV Nested Prefetch");
                    recyclerView.f6076ac.m32623a(recyclerView.f6034E);
                    for (int i = 0; i < aVar.f6639d * 2; i += 2) {
                        m32123a(recyclerView, aVar.f6638c[i], j);
                    }
                } finally {
                    TraceCompat.m35486a();
                }
            }
        }
    }

    /* renamed from: a */
    private void m32121a(C0885b bVar, long j) {
        RecyclerView.AbstractC0832u a = m32123a(bVar.f6643d, bVar.f6644e, bVar.f6640a ? Long.MAX_VALUE : j);
        if (a != null && a.f6244b != null && a.m32567r() && !a.m32569p()) {
            m32122a(a.f6244b.get(), j);
        }
    }

    /* renamed from: b */
    private void m32120b(long j) {
        for (int i = 0; i < this.f6635f.size(); i++) {
            C0885b bVar = this.f6635f.get(i);
            if (bVar.f6643d != null) {
                m32121a(bVar, j);
                bVar.m32112a();
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    void m32127a(long j) {
        m32128a();
        m32120b(j);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.m35485a("RV Prefetch");
            if (!this.f6632b.isEmpty()) {
                int size = this.f6632b.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f6632b.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m32127a(TimeUnit.MILLISECONDS.toNanos(j) + this.f6634d);
                }
            }
        } finally {
            this.f6633c = 0L;
            TraceCompat.m35486a();
        }
    }
}
