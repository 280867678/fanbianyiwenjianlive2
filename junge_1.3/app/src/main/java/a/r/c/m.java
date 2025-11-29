package a.r.c;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: f  reason: collision with root package name */
    public static final ThreadLocal<m> f1326f = new ThreadLocal<>();

    /* renamed from: g  reason: collision with root package name */
    public static Comparator<c> f1327g = new a();

    /* renamed from: c  reason: collision with root package name */
    public long f1329c;

    /* renamed from: d  reason: collision with root package name */
    public long f1330d;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<RecyclerView> f1328b = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public ArrayList<c> f1331e = new ArrayList<>();

    /* loaded from: classes.dex */
    public static class a implements Comparator<c> {
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
            if (r0 == null) goto L_0x0023;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
            if (r0 != false) goto L_0x0022;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
            r1 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
            return r1;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int compare(a.r.c.m.c r7, a.r.c.m.c r8) {
            /*
                r6 = this;
                a.r.c.m$c r7 = (a.r.c.m.c) r7
                a.r.c.m$c r8 = (a.r.c.m.c) r8
                androidx.recyclerview.widget.RecyclerView r0 = r7.f1339d
                r1 = 1
                r2 = 0
                if (r0 != 0) goto L_0x000c
                r3 = 1
                goto L_0x000d
            L_0x000c:
                r3 = 0
            L_0x000d:
                androidx.recyclerview.widget.RecyclerView r4 = r8.f1339d
                if (r4 != 0) goto L_0x0013
                r4 = 1
                goto L_0x0014
            L_0x0013:
                r4 = 0
            L_0x0014:
                r5 = -1
                if (r3 == r4) goto L_0x001a
                if (r0 != 0) goto L_0x0022
                goto L_0x0023
            L_0x001a:
                boolean r0 = r7.f1336a
                boolean r3 = r8.f1336a
                if (r0 == r3) goto L_0x0025
                if (r0 == 0) goto L_0x0023
            L_0x0022:
                r1 = -1
            L_0x0023:
                r2 = r1
                goto L_0x0036
            L_0x0025:
                int r0 = r8.f1337b
                int r1 = r7.f1337b
                int r0 = r0 - r1
                if (r0 == 0) goto L_0x002e
                r2 = r0
                goto L_0x0036
            L_0x002e:
                int r7 = r7.f1338c
                int r8 = r8.f1338c
                int r7 = r7 - r8
                if (r7 == 0) goto L_0x0036
                r2 = r7
            L_0x0036:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: a.r.c.m.a.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    @SuppressLint({"VisibleForTests"})
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.l.c {

        /* renamed from: a  reason: collision with root package name */
        public int f1332a;

        /* renamed from: b  reason: collision with root package name */
        public int f1333b;

        /* renamed from: c  reason: collision with root package name */
        public int[] f1334c;

        /* renamed from: d  reason: collision with root package name */
        public int f1335d;

        public void a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f1335d * 2;
                int[] iArr = this.f1334c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f1334c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i3 >= iArr.length) {
                    int[] iArr3 = new int[i3 * 2];
                    this.f1334c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f1334c;
                iArr4[i3] = i;
                iArr4[i3 + 1] = i2;
                this.f1335d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        public void b(RecyclerView recyclerView, boolean z) {
            this.f1335d = 0;
            int[] iArr = this.f1334c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.l lVar = recyclerView.m;
            if (recyclerView.l != null && lVar != null && lVar.k) {
                if (z) {
                    if (!recyclerView.f1829e.g()) {
                        lVar.j(recyclerView.l.a(), this);
                    }
                } else if (!recyclerView.M()) {
                    lVar.i(this.f1332a, this.f1333b, recyclerView.f0, this);
                }
                int i = this.f1335d;
                if (i > lVar.l) {
                    lVar.l = i;
                    lVar.m = z;
                    recyclerView.f1827c.m();
                }
            }
        }

        public boolean c(int i) {
            if (this.f1334c != null) {
                int i2 = this.f1335d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f1334c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1336a;

        /* renamed from: b  reason: collision with root package name */
        public int f1337b;

        /* renamed from: c  reason: collision with root package name */
        public int f1338c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f1339d;

        /* renamed from: e  reason: collision with root package name */
        public int f1340e;
    }

    public void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f1329c == 0) {
            this.f1329c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.e0;
        bVar.f1332a = i;
        bVar.f1333b = i2;
    }

    public void b(long j) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        int size = this.f1328b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = this.f1328b.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.e0.b(recyclerView3, false);
                i += recyclerView3.e0.f1335d;
            }
        }
        this.f1331e.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = this.f1328b.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar = recyclerView4.e0;
                int abs = Math.abs(bVar.f1333b) + Math.abs(bVar.f1332a);
                for (int i5 = 0; i5 < bVar.f1335d * 2; i5 += 2) {
                    if (i3 >= this.f1331e.size()) {
                        cVar2 = new c();
                        this.f1331e.add(cVar2);
                    } else {
                        cVar2 = this.f1331e.get(i3);
                    }
                    int[] iArr = bVar.f1334c;
                    int i6 = iArr[i5 + 1];
                    cVar2.f1336a = i6 <= abs;
                    cVar2.f1337b = abs;
                    cVar2.f1338c = i6;
                    cVar2.f1339d = recyclerView4;
                    cVar2.f1340e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f1331e, f1327g);
        for (int i7 = 0; i7 < this.f1331e.size() && (recyclerView = (cVar = this.f1331e.get(i7)).f1339d) != null; i7++) {
            RecyclerView.z c2 = c(recyclerView, cVar.f1340e, cVar.f1336a ? Long.MAX_VALUE : j);
            if (!(c2 == null || c2.f1905b == null || !c2.i() || c2.j() || (recyclerView2 = c2.f1905b.get()) == null)) {
                if (recyclerView2.B && recyclerView2.f1830f.h() != 0) {
                    recyclerView2.d0();
                }
                b bVar2 = recyclerView2.e0;
                bVar2.b(recyclerView2, true);
                if (bVar2.f1335d != 0) {
                    try {
                        a.h.f.a.a("RV Nested Prefetch");
                        RecyclerView.w wVar = recyclerView2.f0;
                        RecyclerView.d dVar = recyclerView2.l;
                        wVar.f1894d = 1;
                        wVar.f1895e = dVar.a();
                        wVar.f1897g = false;
                        wVar.h = false;
                        wVar.i = false;
                        for (int i8 = 0; i8 < bVar2.f1335d * 2; i8 += 2) {
                            c(recyclerView2, bVar2.f1334c[i8], j);
                        }
                    } finally {
                        a.h.f.a.b();
                    }
                } else {
                    continue;
                }
            }
            cVar.f1336a = false;
            cVar.f1337b = 0;
            cVar.f1338c = 0;
            cVar.f1339d = null;
            cVar.f1340e = 0;
        }
    }

    public final RecyclerView.z c(RecyclerView recyclerView, int i, long j) {
        boolean z;
        int h = recyclerView.f1830f.h();
        int i2 = 0;
        while (true) {
            if (i2 >= h) {
                z = false;
                break;
            }
            RecyclerView.z K = RecyclerView.K(recyclerView.f1830f.g(i2));
            if (K.f1906c == i && !K.j()) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            return null;
        }
        RecyclerView.r rVar = recyclerView.f1827c;
        try {
            recyclerView.U();
            RecyclerView.z k = rVar.k(i, false, j);
            if (k != null) {
                if (!k.i() || k.j()) {
                    rVar.a(k, false);
                } else {
                    rVar.h(k.f1904a);
                }
            }
            return k;
        } finally {
            recyclerView.V(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a.h.f.a.a("RV Prefetch");
            if (!this.f1328b.isEmpty()) {
                int size = this.f1328b.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f1328b.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.f1330d);
                }
            }
        } finally {
            this.f1329c = 0L;
            a.h.f.a.b();
        }
    }
}
