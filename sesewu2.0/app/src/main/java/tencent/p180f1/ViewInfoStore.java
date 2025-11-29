package tencent.p180f1;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p427n0.C3330d;
import tencent.p427n0.Pools;
import tencent.p643u.LongSparseArray;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.f1.v */
/* loaded from: classes.dex */
public class ViewInfoStore {

    /* renamed from: a */
    public final SimpleArrayMap<RecyclerView.AbstractC0155d0, C1825a> f8735a = new SimpleArrayMap<>();

    /* renamed from: b */
    public final LongSparseArray<RecyclerView.AbstractC0155d0> f8736b = new LongSparseArray<>();

    /* compiled from: ViewInfoStore.java */
    /* renamed from: tencent.f1.v$a */
    /* loaded from: classes.dex */
    public static class C1825a {

        /* renamed from: d */
        public static Pools<C1825a> f8737d = new C3330d(20);

        /* renamed from: a */
        public int f8738a;

        /* renamed from: b */
        public RecyclerView.AbstractC0163l.C0166c f8739b;

        /* renamed from: c */
        public RecyclerView.AbstractC0163l.C0166c f8740c;

        /* renamed from: a */
        public static C1825a m8751a() {
            C1825a b = f8737d.mo6910b();
            return b == null ? new C1825a() : b;
        }

        /* renamed from: b */
        public static void m8750b(C1825a aVar) {
            aVar.f8738a = 0;
            aVar.f8739b = null;
            aVar.f8740c = null;
            f8737d.mo6911a(aVar);
        }
    }

    /* compiled from: ViewInfoStore.java */
    /* renamed from: tencent.f1.v$b */
    /* loaded from: classes.dex */
    public interface AbstractC1826b {
    }

    /* renamed from: a */
    public void m8758a(RecyclerView.AbstractC0155d0 d0Var) {
        C1825a orDefault = this.f8735a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = C1825a.m8751a();
            this.f8735a.put(d0Var, orDefault);
        }
        orDefault.f8738a |= 1;
    }

    /* renamed from: b */
    public void m8757b(RecyclerView.AbstractC0155d0 d0Var, RecyclerView.AbstractC0163l.C0166c cVar) {
        C1825a orDefault = this.f8735a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = C1825a.m8751a();
            this.f8735a.put(d0Var, orDefault);
        }
        orDefault.f8740c = cVar;
        orDefault.f8738a |= 8;
    }

    /* renamed from: c */
    public void m8756c(RecyclerView.AbstractC0155d0 d0Var, RecyclerView.AbstractC0163l.C0166c cVar) {
        C1825a orDefault = this.f8735a.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = C1825a.m8751a();
            this.f8735a.put(d0Var, orDefault);
        }
        orDefault.f8739b = cVar;
        orDefault.f8738a |= 4;
    }

    /* renamed from: d */
    public boolean m8755d(RecyclerView.AbstractC0155d0 d0Var) {
        C1825a orDefault = this.f8735a.getOrDefault(d0Var, null);
        return (orDefault == null || (orDefault.f8738a & 1) == 0) ? false : true;
    }

    /* renamed from: e */
    public final RecyclerView.AbstractC0163l.C0166c m8754e(RecyclerView.AbstractC0155d0 d0Var, int i) {
        C1825a l;
        RecyclerView.AbstractC0163l.C0166c cVar;
        int e = this.f8735a.m3233e(d0Var);
        if (e >= 0 && (l = this.f8735a.m3226l(e)) != null) {
            int i2 = l.f8738a;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                l.f8738a = i3;
                if (i == 4) {
                    cVar = l.f8739b;
                } else if (i == 8) {
                    cVar = l.f8740c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.f8735a.mo3228j(e);
                    C1825a.m8750b(l);
                }
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m8753f(RecyclerView.AbstractC0155d0 d0Var) {
        C1825a orDefault = this.f8735a.getOrDefault(d0Var, null);
        if (orDefault != null) {
            orDefault.f8738a &= -2;
        }
    }

    /* renamed from: g */
    public void m8752g(RecyclerView.AbstractC0155d0 d0Var) {
        int k = this.f8736b.m3256k() - 1;
        while (true) {
            if (k < 0) {
                break;
            } else if (d0Var == this.f8736b.m3255l(k)) {
                LongSparseArray<RecyclerView.AbstractC0155d0> eVar = this.f8736b;
                Object[] objArr = eVar.f20907c;
                Object obj = objArr[k];
                Object obj2 = LongSparseArray.f20904e;
                if (obj != obj2) {
                    objArr[k] = obj2;
                    eVar.f20905a = true;
                }
            } else {
                k--;
            }
        }
        C1825a remove = this.f8735a.remove(d0Var);
        if (remove != null) {
            C1825a.m8750b(remove);
        }
    }
}
