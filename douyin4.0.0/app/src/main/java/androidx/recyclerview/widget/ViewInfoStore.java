package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p032h.C0534h;
import androidx.p013b.LongSparseArray;
import androidx.p013b.SimpleArrayMap;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.aj */
/* loaded from: classes.dex */
public class ViewInfoStore {

    /* renamed from: c */
    private static final boolean f7678c = false;
    @VisibleForTesting

    /* renamed from: a */
    final SimpleArrayMap<RecyclerView.AbstractC0959t, C0984a> f7679a = new SimpleArrayMap<>();
    @VisibleForTesting

    /* renamed from: b */
    final LongSparseArray<RecyclerView.AbstractC0959t> f7680b = new LongSparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* renamed from: androidx.recyclerview.widget.aj$b */
    /* loaded from: classes.dex */
    public interface AbstractC0985b {
        /* renamed from: a */
        void mo36350a(RecyclerView.AbstractC0959t tVar);

        /* renamed from: a */
        void mo36349a(RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar, @Nullable RecyclerView.ItemAnimator.C0931c cVar2);

        /* renamed from: b */
        void mo36348b(RecyclerView.AbstractC0959t tVar, @Nullable RecyclerView.ItemAnimator.C0931c cVar, RecyclerView.ItemAnimator.C0931c cVar2);

