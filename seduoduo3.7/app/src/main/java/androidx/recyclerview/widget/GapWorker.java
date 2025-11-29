package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.core.p007os.TraceCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class GapWorker implements Runnable {

    /* renamed from: a */
    public static final ThreadLocal<GapWorker> f5089a = new ThreadLocal<>();

    /* renamed from: b */
    public static Comparator<Task> f5090b = new Comparator<Task>() { // from class: androidx.recyclerview.widget.GapWorker.1
        /* renamed from: a */
        public int compare(Task task, Task task2) {
            if ((task.f5102d == null) != (task2.f5102d == null)) {
                return task.f5102d == null ? 1 : -1;
            }
            boolean z = task.f5099a;
            if (z != task2.f5099a) {
                return z ? -1 : 1;
            }
            int i = task2.f5100b - task.f5100b;
            if (i != 0) {
                return i;
            }
            int i2 = task.f5101c - task2.f5101c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* renamed from: d */
    public long f5092d;

    /* renamed from: e */
    public long f5093e;

    /* renamed from: c */
    public ArrayList<RecyclerView> f5091c = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<Task> f5094f = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Task {

        /* renamed from: a */
        public boolean f5099a;

        /* renamed from: b */
        public int f5100b;

        /* renamed from: c */
        public int f5101c;

        /* renamed from: d */
        public RecyclerView f5102d;

        /* renamed from: e */
        public int f5103e;

        /* renamed from: a */
        public void m37813a() {
            this.f5099a = false;
            this.f5100b = 0;
            this.f5101c = 0;
            this.f5102d = null;
            this.f5103e = 0;
        }
    }

    /* renamed from: a */
    public void m37825a(RecyclerView recyclerView) {
        this.f5091c.add(recyclerView);
    }

    /* renamed from: b */
    public void m37819b(RecyclerView recyclerView) {
        this.f5091c.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.m39886a("RV Prefetch");
            if (!this.f5091c.isEmpty()) {
                int size = this.f5091c.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f5091c.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m37820b(TimeUnit.MILLISECONDS.toNanos(j) + this.f5093e);
                }
            }
        } finally {
            this.f5092d = 0L;
            TraceCompat.m39887a();
        }
    }

    /* renamed from: a */
    public void m37823a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f5092d == 0) {
            this.f5092d = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f5322pa.m37814b(i, i2);
    }

    /* renamed from: b */
    public void m37820b(long j) {
        m37828a();
        m37827a(j);
    }

    /* renamed from: a */
    public final void m37828a() {
        Task task;
        int size = this.f5091c.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f5091c.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f5322pa.m37815a(recyclerView, false);
                i += recyclerView.f5322pa.f5098d;
            }
        }
        this.f5094f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f5091c.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView2.f5322pa;
                int abs = Math.abs(layoutPrefetchRegistryImpl.f5095a) + Math.abs(layoutPrefetchRegistryImpl.f5096b);
                int i5 = i3;
                for (int i6 = 0; i6 < layoutPrefetchRegistryImpl.f5098d * 2; i6 += 2) {
                    if (i5 >= this.f5094f.size()) {
                        task = new Task();
                        this.f5094f.add(task);
                    } else {
                        task = this.f5094f.get(i5);
                    }
                    int i7 = layoutPrefetchRegistryImpl.f5097c[i6 + 1];
                    task.f5099a = i7 <= abs;
                    task.f5100b = abs;
                    task.f5101c = i7;
                    task.f5102d = recyclerView2;
                    task.f5103e = layoutPrefetchRegistryImpl.f5097c[i6];
                    i5++;
                }
                i3 = i5;
            }
        }
        Collections.sort(this.f5094f, f5090b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"VisibleForTests"})
    /* loaded from: classes.dex */
    public static class LayoutPrefetchRegistryImpl implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {

        /* renamed from: a */
        public int f5095a;

        /* renamed from: b */
        public int f5096b;

        /* renamed from: c */
        public int[] f5097c;

        /* renamed from: d */
        public int f5098d;

        /* renamed from: a */
        public void m37815a(RecyclerView recyclerView, boolean z) {
            this.f5098d = 0;
            int[] iArr = this.f5097c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.f5333v;
            if (recyclerView.f5331u != null && layoutManager != null && layoutManager.m37293w()) {
                if (z) {
                    if (!recyclerView.f5315m.m37938c()) {
                        layoutManager.mo37381a(recyclerView.f5331u.mo8888b(), this);
                    }
                } else if (!recyclerView.m37470p()) {
                    layoutManager.mo37126a(this.f5095a, this.f5096b, recyclerView.f5324qa, this);
                }
                int i = this.f5098d;
                if (i > layoutManager.f5367m) {
                    layoutManager.f5367m = i;
                    layoutManager.f5368n = z;
                    recyclerView.f5311k.m37235j();
                }
            }
        }

        /* renamed from: b */
        public void m37814b(int i, int i2) {
            this.f5095a = i;
            this.f5096b = i2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry
        /* renamed from: a */
        public void mo37290a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i2 >= 0) {
                int i3 = this.f5098d * 2;
                int[] iArr = this.f5097c;
                if (iArr == null) {
                    this.f5097c = new int[4];
                    Arrays.fill(this.f5097c, -1);
                } else if (i3 >= iArr.length) {
                    this.f5097c = new int[i3 * 2];
                    System.arraycopy(iArr, 0, this.f5097c, 0, iArr.length);
                }
                int[] iArr2 = this.f5097c;
                iArr2[i3] = i;
                iArr2[i3 + 1] = i2;
                this.f5098d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* renamed from: a */
        public boolean m37816a(int i) {
            if (this.f5097c != null) {
                int i2 = this.f5098d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f5097c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: a */
        public void m37817a() {
            int[] iArr = this.f5097c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5098d = 0;
        }
    }

    /* renamed from: a */
    public static boolean m37824a(RecyclerView recyclerView, int i) {
        int b = recyclerView.f5317n.m37895b();
        for (int i2 = 0; i2 < b; i2++) {
            RecyclerView.ViewHolder i3 = RecyclerView.m37484i(recyclerView.f5317n.m37887e(i2));
            if (i3.mPosition == i && !i3.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final RecyclerView.ViewHolder m37822a(RecyclerView recyclerView, int i, long j) {
        if (m37824a(recyclerView, i)) {
            return null;
        }
        RecyclerView.Recycler recycler = recyclerView.f5311k;
        try {
            recyclerView.m37460z();
            RecyclerView.ViewHolder a = recycler.m37268a(i, false, j);
            if (a != null) {
                if (!a.isBound() || a.isInvalid()) {
                    recycler.m37259a(a, false);
                } else {
                    recycler.m37254b(a.itemView);
                }
            }
            return a;
        } finally {
            recyclerView.m37531a(false);
        }
    }

    /* renamed from: a */
    public final void m37821a(@Nullable RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.f5289M && recyclerView.f5317n.m37895b() != 0) {
                recyclerView.m37583G();
            }
            LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.f5322pa;
            layoutPrefetchRegistryImpl.m37815a(recyclerView, true);
            if (layoutPrefetchRegistryImpl.f5098d != 0) {
                try {
                    TraceCompat.m39886a("RV Nested Prefetch");
                    recyclerView.f5324qa.m37204a(recyclerView.f5331u);
                    for (int i = 0; i < layoutPrefetchRegistryImpl.f5098d * 2; i += 2) {
                        m37822a(recyclerView, layoutPrefetchRegistryImpl.f5097c[i], j);
                    }
                } finally {
                    TraceCompat.m39887a();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m37826a(Task task, long j) {
        RecyclerView.ViewHolder a = m37822a(task.f5102d, task.f5103e, task.f5099a ? Long.MAX_VALUE : j);
        if (a != null && a.mNestedRecyclerView != null && a.isBound() && !a.isInvalid()) {
            m37821a(a.mNestedRecyclerView.get(), j);
        }
    }

    /* renamed from: a */
    public final void m37827a(long j) {
        for (int i = 0; i < this.f5094f.size(); i++) {
            Task task = this.f5094f.get(i);
            if (task.f5102d != null) {
                m37826a(task, j);
                task.m37813a();
            } else {
                return;
            }
        }
    }
}
