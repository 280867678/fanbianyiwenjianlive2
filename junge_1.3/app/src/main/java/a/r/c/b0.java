package a.r.c;

import a.e.e;
import a.e.h;
import a.h.i.c;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    public final h<RecyclerView.z, a> f1269a = new h<>();

    /* renamed from: b  reason: collision with root package name */
    public final e<RecyclerView.z> f1270b = new e<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        public static c<a> f1271d = new c<>(20);

        /* renamed from: a  reason: collision with root package name */
        public int f1272a;

        /* renamed from: b  reason: collision with root package name */
        public RecyclerView.i.c f1273b;

        /* renamed from: c  reason: collision with root package name */
        public RecyclerView.i.c f1274c;

        public static a a() {
            a a2 = f1271d.a();
            return a2 == null ? new a() : a2;
        }

        public static void b(a aVar) {
            aVar.f1272a = 0;
            aVar.f1273b = null;
            aVar.f1274c = null;
            f1271d.b(aVar);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    public void a(RecyclerView.z zVar) {
        a orDefault = this.f1269a.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1269a.put(zVar, orDefault);
        }
        orDefault.f1272a |= 1;
    }

    public void b(RecyclerView.z zVar, RecyclerView.i.c cVar) {
        a orDefault = this.f1269a.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1269a.put(zVar, orDefault);
        }
        orDefault.f1274c = cVar;
        orDefault.f1272a |= 8;
    }

    public void c(RecyclerView.z zVar, RecyclerView.i.c cVar) {
        a orDefault = this.f1269a.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1269a.put(zVar, orDefault);
        }
        orDefault.f1273b = cVar;
        orDefault.f1272a |= 4;
    }

    public boolean d(RecyclerView.z zVar) {
        a orDefault = this.f1269a.getOrDefault(zVar, null);
        return (orDefault == null || (orDefault.f1272a & 1) == 0) ? false : true;
    }

    public final RecyclerView.i.c e(RecyclerView.z zVar, int i) {
        a k;
        RecyclerView.i.c cVar;
        int e2 = this.f1269a.e(zVar);
        if (e2 >= 0 && (k = this.f1269a.k(e2)) != null) {
            int i2 = k.f1272a;
            if ((i2 & i) != 0) {
                int i3 = (i ^ (-1)) & i2;
                k.f1272a = i3;
                if (i == 4) {
                    cVar = k.f1273b;
                } else if (i == 8) {
                    cVar = k.f1274c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.f1269a.i(e2);
                    a.b(k);
                }
                return cVar;
            }
        }
        return null;
    }

    public void f(RecyclerView.z zVar) {
        a orDefault = this.f1269a.getOrDefault(zVar, null);
        if (orDefault != null) {
            orDefault.f1272a &= -2;
        }
    }

    public void g(RecyclerView.z zVar) {
        int h = this.f1270b.h() - 1;
        while (true) {
            if (h < 0) {
                break;
            } else if (zVar == this.f1270b.i(h)) {
                e<RecyclerView.z> eVar = this.f1270b;
                Object[] objArr = eVar.f572d;
                Object obj = objArr[h];
                Object obj2 = e.f569f;
                if (obj != obj2) {
                    objArr[h] = obj2;
                    eVar.f570b = true;
                }
            } else {
                h--;
            }
        }
        a remove = this.f1269a.remove(zVar);
        if (remove != null) {
            a.b(remove);
        }
    }
}