        /* renamed from: c */
        void mo36347c(RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar, @NonNull RecyclerView.ItemAnimator.C0931c cVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36370a() {
        this.f7679a.clear();
        this.f7680b.m42250d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36365a(RecyclerView.AbstractC0959t tVar, RecyclerView.ItemAnimator.C0931c cVar) {
        C0984a aVar = this.f7679a.get(tVar);
        if (aVar == null) {
            aVar = C0984a.m36353a();
            this.f7679a.put(tVar, aVar);
        }
        aVar.f7690i = cVar;
        aVar.f7689h |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36367a(RecyclerView.AbstractC0959t tVar) {
        C0984a aVar = this.f7679a.get(tVar);
        return (aVar == null || (aVar.f7689h & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public RecyclerView.ItemAnimator.C0931c m36362b(RecyclerView.AbstractC0959t tVar) {
        return m36366a(tVar, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: c */
    public RecyclerView.ItemAnimator.C0931c m36360c(RecyclerView.AbstractC0959t tVar) {
        return m36366a(tVar, 8);
    }

    /* renamed from: a */
    private RecyclerView.ItemAnimator.C0931c m36366a(RecyclerView.AbstractC0959t tVar, int i) {
        C0984a c;
        RecyclerView.ItemAnimator.C0931c cVar;
        int a = this.f7679a.m42205a(tVar);
        if (a < 0 || (c = this.f7679a.m42199c(a)) == null || (c.f7689h & i) == 0) {
            return null;
        }
        c.f7689h &= ~i;
        if (i == 4) {
            cVar = c.f7690i;
        } else if (i == 8) {
            cVar = c.f7691j;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((c.f7689h & 12) == 0) {
            this.f7679a.mo27354d(a);
            C0984a.m36352a(c);
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36368a(long j, RecyclerView.AbstractC0959t tVar) {
        this.f7680b.m42248d(j, tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m36361b(RecyclerView.AbstractC0959t tVar, RecyclerView.ItemAnimator.C0931c cVar) {
        C0984a aVar = this.f7679a.get(tVar);
        if (aVar == null) {
            aVar = C0984a.m36353a();
            this.f7679a.put(tVar, aVar);
        }
        aVar.f7689h |= 2;
        aVar.f7690i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m36358d(RecyclerView.AbstractC0959t tVar) {
        C0984a aVar = this.f7679a.get(tVar);
        return (aVar == null || (aVar.f7689h & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public RecyclerView.AbstractC0959t m36369a(long j) {
        return this.f7680b.m42264a(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m36359c(RecyclerView.AbstractC0959t tVar, RecyclerView.ItemAnimator.C0931c cVar) {
        C0984a aVar = this.f7679a.get(tVar);
        if (aVar == null) {
            aVar = C0984a.m36353a();
            this.f7679a.put(tVar, aVar);
        }
        aVar.f7691j = cVar;
        aVar.f7689h |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m36357e(RecyclerView.AbstractC0959t tVar) {
        C0984a aVar = this.f7679a.get(tVar);
        if (aVar == null) {
            aVar = C0984a.m36353a();
            this.f7679a.put(tVar, aVar);
        }
        aVar.f7689h |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m36356f(RecyclerView.AbstractC0959t tVar) {
        C0984a aVar = this.f7679a.get(tVar);
        if (aVar != null) {
            aVar.f7689h &= -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36364a(AbstractC0985b bVar) {
        for (int size = this.f7679a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0959t b = this.f7679a.m42201b(size);
            C0984a d = this.f7679a.mo27354d(size);
            if ((d.f7689h & 3) == 3) {
                bVar.mo36350a(b);
            } else if ((d.f7689h & 1) != 0) {
                if (d.f7690i == null) {
                    bVar.mo36350a(b);
                } else {
                    bVar.mo36349a(b, d.f7690i, d.f7691j);
                }
            } else if ((d.f7689h & 14) == 14) {
                bVar.mo36348b(b, d.f7690i, d.f7691j);
            } else if ((d.f7689h & 12) == 12) {
                bVar.mo36347c(b, d.f7690i, d.f7691j);
            } else if ((d.f7689h & 4) != 0) {
                bVar.mo36349a(b, d.f7690i, null);
            } else if ((d.f7689h & 8) != 0) {
                bVar.mo36348b(b, d.f7690i, d.f7691j);
            } else {
                int i = d.f7689h;
            }
            C0984a.m36352a(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m36355g(RecyclerView.AbstractC0959t tVar) {
        int b = this.f7680b.m42259b() - 1;
        while (true) {
            if (b < 0) {
                break;
            } else if (tVar == this.f7680b.m42253c(b)) {
                this.f7680b.m42266a(b);
                break;
            } else {
                b--;
            }
        }
        C0984a remove = this.f7679a.remove(tVar);
        if (remove != null) {
            C0984a.m36352a(remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m36363b() {
        C0984a.m36351b();
    }

    /* renamed from: h */
    public void m36354h(RecyclerView.AbstractC0959t tVar) {
        m36356f(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* renamed from: androidx.recyclerview.widget.aj$a */
    /* loaded from: classes.dex */
    public static class C0984a {

        /* renamed from: a */
        static final int f7681a = 1;

        /* renamed from: b */
        static final int f7682b = 2;

        /* renamed from: c */
        static final int f7683c = 4;

        /* renamed from: d */
        static final int f7684d = 8;

        /* renamed from: e */
        static final int f7685e = 3;

        /* renamed from: f */
        static final int f7686f = 12;

        /* renamed from: g */
        static final int f7687g = 14;

        /* renamed from: k */
        static C0534h.AbstractC0535a<C0984a> f7688k = new C0534h.C0536b(20);

        /* renamed from: h */
        int f7689h;
        @Nullable

        /* renamed from: i */
        RecyclerView.ItemAnimator.C0931c f7690i;
        @Nullable

        /* renamed from: j */
        RecyclerView.ItemAnimator.C0931c f7691j;

        private C0984a() {
        }

        /* renamed from: a */
        static C0984a m36353a() {
            C0984a a = f7688k.mo27369a();
            return a == null ? new C0984a() : a;
        }

        /* renamed from: a */
        static void m36352a(C0984a aVar) {
            aVar.f7689h = 0;
            aVar.f7690i = null;
            aVar.f7691j = null;
            f7688k.mo27368a(aVar);
        }

        /* renamed from: b */
        static void m36351b() {
            do {
            } while (f7688k.mo27369a() != null);
        }
    }
}
