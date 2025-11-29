package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p029h.C0414h;
import androidx.p013b.ArrayMap;
import androidx.p013b.LongSparseArray;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.ag */
/* loaded from: classes.dex */
public class ViewInfoStore {

    /* renamed from: c */
    private static final boolean f6405c = false;
    @VisibleForTesting

    /* renamed from: a */
    final ArrayMap<RecyclerView.AbstractC0832u, C0849a> f6406a = new ArrayMap<>();
    @VisibleForTesting

    /* renamed from: b */
    final LongSparseArray<RecyclerView.AbstractC0832u> f6407b = new LongSparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* renamed from: androidx.recyclerview.widget.ag$b */
    /* loaded from: classes.dex */
    public interface AbstractC0850b {
        /* renamed from: a */
        void mo32277a(RecyclerView.AbstractC0832u uVar);

        /* renamed from: a */
        void mo32276a(RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar, @Nullable RecyclerView.ItemAnimator.C0803c cVar2);

        /* renamed from: b */
        void mo32275b(RecyclerView.AbstractC0832u uVar, @Nullable RecyclerView.ItemAnimator.C0803c cVar, RecyclerView.ItemAnimator.C0803c cVar2);

        /* renamed from: c */
        void mo32274c(RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar, @NonNull RecyclerView.ItemAnimator.C0803c cVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32297a() {
        this.f6406a.clear();
        this.f6407b.m37328d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32292a(RecyclerView.AbstractC0832u uVar, RecyclerView.ItemAnimator.C0803c cVar) {
        C0849a aVar = this.f6406a.get(uVar);
        if (aVar == null) {
            aVar = C0849a.m32280a();
            this.f6406a.put(uVar, aVar);
        }
        aVar.f6417i = cVar;
        aVar.f6416h |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32294a(RecyclerView.AbstractC0832u uVar) {
        C0849a aVar = this.f6406a.get(uVar);
        return (aVar == null || (aVar.f6416h & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public RecyclerView.ItemAnimator.C0803c m32289b(RecyclerView.AbstractC0832u uVar) {
        return m32293a(uVar, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: c */
    public RecyclerView.ItemAnimator.C0803c m32287c(RecyclerView.AbstractC0832u uVar) {
        return m32293a(uVar, 8);
    }

    /* renamed from: a */
    private RecyclerView.ItemAnimator.C0803c m32293a(RecyclerView.AbstractC0832u uVar, int i) {
        C0849a c;
        RecyclerView.ItemAnimator.C0803c cVar;
        int a = this.f6406a.m37283a(uVar);
        if (a < 0 || (c = this.f6406a.m37277c(a)) == null || (c.f6416h & i) == 0) {
            return null;
        }
        c.f6416h &= ~i;
        if (i == 4) {
            cVar = c.f6417i;
        } else if (i == 8) {
            cVar = c.f6418j;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((c.f6416h & 12) == 0) {
            this.f6406a.mo24221d(a);
            C0849a.m32279a(c);
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32295a(long j, RecyclerView.AbstractC0832u uVar) {
        this.f6407b.m37326d(j, uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32288b(RecyclerView.AbstractC0832u uVar, RecyclerView.ItemAnimator.C0803c cVar) {
        C0849a aVar = this.f6406a.get(uVar);
        if (aVar == null) {
            aVar = C0849a.m32280a();
            this.f6406a.put(uVar, aVar);
        }
        aVar.f6416h |= 2;
        aVar.f6417i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m32285d(RecyclerView.AbstractC0832u uVar) {
        C0849a aVar = this.f6406a.get(uVar);
        return (aVar == null || (aVar.f6416h & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public RecyclerView.AbstractC0832u m32296a(long j) {
        return this.f6407b.m37342a(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m32286c(RecyclerView.AbstractC0832u uVar, RecyclerView.ItemAnimator.C0803c cVar) {
        C0849a aVar = this.f6406a.get(uVar);
        if (aVar == null) {
            aVar = C0849a.m32280a();
            this.f6406a.put(uVar, aVar);
        }
        aVar.f6418j = cVar;
        aVar.f6416h |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m32284e(RecyclerView.AbstractC0832u uVar) {
        C0849a aVar = this.f6406a.get(uVar);
        if (aVar == null) {
            aVar = C0849a.m32280a();
            this.f6406a.put(uVar, aVar);
        }
        aVar.f6416h |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m32283f(RecyclerView.AbstractC0832u uVar) {
        C0849a aVar = this.f6406a.get(uVar);
        if (aVar != null) {
            aVar.f6416h &= -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32291a(AbstractC0850b bVar) {
        for (int size = this.f6406a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0832u b = this.f6406a.m37279b(size);
            C0849a d = this.f6406a.mo24221d(size);
            if ((d.f6416h & 3) == 3) {
                bVar.mo32277a(b);
            } else if ((d.f6416h & 1) != 0) {
                if (d.f6417i == null) {
                    bVar.mo32277a(b);
                } else {
                    bVar.mo32276a(b, d.f6417i, d.f6418j);
                }
            } else if ((d.f6416h & 14) == 14) {
                bVar.mo32275b(b, d.f6417i, d.f6418j);
            } else if ((d.f6416h & 12) == 12) {
                bVar.mo32274c(b, d.f6417i, d.f6418j);
            } else if ((d.f6416h & 4) != 0) {
                bVar.mo32276a(b, d.f6417i, null);
            } else if ((d.f6416h & 8) != 0) {
                bVar.mo32275b(b, d.f6417i, d.f6418j);
            } else {
                int i = d.f6416h;
            }
            C0849a.m32279a(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m32282g(RecyclerView.AbstractC0832u uVar) {
        int b = this.f6407b.m37337b() - 1;
        while (true) {
            if (b < 0) {
                break;
            } else if (uVar == this.f6407b.m37331c(b)) {
                this.f6407b.m37344a(b);
                break;
            } else {
                b--;
            }
        }
        C0849a remove = this.f6406a.remove(uVar);
        if (remove != null) {
            C0849a.m32279a(remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32290b() {
        C0849a.m32278b();
    }

    /* renamed from: h */
    public void m32281h(RecyclerView.AbstractC0832u uVar) {
        m32283f(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* renamed from: androidx.recyclerview.widget.ag$a */
    /* loaded from: classes.dex */
    public static class C0849a {

        /* renamed from: a */
        static final int f6408a = 1;

        /* renamed from: b */
        static final int f6409b = 2;

        /* renamed from: c */
        static final int f6410c = 4;

        /* renamed from: d */
        static final int f6411d = 8;

        /* renamed from: e */
        static final int f6412e = 3;

        /* renamed from: f */
        static final int f6413f = 12;

        /* renamed from: g */
        static final int f6414g = 14;

        /* renamed from: k */
        static C0414h.AbstractC0415a<C0849a> f6415k = new C0414h.C0416b(20);

        /* renamed from: h */
        int f6416h;
        @Nullable

        /* renamed from: i */
        RecyclerView.ItemAnimator.C0803c f6417i;
        @Nullable

        /* renamed from: j */
        RecyclerView.ItemAnimator.C0803c f6418j;

        private C0849a() {
        }

        /* renamed from: a */
        static C0849a m32280a() {
            C0849a a = f6415k.mo24236a();
            return a == null ? new C0849a() : a;
        }

        /* renamed from: a */
        static void m32279a(C0849a aVar) {
            aVar.f6416h = 0;
            aVar.f6417i = null;
            aVar.f6418j = null;
            f6415k.mo24235a(aVar);
        }

        /* renamed from: b */
        static void m32278b() {
            do {
            } while (f6415k.mo24236a() != null);
        }
    }
}
