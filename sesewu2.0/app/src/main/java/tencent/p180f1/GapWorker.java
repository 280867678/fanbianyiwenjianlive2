package tencent.p180f1;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import tencent.p334k0.TraceCompat;

/* renamed from: tencent.f1.j */
/* loaded from: classes.dex */
public final class GapWorker implements Runnable {

    /* renamed from: e */
    public static final ThreadLocal<GapWorker> f8694e = new ThreadLocal<>();

    /* renamed from: f */
    public static Comparator<C1816c> f8695f = new C1814a();

    /* renamed from: b */
    public long f8697b;

    /* renamed from: c */
    public long f8698c;

    /* renamed from: a */
    public ArrayList<RecyclerView> f8696a = new ArrayList<>();

    /* renamed from: d */
    public ArrayList<C1816c> f8699d = new ArrayList<>();

    /* compiled from: GapWorker.java */
    /* renamed from: tencent.f1.j$a */
    /* loaded from: classes.dex */
    public static class C1814a implements Comparator<C1816c> {
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
            if (r0 == null) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r0 != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
            return 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
            return -1;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int compare(tencent.p180f1.GapWorker.C1816c r7, tencent.p180f1.GapWorker.C1816c r8) {
            /*
                r6 = this;
                tencent.f1.j$c r7 = (tencent.p180f1.GapWorker.C1816c) r7
                tencent.f1.j$c r8 = (tencent.p180f1.GapWorker.C1816c) r8
                androidx.recyclerview.widget.RecyclerView r0 = r7.f8707d
                r1 = 0
                r2 = 1
                if (r0 != 0) goto Lc
                r3 = r2
                goto Ld
            Lc:
                r3 = r1
            Ld:
                androidx.recyclerview.widget.RecyclerView r4 = r8.f8707d
                if (r4 != 0) goto L13
                r4 = r2
                goto L14
            L13:
                r4 = r1
            L14:
                r5 = -1
                if (r3 == r4) goto L1d
                if (r0 != 0) goto L1b
            L19:
                r1 = r2
                goto L37
            L1b:
                r1 = r5
                goto L37
            L1d:
                boolean r0 = r7.f8704a
                boolean r3 = r8.f8704a
                if (r0 == r3) goto L26
                if (r0 == 0) goto L19
                goto L1b
            L26:
                int r0 = r8.f8705b
                int r2 = r7.f8705b
                int r0 = r0 - r2
                if (r0 == 0) goto L2f
                r1 = r0
                goto L37
            L2f:
                int r7 = r7.f8706c
                int r8 = r8.f8706c
                int r7 = r7 - r8
                if (r7 == 0) goto L37
                r1 = r7
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p180f1.GapWorker.C1814a.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    /* compiled from: GapWorker.java */
    @SuppressLint({"VisibleForTests"})
    /* renamed from: tencent.f1.j$b */
    /* loaded from: classes.dex */
    public static class C1815b implements RecyclerView.AbstractC0169o.AbstractC0172c {

        /* renamed from: a */
        public int f8700a;

        /* renamed from: b */
        public int f8701b;

        /* renamed from: c */
        public int[] f8702c;

        /* renamed from: d */
        public int f8703d;

        /* renamed from: a */
        public void m8792a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f8703d * 2;
                int[] iArr = this.f8702c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f8702c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i3 >= iArr.length) {
                    int[] iArr3 = new int[i3 * 2];
                    this.f8702c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f8702c;
                iArr4[i3] = i;
                iArr4[i3 + 1] = i2;
                this.f8703d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* renamed from: b */
        public void m8791b(RecyclerView recyclerView, boolean z) {
            this.f8703d = 0;
            int[] iArr = this.f8702c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0169o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter != null && oVar != null && oVar.isItemPrefetchEnabled()) {
                if (z) {
                    if (!recyclerView.mAdapterHelper.m8842g()) {
                        oVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                    }
                } else if (!recyclerView.hasPendingAdapterUpdates()) {
                    oVar.collectAdjacentPrefetchPositions(this.f8700a, this.f8701b, recyclerView.mState, this);
                }
                int i = this.f8703d;
                if (i > oVar.mPrefetchMaxCountObserved) {
                    oVar.mPrefetchMaxCountObserved = i;
                    oVar.mPrefetchMaxObservedInInitialPrefetch = z;
                    recyclerView.mRecycler.m12206m();
                }
            }
        }

        /* renamed from: c */
        public boolean m8790c(int i) {
            if (this.f8702c != null) {
                int i2 = this.f8703d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f8702c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: GapWorker.java */
    /* renamed from: tencent.f1.j$c */
    /* loaded from: classes.dex */
    public static class C1816c {

        /* renamed from: a */
        public boolean f8704a;

        /* renamed from: b */
        public int f8705b;

        /* renamed from: c */
        public int f8706c;

        /* renamed from: d */
        public RecyclerView f8707d;

        /* renamed from: e */
        public int f8708e;
    }

    /* renamed from: a */
    public void m8795a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f8697b == 0) {
            this.f8697b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C1815b bVar = recyclerView.mPrefetchRegistry;
        bVar.f8700a = i;
        bVar.f8701b = i2;
    }

    /* renamed from: b */
    public void m8794b(long j) {
        C1816c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C1816c cVar2;
        int size = this.f8696a.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = this.f8696a.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.m8791b(recyclerView3, false);
                i += recyclerView3.mPrefetchRegistry.f8703d;
            }
        }
        this.f8699d.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = this.f8696a.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                C1815b bVar = recyclerView4.mPrefetchRegistry;
                int abs = Math.abs(bVar.f8701b) + Math.abs(bVar.f8700a);
                for (int i5 = 0; i5 < bVar.f8703d * 2; i5 += 2) {
                    if (i3 >= this.f8699d.size()) {
                        cVar2 = new C1816c();
                        this.f8699d.add(cVar2);
                    } else {
                        cVar2 = this.f8699d.get(i3);
                    }
                    int[] iArr = bVar.f8702c;
                    int i6 = iArr[i5 + 1];
                    cVar2.f8704a = i6 <= abs;
                    cVar2.f8705b = abs;
                    cVar2.f8706c = i6;
                    cVar2.f8707d = recyclerView4;
                    cVar2.f8708e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f8699d, f8695f);
        for (int i7 = 0; i7 < this.f8699d.size() && (recyclerView = (cVar = this.f8699d.get(i7)).f8707d) != null; i7++) {
            RecyclerView.AbstractC0155d0 c = m8793c(recyclerView, cVar.f8708e, cVar.f8704a ? RecyclerView.FOREVER_NS : j);
            if (!(c == null || c.mNestedRecyclerView == null || !c.isBound() || c.isInvalid() || (recyclerView2 = c.mNestedRecyclerView.get()) == null)) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.m8828h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                C1815b bVar2 = recyclerView2.mPrefetchRegistry;
                bVar2.m8791b(recyclerView2, true);
                if (bVar2.f8703d != 0) {
                    try {
                        int i8 = TraceCompat.f12332a;
                        Trace.beginSection(RecyclerView.TRACE_NESTED_PREFETCH_TAG);
                        RecyclerView.C0149a0 a0Var = recyclerView2.mState;
                        RecyclerView.AbstractC0158g gVar = recyclerView2.mAdapter;
                        a0Var.f1013d = 1;
                        a0Var.f1014e = gVar.getItemCount();
                        a0Var.f1016g = false;
                        a0Var.f1017h = false;
                        a0Var.f1018i = false;
                        for (int i9 = 0; i9 < bVar2.f8703d * 2; i9 += 2) {
                            m8793c(recyclerView2, bVar2.f8702c[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = TraceCompat.f12332a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            cVar.f8704a = false;
            cVar.f8705b = 0;
            cVar.f8706c = 0;
            cVar.f8707d = null;
            cVar.f8708e = 0;
        }
    }

    /* renamed from: c */
    public final RecyclerView.AbstractC0155d0 m8793c(RecyclerView recyclerView, int i, long j) {
        boolean z;
        int h = recyclerView.mChildHelper.m8828h();
        int i2 = 0;
        while (true) {
            if (i2 >= h) {
                z = false;
                break;
            }
            RecyclerView.AbstractC0155d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m8829g(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            return null;
        }
        RecyclerView.C0181v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.AbstractC0155d0 k = vVar.m12208k(i, false, j);
            if (k != null) {
                if (!k.isBound() || k.isInvalid()) {
                    vVar.m12218a(k, false);
                } else {
                    vVar.m12211h(k.itemView);
                }
            }
            return k;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i = TraceCompat.f12332a;
            Trace.beginSection(RecyclerView.TRACE_PREFETCH_TAG);
            if (this.f8696a.isEmpty()) {
                this.f8697b = 0L;
                Trace.endSection();
                return;
            }
            int size = this.f8696a.size();
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                RecyclerView recyclerView = this.f8696a.get(i2);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.f8697b = 0L;
                Trace.endSection();
                return;
            }
            m8794b(TimeUnit.MILLISECONDS.toNanos(j) + this.f8698c);
            this.f8697b = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.f8697b = 0L;
            int i3 = TraceCompat.f12332a;
            Trace.endSection();
            throw th;
        }
    }
}
