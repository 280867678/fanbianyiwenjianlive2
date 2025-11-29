package e.t.a.h.f.k.n.a.a.a.a;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: DanmakuFilters.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final Exception f13293a = new Exception("not suuport this filter tag");

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, e<?>> f13294b = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, e<?>> f13295c = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: d  reason: collision with root package name */
    public e<?>[] f13296d = new e[0];

    /* renamed from: e  reason: collision with root package name */
    public e<?>[] f13297e = new e[0];

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static abstract class a<T> implements e<T> {
        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public void clear() {
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0145b extends a<Void> {

        /* renamed from: a  reason: collision with root package name */
        public final e.t.a.h.f.k.n.a.a.a.b.a.l f13298a = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(4);

        /* renamed from: b  reason: collision with root package name */
        public final LinkedHashMap<String, e.t.a.h.f.k.n.a.a.a.b.a.d> f13299b = new LinkedHashMap<>();

        /* renamed from: c  reason: collision with root package name */
        public final e.t.a.h.f.k.n.a.a.a.b.a.l f13300c = new e.t.a.h.f.k.n.a.a.a.b.a.r.e(4);

        /* compiled from: DanmakuFilters.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$b$a */
        /* loaded from: classes2.dex */
        public class a extends l.c<e.t.a.h.f.k.n.a.a.a.b.a.d> {

            /* renamed from: a  reason: collision with root package name */
            public long f13301a = e.t.a.h.f.k.n.a.a.a.b.d.b.a();

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ long f13302b;

            public a(C0145b bVar, long j) {
                this.f13302b = j;
            }

            public int a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
                if (e.t.a.h.f.k.n.a.a.a.b.d.b.a() - this.f13301a > this.f13302b) {
                    return 1;
                }
                return dVar.t() ? 2 : 1;
            }
        }

        public void a(Void r1) {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.a, e.t.a.h.f.k.n.a.a.a.a.b.e
        public void clear() {
            a();
        }

        public final void a(e.t.a.h.f.k.n.a.a.a.b.a.l lVar, long j) {
            lVar.b(new a(this, j));
        }

        public final void a(LinkedHashMap<String, e.t.a.h.f.k.n.a.a.a.b.a.d> linkedHashMap, int i2) {
            Iterator<Map.Entry<String, e.t.a.h.f.k.n.a.a.a.b.a.d>> it = linkedHashMap.entrySet().iterator();
            long a2 = e.t.a.h.f.k.n.a.a.a.b.d.b.a();
            while (it.hasNext()) {
                try {
                    if (it.next().getValue().t()) {
                        it.remove();
                        if (e.t.a.h.f.k.n.a.a.a.b.d.b.a() - a2 > i2) {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }

        public synchronized boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z) {
            a(this.f13298a, 2L);
            a(this.f13300c, 2L);
            a(this.f13299b, 3);
            if (this.f13298a.b(dVar) && !dVar.q()) {
                return true;
            }
            if (this.f13300c.b(dVar)) {
                return false;
            }
            if (this.f13299b.containsKey(dVar.f13353c)) {
                this.f13299b.put(String.valueOf(dVar.f13353c), dVar);
                this.f13298a.a(dVar);
                this.f13298a.c(dVar);
                return true;
            }
            this.f13299b.put(String.valueOf(dVar.f13353c), dVar);
            this.f13300c.c(dVar);
            return false;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean a2 = a(dVar, i2, i3, fVar, z);
            if (a2) {
                dVar.F |= 128;
            }
            return a2;
        }

        public synchronized void a() {
            this.f13300c.clear();
            this.f13298a.clear();
            this.f13299b.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class d extends a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public Boolean f13304a = false;

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = this.f13304a.booleanValue() && dVar.C;
            if (z2) {
                dVar.F |= 64;
            }
            return z2;
        }

        public void a(Boolean bool) {
            this.f13304a = bool;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public interface e<T> {
        void a(T t);

        boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext);

        void clear();
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class f extends a<Map<Integer, Integer>> {

        /* renamed from: a  reason: collision with root package name */
        public Map<Integer, Integer> f13305a;

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Integer> map = this.f13305a;
            boolean z2 = false;
            if (map != null) {
                Integer num = map.get(Integer.valueOf(dVar.k()));
                if (num != null && i2 >= num.intValue()) {
                    z2 = true;
                }
                if (z2) {
                    dVar.F |= 256;
                }
            }
            return z2;
        }

        public void a(Map<Integer, Integer> map) {
            this.f13305a = map;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class g extends a<Map<Integer, Boolean>> {

        /* renamed from: a  reason: collision with root package name */
        public Map<Integer, Boolean> f13306a;

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Boolean> map = this.f13306a;
            boolean z2 = false;
            if (map != null) {
                Boolean bool = map.get(Integer.valueOf(dVar.k()));
                if (bool != null && bool.booleanValue() && z) {
                    z2 = true;
                }
                if (z2) {
                    dVar.F |= 512;
                }
            }
            return z2;
        }

        public void a(Map<Integer, Boolean> map) {
            this.f13306a = map;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class h extends a<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public int f13307a = -1;

        /* renamed from: b  reason: collision with root package name */
        public e.t.a.h.f.k.n.a.a.a.b.a.d f13308b = null;

        /* renamed from: c  reason: collision with root package name */
        public float f13309c = 1.0f;

        public final boolean b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            if (this.f13307a > 0 && dVar.k() == 1) {
                e.t.a.h.f.k.n.a.a.a.b.a.d dVar2 = this.f13308b;
                if (dVar2 == null || dVar2.t()) {
                    this.f13308b = dVar;
                } else {
                    long a2 = dVar.a() - this.f13308b.a();
                    e.t.a.h.f.k.n.a.a.a.b.a.g gVar = danmakuContext.o.f13420g;
                    if ((a2 >= 0 && gVar != null && ((float) a2) < ((float) gVar.f13364d) * this.f13309c) || i2 > this.f13307a) {
                        return true;
                    }
                    this.f13308b = dVar;
                    return false;
                }
            }
            return false;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.a, e.t.a.h.f.k.n.a.a.a.a.b.e
        public void clear() {
            a();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public synchronized boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean b2;
            b2 = b(dVar, i2, i3, fVar, z, danmakuContext);
            if (b2) {
                dVar.F |= 2;
            }
            return b2;
        }

        public void a(Integer num) {
            a();
            if (num != null && num.intValue() != this.f13307a) {
                this.f13307a = num.intValue() + (num.intValue() / 5);
                this.f13309c = 1.0f / this.f13307a;
            }
        }

        public synchronized void a() {
            this.f13308b = null;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class i extends a<List<Integer>> {

        /* renamed from: a  reason: collision with root package name */
        public List<Integer> f13310a = new ArrayList();

        public final void a(Integer num) {
            if (!this.f13310a.contains(num)) {
                this.f13310a.add(num);
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && !this.f13310a.contains(Integer.valueOf(dVar.f13356f));
            if (z2) {
                dVar.F |= 8;
            }
            return z2;
        }

        public void a(List<Integer> list) {
            a();
            if (list != null) {
                for (Integer num : list) {
                    a(num);
                }
            }
        }

        public void a() {
            this.f13310a.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class j extends a<List<Integer>> {

        /* renamed from: a  reason: collision with root package name */
        public final List<Integer> f13311a = Collections.synchronizedList(new ArrayList());

        public void a(Integer num) {
            if (!this.f13311a.contains(num)) {
                this.f13311a.add(num);
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f13311a.contains(Integer.valueOf(dVar.k()));
            if (z2) {
                dVar.F = 1 | dVar.F;
            }
            return z2;
        }

        public void a(List<Integer> list) {
            a();
            if (list != null) {
                for (Integer num : list) {
                    a(num);
                }
            }
        }

        public void a() {
            this.f13311a.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static abstract class k<T> extends a<List<T>> {

        /* renamed from: a  reason: collision with root package name */
        public List<T> f13312a = new ArrayList();

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public /* bridge */ /* synthetic */ void a(Object obj) {
            a((List) ((List) obj));
        }

        public final void b(T t) {
            if (!this.f13312a.contains(t)) {
                this.f13312a.add(t);
            }
        }

        public void a(List<T> list) {
            a();
            if (list != null) {
                for (T t : list) {
                    b(t);
                }
            }
        }

        public void a() {
            this.f13312a.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class l extends k<String> {
        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f13312a.contains(dVar.B);
            if (z2) {
                dVar.F |= 32;
            }
            return z2;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class m extends k<Integer> {
        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f13312a.contains(Integer.valueOf(dVar.A));
            if (z2) {
                dVar.F |= 16;
            }
            return z2;
        }
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
        e<?>[] eVarArr;
        for (e<?> eVar : this.f13296d) {
            if (eVar != null) {
                boolean a2 = eVar.a(dVar, i2, i3, fVar, z, danmakuContext);
                dVar.G = danmakuContext.m.f13367c;
                if (a2) {
                    return;
                }
            }
        }
    }

    public boolean b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
        e<?>[] eVarArr;
        for (e<?> eVar : this.f13297e) {
            if (eVar != null) {
                boolean a2 = eVar.a(dVar, i2, i3, fVar, z, danmakuContext);
                dVar.G = danmakuContext.m.f13367c;
                if (a2) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c(String str, boolean z) {
        e<?> remove = (z ? this.f13294b : this.f13295c).remove(str);
        if (remove != null) {
            remove.clear();
            if (z) {
                this.f13296d = (e[]) this.f13294b.values().toArray(this.f13296d);
            } else {
                this.f13297e = (e[]) this.f13295c.values().toArray(this.f13297e);
            }
        }
    }

    public e<?> a(String str, boolean z) {
        e<?> eVar = (z ? this.f13294b : this.f13295c).get(str);
        return eVar == null ? b(str, z) : eVar;
    }

    public e<?> b(String str, boolean z) {
        if (str == null) {
            b();
            return null;
        }
        e<?> eVar = this.f13294b.get(str);
        if (eVar == null) {
            if ("1010_Filter".equals(str)) {
                eVar = new j();
            } else if ("1011_Filter".equals(str)) {
                eVar = new h();
            } else if ("1012_Filter".equals(str)) {
                eVar = new c();
            } else if ("1013_Filter".equals(str)) {
                eVar = new i();
            } else if ("1014_Filter".equals(str)) {
                eVar = new m();
            } else if ("1015_Filter".equals(str)) {
                eVar = new l();
            } else if ("1016_Filter".equals(str)) {
                eVar = new d();
            } else if ("1017_Filter".equals(str)) {
                eVar = new C0145b();
            } else if ("1018_Filter".equals(str)) {
                eVar = new f();
            } else if ("1019_Filter".equals(str)) {
                eVar = new g();
            }
        }
        if (eVar == null) {
            b();
            return null;
        }
        eVar.a(null);
        if (z) {
            this.f13294b.put(str, eVar);
            this.f13296d = (e[]) this.f13294b.values().toArray(this.f13296d);
        } else {
            this.f13295c.put(str, eVar);
            this.f13297e = (e[]) this.f13295c.values().toArray(this.f13297e);
        }
        return eVar;
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes2.dex */
    public static class c extends a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public long f13303a = 20;

        public final synchronized boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z) {
            if (fVar != null) {
                if (dVar.q()) {
                    return e.t.a.h.f.k.n.a.a.a.b.d.b.a() - fVar.f13360a >= this.f13303a;
                }
            }
            return false;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.a, e.t.a.h.f.k.n.a.a.a.a.b.e
        public void clear() {
            a();
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, e.t.a.h.f.k.n.a.a.a.b.a.f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean a2 = a(dVar, i2, i3, fVar, z);
            if (a2) {
                dVar.F |= 4;
            }
            return a2;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.b.e
        public void a(Object obj) {
            a();
        }

        public synchronized void a() {
        }
    }

    public e<?> a(String str) {
        return b(str, true);
    }

    public void a() {
        e<?>[] eVarArr;
        e<?>[] eVarArr2;
        for (e<?> eVar : this.f13296d) {
            if (eVar != null) {
                eVar.clear();
            }
        }
        for (e<?> eVar2 : this.f13297e) {
            if (eVar2 != null) {
                eVar2.clear();
            }
        }
    }

    public void b(String str) {
        c(str, true);
    }

    public final void b() {
        try {
            throw this.f13293a;
        } catch (Exception unused) {
        }
    }
}
