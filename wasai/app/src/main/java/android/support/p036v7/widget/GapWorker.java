package android.support.p036v7.widget;

import android.support.p025v4.p029c.TraceCompat;
import android.support.p036v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.aq */
/* loaded from: classes.dex */
public final class GapWorker implements Runnable {

    /* renamed from: a */
    static final ThreadLocal<GapWorker> f3917a = new ThreadLocal<>();

    /* renamed from: e */
    static Comparator<C0744b> f3918e = new Comparator<C0744b>() { // from class: android.support.v7.widget.aq.1
        /* renamed from: a */
        public int compare(C0744b bVar, C0744b bVar2) {
            if ((bVar.f3930d == null) != (bVar2.f3930d == null)) {
                return bVar.f3930d == null ? 1 : -1;
            }
            if (bVar.f3927a != bVar2.f3927a) {
                return bVar.f3927a ? -1 : 1;
            }
            int i = bVar2.f3928b - bVar.f3928b;
            if (i != 0) {
                return i;
            }
            int i2 = bVar.f3929c - bVar2.f3929c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* renamed from: c */
    long f3920c;

    /* renamed from: d */
    long f3921d;

    /* renamed from: b */
    ArrayList<RecyclerView> f3919b = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C0744b> f3922f = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* renamed from: android.support.v7.widget.aq$b */
    /* loaded from: classes.dex */
    public static class C0744b {

        /* renamed from: a */
        public boolean f3927a;

        /* renamed from: b */
        public int f3928b;

        /* renamed from: c */
        public int f3929c;

        /* renamed from: d */
        public RecyclerView f3930d;

        /* renamed from: e */
        public int f3931e;

        C0744b() {
        }

        /* renamed from: a */
        public void m22244a() {
            this.f3927a = false;
            this.f3928b = 0;
            this.f3929c = 0;
            this.f3930d = null;
            this.f3931e = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* renamed from: android.support.v7.widget.aq$a */
    /* loaded from: classes.dex */
    public static class C0743a implements RecyclerView.AbstractC0658i.AbstractC0661a {

        /* renamed from: a */
        int f3923a;

        /* renamed from: b */
        int f3924b;

        /* renamed from: c */
        int[] f3925c;

        /* renamed from: d */
        int f3926d;

        /* renamed from: a */
        void m22247a(int i, int i2) {
            this.f3923a = i;
            this.f3924b = i2;
        }

        /* renamed from: a */
        void m22246a(RecyclerView recyclerView, boolean z) {
            this.f3926d = 0;
            int[] iArr = this.f3925c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0658i iVar = recyclerView.mLayout;
            if (recyclerView.mAdapter != null && iVar != null && iVar.isItemPrefetchEnabled()) {
                if (z) {
                    if (!recyclerView.mAdapterHelper.m21817d()) {
                        iVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                    }
                } else if (!recyclerView.hasPendingAdapterUpdates()) {
                    iVar.collectAdjacentPrefetchPositions(this.f3923a, this.f3924b, recyclerView.mState, this);
                }
                if (this.f3926d > iVar.mPrefetchMaxCountObserved) {
                    iVar.mPrefetchMaxCountObserved = this.f3926d;
                    iVar.mPrefetchMaxObservedInInitialPrefetch = z;
                    recyclerView.mRecycler.m22710b();
                }
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i.AbstractC0661a
        /* renamed from: b */
        public void mo22245b(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f3926d * 2;
                int[] iArr = this.f3925c;
                if (iArr == null) {
                    this.f3925c = new int[4];
                    Arrays.fill(this.f3925c, -1);
                } else if (i3 >= iArr.length) {
                    this.f3925c = new int[i3 * 2];
                    System.arraycopy(iArr, 0, this.f3925c, 0, iArr.length);
                }
                int[] iArr2 = this.f3925c;
                iArr2[i3] = i;
                iArr2[i3 + 1] = i2;
                this.f3926d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m22248a(int i) {
            if (this.f3925c != null) {
                int i2 = this.f3926d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f3925c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m22249a() {
            int[] iArr = this.f3925c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3926d = 0;
        }
    }

    /* renamed from: a */
    public void m22258a(RecyclerView recyclerView) {
        this.f3919b.add(recyclerView);
    }

    /* renamed from: b */
    public void m22251b(RecyclerView recyclerView) {
        this.f3919b.remove(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22256a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3920c == 0) {
            this.f3920c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.m22247a(i, i2);
    }

    /* renamed from: a */
    private void m22260a() {
        C0744b bVar;
        int size = this.f3919b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3919b.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.m22246a(recyclerView, false);
                i += recyclerView.mPrefetchRegistry.f3926d;
            }
        }
        this.f3922f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f3919b.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0743a aVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(aVar.f3923a) + Math.abs(aVar.f3924b);
                int i5 = i3;
                for (int i6 = 0; i6 < aVar.f3926d * 2; i6 += 2) {
                    if (i5 >= this.f3922f.size()) {
                        bVar = new C0744b();
                        this.f3922f.add(bVar);
                    } else {
                        bVar = this.f3922f.get(i5);
                    }
                    int i7 = aVar.f3925c[i6 + 1];
                    bVar.f3927a = i7 <= abs;
                    bVar.f3928b = abs;
                    bVar.f3929c = i7;
                    bVar.f3930d = recyclerView2;
                    bVar.f3931e = aVar.f3925c[i6];
                    i5++;
                }
                i3 = i5;
            }
        }
        Collections.sort(this.f3922f, f3918e);
    }

    /* renamed from: a */
    static boolean m22257a(RecyclerView recyclerView, int i) {
        int c = recyclerView.mChildHelper.m22357c();
        for (int i2 = 0; i2 < c; i2++) {
            RecyclerView.AbstractC0681x childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m22354d(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0681x m22255a(RecyclerView recyclerView, int i, long j) {
        if (m22257a(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0670p pVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.AbstractC0681x a = pVar.m22720a(i, false, j);
            if (a != null) {
                if (!a.isBound() || a.isInvalid()) {
                    pVar.m22713a(a, false);
                } else {
                    pVar.m22712a(a.itemView);
                }
            }
            return a;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    /* renamed from: a */
    private void m22254a(RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.m22357c() != 0) {
                recyclerView.removeAndRecycleViews();
            }
            C0743a aVar = recyclerView.mPrefetchRegistry;
            aVar.m22246a(recyclerView, true);
            if (aVar.f3926d != 0) {
                try {
                    TraceCompat.m24471a("RV Nested Prefetch");
                    recyclerView.mState.m22656a(recyclerView.mAdapter);
                    for (int i = 0; i < aVar.f3926d * 2; i += 2) {
                        m22255a(recyclerView, aVar.f3925c[i], j);
                    }
                } finally {
                    TraceCompat.m24472a();
                }
            }
        }
    }

    /* renamed from: a */
    private void m22253a(C0744b bVar, long j) {
        RecyclerView.AbstractC0681x a = m22255a(bVar.f3930d, bVar.f3931e, bVar.f3927a ? Long.MAX_VALUE : j);
        if (a != null && a.mNestedRecyclerView != null && a.isBound() && !a.isInvalid()) {
            m22254a(a.mNestedRecyclerView.get(), j);
        }
    }

    /* renamed from: b */
    private void m22252b(long j) {
        for (int i = 0; i < this.f3922f.size(); i++) {
            C0744b bVar = this.f3922f.get(i);
            if (bVar.f3930d != null) {
                m22253a(bVar, j);
                bVar.m22244a();
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    void m22259a(long j) {
        m22260a();
        m22252b(j);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.m24471a("RV Prefetch");
            if (!this.f3919b.isEmpty()) {
                int size = this.f3919b.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f3919b.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m22259a(TimeUnit.MILLISECONDS.toNanos(j) + this.f3921d);
                }
            }
        } finally {
            this.f3920c = 0L;
            TraceCompat.m24472a();
        }
    }
}
