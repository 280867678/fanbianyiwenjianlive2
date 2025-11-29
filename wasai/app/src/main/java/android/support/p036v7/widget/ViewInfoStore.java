package android.support.p036v7.widget;

import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.p033f.C0357k;
import android.support.p025v4.p033f.LongSparseArray;
import android.support.p036v7.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.bx */
/* loaded from: classes.dex */
public class ViewInfoStore {

    /* renamed from: a */
    final ArrayMap<RecyclerView.AbstractC0681x, C0774a> f4185a = new ArrayMap<>();

    /* renamed from: b */
    final LongSparseArray<RecyclerView.AbstractC0681x> f4186b = new LongSparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* renamed from: android.support.v7.widget.bx$b */
    /* loaded from: classes.dex */
    public interface AbstractC0775b {
        /* renamed from: a */
        void mo21897a(RecyclerView.AbstractC0681x xVar);

        /* renamed from: a */
        void mo21896a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2);

        /* renamed from: b */
        void mo21895b(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2);

        /* renamed from: c */
        void mo21894c(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar, RecyclerView.AbstractC0652f.C0655c cVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21917a() {
        this.f4185a.clear();
        this.f4186b.m24301c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21912a(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar) {
        C0774a aVar = this.f4185a.get(xVar);
        if (aVar == null) {
            aVar = C0774a.m21900a();
            this.f4185a.put(xVar, aVar);
        }
        aVar.f4189b = cVar;
        aVar.f4188a |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21914a(RecyclerView.AbstractC0681x xVar) {
        C0774a aVar = this.f4185a.get(xVar);
        return (aVar == null || (aVar.f4188a & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public RecyclerView.AbstractC0652f.C0655c m21909b(RecyclerView.AbstractC0681x xVar) {
        return m21913a(xVar, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public RecyclerView.AbstractC0652f.C0655c m21907c(RecyclerView.AbstractC0681x xVar) {
        return m21913a(xVar, 8);
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0652f.C0655c m21913a(RecyclerView.AbstractC0681x xVar, int i) {
        C0774a c;
        RecyclerView.AbstractC0652f.C0655c cVar;
        int a = this.f4185a.m24261a(xVar);
        if (a < 0 || (c = this.f4185a.m24255c(a)) == null || (c.f4188a & i) == 0) {
            return null;
        }
        c.f4188a &= ~i;
        if (i == 4) {
            cVar = c.f4189b;
        } else if (i == 8) {
            cVar = c.f4190c;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((c.f4188a & 12) == 0) {
            this.f4185a.mo11235d(a);
            C0774a.m21899a(c);
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21915a(long j, RecyclerView.AbstractC0681x xVar) {
        this.f4186b.m24302b(j, xVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21908b(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar) {
        C0774a aVar = this.f4185a.get(xVar);
        if (aVar == null) {
            aVar = C0774a.m21900a();
            this.f4185a.put(xVar, aVar);
        }
        aVar.f4188a |= 2;
        aVar.f4189b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m21905d(RecyclerView.AbstractC0681x xVar) {
        C0774a aVar = this.f4185a.get(xVar);
        return (aVar == null || (aVar.f4188a & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public RecyclerView.AbstractC0681x m21916a(long j) {
        return this.f4186b.m24307a(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m21906c(RecyclerView.AbstractC0681x xVar, RecyclerView.AbstractC0652f.C0655c cVar) {
        C0774a aVar = this.f4185a.get(xVar);
        if (aVar == null) {
            aVar = C0774a.m21900a();
            this.f4185a.put(xVar, aVar);
        }
        aVar.f4190c = cVar;
        aVar.f4188a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m21904e(RecyclerView.AbstractC0681x xVar) {
        C0774a aVar = this.f4185a.get(xVar);
        if (aVar == null) {
            aVar = C0774a.m21900a();
            this.f4185a.put(xVar, aVar);
        }
        aVar.f4188a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m21903f(RecyclerView.AbstractC0681x xVar) {
        C0774a aVar = this.f4185a.get(xVar);
        if (aVar != null) {
            aVar.f4188a &= -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21911a(AbstractC0775b bVar) {
        for (int size = this.f4185a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0681x b = this.f4185a.m24257b(size);
            C0774a d = this.f4185a.mo11235d(size);
            if ((d.f4188a & 3) == 3) {
                bVar.mo21897a(b);
            } else if ((d.f4188a & 1) != 0) {
                if (d.f4189b == null) {
                    bVar.mo21897a(b);
                } else {
                    bVar.mo21896a(b, d.f4189b, d.f4190c);
                }
            } else if ((d.f4188a & 14) == 14) {
                bVar.mo21895b(b, d.f4189b, d.f4190c);
            } else if ((d.f4188a & 12) == 12) {
                bVar.mo21894c(b, d.f4189b, d.f4190c);
            } else if ((d.f4188a & 4) != 0) {
                bVar.mo21896a(b, d.f4189b, null);
            } else if ((d.f4188a & 8) != 0) {
                bVar.mo21895b(b, d.f4189b, d.f4190c);
            } else {
                int i = d.f4188a;
            }
            C0774a.m21899a(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m21902g(RecyclerView.AbstractC0681x xVar) {
        int b = this.f4186b.m24305b() - 1;
        while (true) {
            if (b < 0) {
                break;
            } else if (xVar == this.f4186b.m24300c(b)) {
                this.f4186b.m24308a(b);
                break;
            } else {
                b--;
            }
        }
        C0774a remove = this.f4185a.remove(xVar);
        if (remove != null) {
            C0774a.m21899a(remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21910b() {
        C0774a.m21898b();
    }

    /* renamed from: h */
    public void m21901h(RecyclerView.AbstractC0681x xVar) {
        m21903f(xVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* renamed from: android.support.v7.widget.bx$a */
    /* loaded from: classes.dex */
    public static class C0774a {

        /* renamed from: d */
        static C0357k.AbstractC0358a<C0774a> f4187d = new C0357k.C0359b(20);

        /* renamed from: a */
        int f4188a;

        /* renamed from: b */
        RecyclerView.AbstractC0652f.C0655c f4189b;

        /* renamed from: c */
        RecyclerView.AbstractC0652f.C0655c f4190c;

        private C0774a() {
        }

        /* renamed from: a */
        static C0774a m21900a() {
            C0774a a = f4187d.mo11247a();
            return a == null ? new C0774a() : a;
        }

        /* renamed from: a */
        static void m21899a(C0774a aVar) {
            aVar.f4188a = 0;
            aVar.f4189b = null;
            aVar.f4190c = null;
            f4187d.mo11246a(aVar);
        }

        /* renamed from: b */
        static void m21898b() {
            do {
            } while (f4187d.mo11247a() != null);
        }
    }
}
