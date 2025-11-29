package a.n;

import a.c.a.b.b;
import a.n.d;
import androidx.lifecycle.CompositeGeneratedAdaptersObserver;
import androidx.lifecycle.FullLifecycleObserverAdapter;
import androidx.lifecycle.ReflectiveGenericLifecycleObserver;
import androidx.lifecycle.SingleGeneratedAdapterObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class h extends d {

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference<g> f1154c;

    /* renamed from: a  reason: collision with root package name */
    public a.c.a.b.a<f, a> f1152a = new a.c.a.b.a<>();

    /* renamed from: d  reason: collision with root package name */
    public int f1155d = 0;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1156e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1157f = false;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<d.b> f1158g = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public d.b f1153b = d.b.INITIALIZED;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public d.b f1159a;

        /* renamed from: b  reason: collision with root package name */
        public e f1160b;

        public a(f fVar, d.b bVar) {
            e eVar;
            Map<Class, Integer> map = j.f1161a;
            boolean z = fVar instanceof e;
            boolean z2 = fVar instanceof b;
            if (z && z2) {
                eVar = new FullLifecycleObserverAdapter((b) fVar, (e) fVar);
            } else if (z2) {
                eVar = new FullLifecycleObserverAdapter((b) fVar, null);
            } else if (z) {
                eVar = (e) fVar;
            } else {
                Class<?> cls = fVar.getClass();
                if (j.c(cls) == 2) {
                    List<Constructor<? extends c>> list = j.f1162b.get(cls);
                    if (list.size() == 1) {
                        eVar = new SingleGeneratedAdapterObserver(j.a(list.get(0), fVar));
                    } else {
                        c[] cVarArr = new c[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            cVarArr[i] = j.a(list.get(i), fVar);
                        }
                        eVar = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    eVar = new ReflectiveGenericLifecycleObserver(fVar);
                }
            }
            this.f1160b = eVar;
            this.f1159a = bVar;
        }

        public void a(g gVar, d.a aVar) {
            d.b c2 = h.c(aVar);
            this.f1159a = h.e(this.f1159a, c2);
            this.f1160b.d(gVar, aVar);
            this.f1159a = c2;
        }
    }

    public h(g gVar) {
        this.f1154c = new WeakReference<>(gVar);
    }

    public static d.b c(d.a aVar) {
        int ordinal = aVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return d.b.RESUMED;
                }
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return d.b.DESTROYED;
                        }
                        throw new IllegalArgumentException("Unexpected event value " + aVar);
                    }
                }
            }
            return d.b.STARTED;
        }
        return d.b.CREATED;
    }

    public static d.b e(d.b bVar, d.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    public static d.a i(d.b bVar) {
        int ordinal = bVar.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return d.a.ON_CREATE;
        }
        if (ordinal == 2) {
            return d.a.ON_START;
        }
        if (ordinal == 3) {
            return d.a.ON_RESUME;
        }
        if (ordinal != 4) {
            throw new IllegalArgumentException("Unexpected state value " + bVar);
        }
        throw new IllegalArgumentException();
    }

    @Override // a.n.d
    public void a(f fVar) {
        g gVar;
        d.b bVar = this.f1153b;
        d.b bVar2 = d.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = d.b.INITIALIZED;
        }
        a aVar = new a(fVar, bVar2);
        if (this.f1152a.e(fVar, aVar) == null && (gVar = this.f1154c.get()) != null) {
            boolean z = this.f1155d != 0 || this.f1156e;
            d.b b2 = b(fVar);
            this.f1155d++;
            while (aVar.f1159a.compareTo(b2) < 0 && this.f1152a.f526f.containsKey(fVar)) {
                this.f1158g.add(aVar.f1159a);
                aVar.a(gVar, i(aVar.f1159a));
                g();
                b2 = b(fVar);
            }
            if (!z) {
                h();
            }
            this.f1155d--;
        }
    }

    public final d.b b(f fVar) {
        a.c.a.b.a<f, a> aVar = this.f1152a;
        d.b bVar = null;
        b.c<f, a> cVar = aVar.f526f.containsKey(fVar) ? aVar.f526f.get(fVar).f534e : null;
        d.b bVar2 = cVar != null ? cVar.f532c.f1159a : null;
        if (!this.f1158g.isEmpty()) {
            ArrayList<d.b> arrayList = this.f1158g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return e(e(this.f1153b, bVar2), bVar);
    }

    public void d(d.a aVar) {
        f(c(aVar));
    }

    public final void f(d.b bVar) {
        if (this.f1153b != bVar) {
            this.f1153b = bVar;
            if (this.f1156e || this.f1155d != 0) {
                this.f1157f = true;
                return;
            }
            this.f1156e = true;
            h();
            this.f1156e = false;
        }
    }

    public final void g() {
        ArrayList<d.b> arrayList = this.f1158g;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0132 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.n.h.h():void");
    }
}
