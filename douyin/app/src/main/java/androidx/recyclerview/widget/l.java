package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.core.os.n;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GapWorker.java */
/* loaded from: classes.dex */
public final class l implements Runnable {
    static final ThreadLocal<l> s0 = new ThreadLocal<>();
    static Comparator<c> t0 = new a();
    long p0;
    long q0;
    ArrayList<RecyclerView> o0 = new ArrayList<>();
    private ArrayList<c> r0 = new ArrayList<>();

    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            if ((cVar.f1737d == null) != (cVar2.f1737d == null)) {
                return cVar.f1737d == null ? 1 : -1;
            }
            boolean z = cVar.f1734a;
            if (z != cVar2.f1734a) {
                return z ? -1 : 1;
            }
            int i = cVar2.f1735b - cVar.f1735b;
            if (i != 0) {
                return i;
            }
            int i2 = cVar.f1736c - cVar2.f1736c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1734a;

        /* renamed from: b  reason: collision with root package name */
        public int f1735b;

        /* renamed from: c  reason: collision with root package name */
        public int f1736c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f1737d;
        public int e;

        c() {
        }

        public void a() {
            this.f1734a = false;
            this.f1735b = 0;
            this.f1736c = 0;
            this.f1737d = null;
            this.e = 0;
        }
    }

    public void a(RecyclerView recyclerView) {
        this.o0.add(recyclerView);
    }

    public void b(RecyclerView recyclerView) {
        this.o0.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            n.a("RV Prefetch");
            if (!this.o0.isEmpty()) {
                int size = this.o0.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.o0.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    a(TimeUnit.MILLISECONDS.toNanos(j) + this.q0);
                }
            }
        } finally {
            this.p0 = 0L;
            n.a();
        }
    }

    private void b(long j) {
        for (int i = 0; i < this.r0.size(); i++) {
            c cVar = this.r0.get(i);
            if (cVar.f1737d != null) {
                a(cVar, j);
                cVar.a();
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.p0 == 0) {
            this.p0 = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.b(i, i2);
    }

    private void a() {
        c cVar;
        int size = this.o0.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.o0.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.a(recyclerView, false);
                i += recyclerView.mPrefetchRegistry.f1733d;
            }
        }
        this.r0.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.o0.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(bVar.f1730a) + Math.abs(bVar.f1731b);
                int i5 = i3;
                for (int i6 = 0; i6 < bVar.f1733d * 2; i6 += 2) {
                    if (i5 >= this.r0.size()) {
                        cVar = new c();
                        this.r0.add(cVar);
                    } else {
                        cVar = this.r0.get(i5);
                    }
                    int i7 = bVar.f1732c[i6 + 1];
                    cVar.f1734a = i7 <= abs;
                    cVar.f1735b = abs;
                    cVar.f1736c = i7;
                    cVar.f1737d = recyclerView2;
                    cVar.e = bVar.f1732c[i6];
                    i5++;
                }
                i3 = i5;
            }
        }
        Collections.sort(this.r0, t0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.m.c {

        /* renamed from: a  reason: collision with root package name */
        int f1730a;

        /* renamed from: b  reason: collision with root package name */
        int f1731b;

        /* renamed from: c  reason: collision with root package name */
        int[] f1732c;

        /* renamed from: d  reason: collision with root package name */
        int f1733d;

        void a(RecyclerView recyclerView, boolean z) {
            this.f1733d = 0;
            int[] iArr = this.f1732c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.m mVar = recyclerView.mLayout;
            if (recyclerView.mAdapter != null && mVar != null && mVar.isItemPrefetchEnabled()) {
                if (z) {
                    if (!recyclerView.mAdapterHelper.c()) {
                        mVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                    }
                } else if (!recyclerView.hasPendingAdapterUpdates()) {
                    mVar.collectAdjacentPrefetchPositions(this.f1730a, this.f1731b, recyclerView.mState, this);
                }
                int i = this.f1733d;
                if (i > mVar.mPrefetchMaxCountObserved) {
                    mVar.mPrefetchMaxCountObserved = i;
                    mVar.mPrefetchMaxObservedInInitialPrefetch = z;
                    recyclerView.mRecycler.j();
                }
            }
        }

        void b(int i, int i2) {
            this.f1730a = i;
            this.f1731b = i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.c
        public void a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f1733d * 2;
                int[] iArr = this.f1732c;
                if (iArr == null) {
                    this.f1732c = new int[4];
                    Arrays.fill(this.f1732c, -1);
                } else if (i3 >= iArr.length) {
                    this.f1732c = new int[i3 * 2];
                    System.arraycopy(iArr, 0, this.f1732c, 0, iArr.length);
                }
                int[] iArr2 = this.f1732c;
                iArr2[i3] = i;
                iArr2[i3 + 1] = i2;
                this.f1733d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(int i) {
            if (this.f1732c != null) {
                int i2 = this.f1733d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f1732c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            int[] iArr = this.f1732c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f1733d = 0;
        }
    }

    static boolean a(RecyclerView recyclerView, int i) {
        int b2 = recyclerView.mChildHelper.b();
        for (int i2 = 0; i2 < b2; i2++) {
            RecyclerView.a0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.d(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private RecyclerView.a0 a(RecyclerView recyclerView, int i, long j) {
        if (a(recyclerView, i)) {
            return null;
        }
        RecyclerView.s sVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.a0 a2 = sVar.a(i, false, j);
            if (a2 != null) {
                if (!a2.isBound() || a2.isInvalid()) {
                    sVar.a(a2, false);
                } else {
                    sVar.b(a2.itemView);
                }
            }
            return a2;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    private void a(@Nullable RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.b() != 0) {
                recyclerView.removeAndRecycleViews();
            }
            b bVar = recyclerView.mPrefetchRegistry;
            bVar.a(recyclerView, true);
            if (bVar.f1733d != 0) {
                try {
                    n.a("RV Nested Prefetch");
                    recyclerView.mState.a(recyclerView.mAdapter);
                    for (int i = 0; i < bVar.f1733d * 2; i += 2) {
                        a(recyclerView, bVar.f1732c[i], j);
                    }
                } finally {
                    n.a();
                }
            }
        }
    }

    private void a(c cVar, long j) {
        RecyclerView.a0 a2 = a(cVar.f1737d, cVar.e, cVar.f1734a ? Long.MAX_VALUE : j);
        if (a2 != null && a2.mNestedRecyclerView != null && a2.isBound() && !a2.isInvalid()) {
            a(a2.mNestedRecyclerView.get(), j);
        }
    }

    void a(long j) {
        a();
        b(j);
    }
}
