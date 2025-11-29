package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.core.p033os.TraceCompat;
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
    static final ThreadLocal<GapWorker> f7919a = new ThreadLocal<>();

    /* renamed from: e */
    static Comparator<C1028b> f7920e = new Comparator<C1028b>() { // from class: androidx.recyclerview.widget.l.1
        /* renamed from: a */
        public int compare(C1028b bVar, C1028b bVar2) {
            if ((bVar.f7932d == null) != (bVar2.f7932d == null)) {
                return bVar.f7932d == null ? 1 : -1;
            }
            if (bVar.f7929a != bVar2.f7929a) {
                return bVar.f7929a ? -1 : 1;
            }
            int i = bVar2.f7930b - bVar.f7930b;
            if (i != 0) {
                return i;
            }
            int i2 = bVar.f7931c - bVar2.f7931c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* renamed from: c */
    long f7922c;

    /* renamed from: d */
    long f7923d;

    /* renamed from: b */
    ArrayList<RecyclerView> f7921b = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C1028b> f7924f = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* renamed from: androidx.recyclerview.widget.l$b */
    /* loaded from: classes.dex */
    public static class C1028b {

        /* renamed from: a */
        public boolean f7929a;

        /* renamed from: b */
        public int f7930b;

        /* renamed from: c */
        public int f7931c;

        /* renamed from: d */
        public RecyclerView f7932d;

        /* renamed from: e */
        public int f7933e;

        C1028b() {
        }

        /* renamed from: a */
        public void m36167a() {
            this.f7929a = false;
            this.f7930b = 0;
            this.f7931c = 0;
            this.f7932d = null;
            this.f7933e = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    /* renamed from: androidx.recyclerview.widget.l$a */
    /* loaded from: classes.dex */
    public static class C1027a implements RecyclerView.AbstractC0938f.AbstractC0941a {

        /* renamed from: a */
        int f7925a;

        /* renamed from: b */
        int f7926b;

        /* renamed from: c */
        int[] f7927c;

        /* renamed from: d */
        int f7928d;

        /* renamed from: a */
        void m36170a(int i, int i2) {
            this.f7925a = i;
            this.f7926b = i2;
        }

        /* renamed from: a */
        void m36169a(RecyclerView recyclerView, boolean z) {
            this.f7928d = 0;
            int[] iArr = this.f7927c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0938f fVar = recyclerView.mLayout;
            if (recyclerView.mAdapter != null && fVar != null && fVar.isItemPrefetchEnabled()) {
                if (z) {
                    if (!recyclerView.mAdapterHelper.m36466d()) {
                        fVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                    }
                } else if (!recyclerView.hasPendingAdapterUpdates()) {
                    fVar.collectAdjacentPrefetchPositions(this.f7925a, this.f7926b, recyclerView.mState, this);
                }
                if (this.f7928d > fVar.mPrefetchMaxCountObserved) {
                    fVar.mPrefetchMaxCountObserved = this.f7928d;
                    fVar.mPrefetchMaxObservedInInitialPrefetch = z;
                    recyclerView.mRecycler.m36680b();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f.AbstractC0941a
        /* renamed from: b */
        public void mo36168b(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f7928d * 2;
                int[] iArr = this.f7927c;
                if (iArr == null) {
                    this.f7927c = new int[4];
                    Arrays.fill(this.f7927c, -1);
                } else if (i3 >= iArr.length) {
                    this.f7927c = new int[i3 * 2];
                    System.arraycopy(iArr, 0, this.f7927c, 0, iArr.length);
                }
                int[] iArr2 = this.f7927c;
                iArr2[i3] = i;
                iArr2[i3 + 1] = i2;
                this.f7928d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m36171a(int i) {
            if (this.f7927c != null) {
                int i2 = this.f7928d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f7927c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m36172a() {
            int[] iArr = this.f7927c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f7928d = 0;
        }
    }

    /* renamed from: a */
    public void m36181a(RecyclerView recyclerView) {
        this.f7921b.add(recyclerView);
    }

    /* renamed from: b */
    public void m36174b(RecyclerView recyclerView) {
        this.f7921b.remove(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36179a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f7922c == 0) {
            this.f7922c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.m36170a(i, i2);
    }

    /* renamed from: a */
    private void m36183a() {
        C1028b bVar;
        int size = this.f7921b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f7921b.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.m36169a(recyclerView, false);
                i += recyclerView.mPrefetchRegistry.f7928d;
            }
        }
        this.f7924f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f7921b.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C1027a aVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(aVar.f7925a) + Math.abs(aVar.f7926b);
                int i5 = i3;
                for (int i6 = 0; i6 < aVar.f7928d * 2; i6 += 2) {
                    if (i5 >= this.f7924f.size()) {
                        bVar = new C1028b();
                        this.f7924f.add(bVar);
                    } else {
                        bVar = this.f7924f.get(i5);
                    }
                    int i7 = aVar.f7927c[i6 + 1];
                    bVar.f7929a = i7 <= abs;
                    bVar.f7930b = abs;
                    bVar.f7931c = i7;
                    bVar.f7932d = recyclerView2;
                    bVar.f7933e = aVar.f7927c[i6];
                    i5++;
                }
                i3 = i5;
            }
        }
        Collections.sort(this.f7924f, f7920e);
    }

    /* renamed from: a */
    static boolean m36180a(RecyclerView recyclerView, int i) {
        int c = recyclerView.mChildHelper.m36290c();
        for (int i2 = 0; i2 < c; i2++) {
            RecyclerView.AbstractC0959t childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m36287d(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0959t m36178a(RecyclerView recyclerView, int i, long j) {
        if (m36180a(recyclerView, i)) {
            return null;
        }
        RecyclerView.C0949l lVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.AbstractC0959t a = lVar.m36691a(i, false, j);
            if (a != null) {
                if (!a.isBound() || a.isInvalid()) {
                    lVar.m36681a(a, false);
                } else {
                    lVar.m36689a(a.itemView);
                }
            }
            return a;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    /* renamed from: a */
    private void m36177a(@Nullable RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.m36290c() != 0) {
                recyclerView.removeAndRecycleViews();
            }
            C1027a aVar = recyclerView.mPrefetchRegistry;
            aVar.m36169a(recyclerView, true);
            if (aVar.f7928d != 0) {
                try {
                    TraceCompat.m39257a("RV Nested Prefetch");
                    recyclerView.mState.m36638a(recyclerView.mAdapter);
                    for (int i = 0; i < aVar.f7928d * 2; i += 2) {
                        m36178a(recyclerView, aVar.f7927c[i], j);
                    }
                } finally {
                    TraceCompat.m39255b();
                }
            }
        }
    }

    /* renamed from: a */
    private void m36176a(C1028b bVar, long j) {
        RecyclerView.AbstractC0959t a = m36178a(bVar.f7932d, bVar.f7933e, bVar.f7929a ? Long.MAX_VALUE : j);
        if (a != null && a.mNestedRecyclerView != null && a.isBound() && !a.isInvalid()) {
            m36177a(a.mNestedRecyclerView.get(), j);
        }
    }

    /* renamed from: b */
    private void m36175b(long j) {
        for (int i = 0; i < this.f7924f.size(); i++) {
            C1028b bVar = this.f7924f.get(i);
            if (bVar.f7932d != null) {
                m36176a(bVar, j);
                bVar.m36167a();
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    void m36182a(long j) {
        m36183a();
        m36175b(j);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.m39257a("RV Prefetch");
            if (!this.f7921b.isEmpty()) {
                int size = this.f7921b.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f7921b.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m36182a(TimeUnit.MILLISECONDS.toNanos(j) + this.f7923d);
                }
            }
        } finally {
            this.f7922c = 0L;
            TraceCompat.m39255b();
        }
    }
}
