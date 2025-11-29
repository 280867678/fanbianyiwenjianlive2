package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.Duration;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.C5885b;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.b */
/* loaded from: classes2.dex */
public class DanmakuFilters {

    /* renamed from: a */
    public final Exception f19224a = new Exception("not suuport this filter tag");

    /* renamed from: b */
    public final Map<String, AbstractC5835e<?>> f19225b = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: c */
    public final Map<String, AbstractC5835e<?>> f19226c = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: d */
    public AbstractC5835e<?>[] f19227d = new AbstractC5835e[0];

    /* renamed from: e */
    public AbstractC5835e<?>[] f19228e = new AbstractC5835e[0];

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5830a<T> implements AbstractC5835e<T> {
        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        public void clear() {
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$b */
    /* loaded from: classes2.dex */
    public static class C5831b extends AbstractC5830a<Void> {

        /* renamed from: a */
        public final IDanmakus f19229a = new Danmakus(4);

        /* renamed from: b */
        public final LinkedHashMap<String, BaseDanmaku> f19230b = new LinkedHashMap<>();

        /* renamed from: c */
        public final IDanmakus f19231c = new Danmakus(4);

        /* compiled from: DanmakuFilters.java */
        /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$b$a */
        /* loaded from: classes2.dex */
        public class C5832a extends IDanmakus.AbstractC5860c<BaseDanmaku> {

            /* renamed from: a */
            public long f19232a = C5885b.m2236a();

            /* renamed from: b */
            public final /* synthetic */ long f19233b;

            public C5832a(C5831b bVar, long j) {
                this.f19233b = j;
            }

            /* renamed from: a */
            public int mo2219a(BaseDanmaku dVar) {
                if (C5885b.m2236a() - this.f19232a > this.f19233b) {
                    return 1;
                }
                return dVar.m2452t() ? 2 : 1;
            }
        }

        /* renamed from: a */
        public void mo2586a(Void r1) {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5830a, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        public void clear() {
            m2607a();
        }

        /* renamed from: a */
        public final void m2605a(IDanmakus lVar, long j) {
            lVar.mo2330b(new C5832a(this, j));
        }

        /* renamed from: a */
        public final void m2603a(LinkedHashMap<String, BaseDanmaku> linkedHashMap, int i) {
            Iterator<Map.Entry<String, BaseDanmaku>> it = linkedHashMap.entrySet().iterator();
            long a = C5885b.m2236a();
            while (it.hasNext()) {
                try {
                    if (it.next().getValue().m2452t()) {
                        it.remove();
                        if (C5885b.m2236a() - a > i) {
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

        /* renamed from: a */
        public synchronized boolean m2606a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z) {
            m2605a(this.f19229a, 2L);
            m2605a(this.f19231c, 2L);
            m2603a(this.f19230b, 3);
            if (this.f19229a.mo2331b(dVar) && !dVar.m2454q()) {
                return true;
            }
            if (this.f19231c.mo2331b(dVar)) {
                return false;
            }
            if (this.f19230b.containsKey(dVar.f19324c)) {
                this.f19230b.put(String.valueOf(dVar.f19324c), dVar);
                this.f19229a.mo2337a(dVar);
                this.f19229a.mo2327c(dVar);
                return true;
            }
            this.f19230b.put(String.valueOf(dVar.f19324c), dVar);
            this.f19231c.mo2327c(dVar);
            return false;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean a = m2606a(dVar, i, i2, fVar, z);
            if (a) {
                dVar.f19317F |= 128;
            }
            return a;
        }

        /* renamed from: a */
        public synchronized void m2607a() {
            this.f19231c.clear();
            this.f19229a.clear();
            this.f19230b.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$d */
    /* loaded from: classes2.dex */
    public static class C5834d extends AbstractC5830a<Boolean> {

        /* renamed from: a */
        public Boolean f19235a = false;

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = this.f19235a.booleanValue() && dVar.f19314C;
            if (z2) {
                dVar.f19317F |= 64;
            }
            return z2;
        }

        /* renamed from: a */
        public void mo2586a(Boolean bool) {
            this.f19235a = bool;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$e */
    /* loaded from: classes2.dex */
    public interface AbstractC5835e<T> {
        /* renamed from: a */
        void mo2586a(T t);

        /* renamed from: a */
        boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext);

        void clear();
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$f */
    /* loaded from: classes2.dex */
    public static class C5836f extends AbstractC5830a<Map<Integer, Integer>> {

        /* renamed from: a */
        public Map<Integer, Integer> f19236a;

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Integer> map = this.f19236a;
            boolean z2 = false;
            if (map != null) {
                Integer num = map.get(Integer.valueOf(dVar.mo2420k()));
                if (num != null && i >= num.intValue()) {
                    z2 = true;
                }
                if (z2) {
                    dVar.f19317F |= 256;
                }
            }
            return z2;
        }

        /* renamed from: a */
        public void mo2586a(Map<Integer, Integer> map) {
            this.f19236a = map;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$g */
    /* loaded from: classes2.dex */
    public static class C5837g extends AbstractC5830a<Map<Integer, Boolean>> {

        /* renamed from: a */
        public Map<Integer, Boolean> f19237a;

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Boolean> map = this.f19237a;
            boolean z2 = false;
            if (map != null) {
                Boolean bool = map.get(Integer.valueOf(dVar.mo2420k()));
                if (bool != null && bool.booleanValue() && z) {
                    z2 = true;
                }
                if (z2) {
                    dVar.f19317F |= 512;
                }
            }
            return z2;
        }

        /* renamed from: a */
        public void mo2586a(Map<Integer, Boolean> map) {
            this.f19237a = map;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$h */
    /* loaded from: classes2.dex */
    public static class C5838h extends AbstractC5830a<Integer> {

        /* renamed from: a */
        public int f19238a = -1;

        /* renamed from: b */
        public BaseDanmaku f19239b = null;

        /* renamed from: c */
        public float f19240c = 1.0f;

        /* renamed from: b */
        public final boolean m2594b(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            if (this.f19238a > 0 && dVar.mo2420k() == 1) {
                BaseDanmaku dVar2 = this.f19239b;
                if (dVar2 == null || dVar2.m2452t()) {
                    this.f19239b = dVar;
                } else {
                    long a = dVar.m2474a() - this.f19239b.m2474a();
                    Duration gVar = danmakuContext.f8466o.f19463g;
                    if ((a >= 0 && gVar != null && ((float) a) < ((float) gVar.f19352d) * this.f19240c) || i > this.f19238a) {
                        return true;
                    }
                    this.f19239b = dVar;
                    return false;
                }
            }
            return false;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5830a, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        public void clear() {
            m2596a();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public synchronized boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean b;
            b = m2594b(dVar, i, i2, fVar, z, danmakuContext);
            if (b) {
                dVar.f19317F |= 2;
            }
            return b;
        }

        /* renamed from: a */
        public void mo2586a(Integer num) {
            m2596a();
            if (num != null && num.intValue() != this.f19238a) {
                this.f19238a = num.intValue() + (num.intValue() / 5);
                this.f19240c = 1.0f / this.f19238a;
            }
        }

        /* renamed from: a */
        public synchronized void m2596a() {
            this.f19239b = null;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$i */
    /* loaded from: classes2.dex */
    public static class C5839i extends AbstractC5830a<List<Integer>> {

        /* renamed from: a */
        public List<Integer> f19241a = new ArrayList();

        /* renamed from: a */
        public final void m2592a(Integer num) {
            if (!this.f19241a.contains(num)) {
                this.f19241a.add(num);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && !this.f19241a.contains(Integer.valueOf(dVar.f19327f));
            if (z2) {
                dVar.f19317F |= 8;
            }
            return z2;
        }

        /* renamed from: a */
        public void mo2586a(List<Integer> list) {
            m2593a();
            if (list != null) {
                for (Integer num : list) {
                    m2592a(num);
                }
            }
        }

        /* renamed from: a */
        public void m2593a() {
            this.f19241a.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$j */
    /* loaded from: classes2.dex */
    public static class C5840j extends AbstractC5830a<List<Integer>> {

        /* renamed from: a */
        public final List<Integer> f19242a = Collections.synchronizedList(new ArrayList());

        /* renamed from: a */
        public void m2589a(Integer num) {
            if (!this.f19242a.contains(num)) {
                this.f19242a.add(num);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f19242a.contains(Integer.valueOf(dVar.mo2420k()));
            if (z2) {
                dVar.f19317F = 1 | dVar.f19317F;
            }
            return z2;
        }

        /* renamed from: a */
        public void mo2586a(List<Integer> list) {
            m2590a();
            if (list != null) {
                for (Integer num : list) {
                    m2589a(num);
                }
            }
        }

        /* renamed from: a */
        public void m2590a() {
            this.f19242a.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$k */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5841k<T> extends AbstractC5830a<List<T>> {

        /* renamed from: a */
        public List<T> f19243a = new ArrayList();

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo2586a(Object obj) {
            m2585a((List) ((List) obj));
        }

        /* renamed from: b */
        public final void m2584b(T t) {
            if (!this.f19243a.contains(t)) {
                this.f19243a.add(t);
            }
        }

        /* renamed from: a */
        public void m2585a(List<T> list) {
            m2587a();
            if (list != null) {
                for (T t : list) {
                    m2584b(t);
                }
            }
        }

        /* renamed from: a */
        public void m2587a() {
            this.f19243a.clear();
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$l */
    /* loaded from: classes2.dex */
    public static class C5842l extends AbstractC5841k<String> {
        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f19243a.contains(dVar.f19313B);
            if (z2) {
                dVar.f19317F |= 32;
            }
            return z2;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$m */
    /* loaded from: classes2.dex */
    public static class C5843m extends AbstractC5841k<Integer> {
        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f19243a.contains(Integer.valueOf(dVar.f19312A));
            if (z2) {
                dVar.f19317F |= 16;
            }
            return z2;
        }
    }

    /* renamed from: a */
    public void m2615a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
        AbstractC5835e<?>[] eVarArr;
        for (AbstractC5835e<?> eVar : this.f19227d) {
            if (eVar != null) {
                boolean a = eVar.mo2583a(dVar, i, i2, fVar, z, danmakuContext);
                dVar.f19318G = danmakuContext.f8464m.f19361c;
                if (a) {
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public boolean m2611b(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
        AbstractC5835e<?>[] eVarArr;
        for (AbstractC5835e<?> eVar : this.f19228e) {
            if (eVar != null) {
                boolean a = eVar.mo2583a(dVar, i, i2, fVar, z, danmakuContext);
                dVar.f19318G = danmakuContext.f8464m.f19361c;
                if (a) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m2608c(String str, boolean z) {
        AbstractC5835e<?> remove = (z ? this.f19225b : this.f19226c).remove(str);
        if (remove != null) {
            remove.clear();
            if (z) {
                this.f19227d = (AbstractC5835e[]) this.f19225b.values().toArray(this.f19227d);
            } else {
                this.f19228e = (AbstractC5835e[]) this.f19226c.values().toArray(this.f19228e);
            }
        }
    }

    /* renamed from: a */
    public AbstractC5835e<?> m2613a(String str, boolean z) {
        AbstractC5835e<?> eVar = (z ? this.f19225b : this.f19226c).get(str);
        return eVar == null ? m2609b(str, z) : eVar;
    }

    /* renamed from: b */
    public AbstractC5835e<?> m2609b(String str, boolean z) {
        if (str == null) {
            m2612b();
            return null;
        }
        AbstractC5835e<?> eVar = this.f19225b.get(str);
        if (eVar == null) {
            if ("1010_Filter".equals(str)) {
                eVar = new C5840j();
            } else if ("1011_Filter".equals(str)) {
                eVar = new C5838h();
            } else if ("1012_Filter".equals(str)) {
                eVar = new C5833c();
            } else if ("1013_Filter".equals(str)) {
                eVar = new C5839i();
            } else if ("1014_Filter".equals(str)) {
                eVar = new C5843m();
            } else if ("1015_Filter".equals(str)) {
                eVar = new C5842l();
            } else if ("1016_Filter".equals(str)) {
                eVar = new C5834d();
            } else if ("1017_Filter".equals(str)) {
                eVar = new C5831b();
            } else if ("1018_Filter".equals(str)) {
                eVar = new C5836f();
            } else if ("1019_Filter".equals(str)) {
                eVar = new C5837g();
            }
        }
        if (eVar == null) {
            m2612b();
            return null;
        }
        eVar.mo2586a(null);
        if (z) {
            this.f19225b.put(str, eVar);
            this.f19227d = (AbstractC5835e[]) this.f19225b.values().toArray(this.f19227d);
        } else {
            this.f19226c.put(str, eVar);
            this.f19228e = (AbstractC5835e[]) this.f19226c.values().toArray(this.f19228e);
        }
        return eVar;
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.b$c */
    /* loaded from: classes2.dex */
    public static class C5833c extends AbstractC5830a<Object> {

        /* renamed from: a */
        public long f19234a = 20;

        /* renamed from: a */
        public final synchronized boolean m2600a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z) {
            if (fVar != null) {
                if (dVar.m2454q()) {
                    return C5885b.m2236a() - fVar.f19348a >= this.f19234a;
                }
            }
            return false;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5830a, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        public void clear() {
            m2601a();
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public boolean mo2583a(BaseDanmaku dVar, int i, int i2, DanmakuTimer fVar, boolean z, DanmakuContext danmakuContext) {
            boolean a = m2600a(dVar, i, i2, fVar, z);
            if (a) {
                dVar.f19317F |= 4;
            }
            return a;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.DanmakuFilters.AbstractC5835e
        /* renamed from: a */
        public void mo2586a(Object obj) {
            m2601a();
        }

        /* renamed from: a */
        public synchronized void m2601a() {
        }
    }

    /* renamed from: a */
    public AbstractC5835e<?> m2614a(String str) {
        return m2609b(str, true);
    }

    /* renamed from: a */
    public void m2616a() {
        AbstractC5835e<?>[] eVarArr;
        AbstractC5835e<?>[] eVarArr2;
        for (AbstractC5835e<?> eVar : this.f19227d) {
            if (eVar != null) {
                eVar.clear();
            }
        }
        for (AbstractC5835e<?> eVar2 : this.f19228e) {
            if (eVar2 != null) {
                eVar2.clear();
            }
        }
    }

    /* renamed from: b */
    public void m2610b(String str) {
        m2608c(str, true);
    }

    /* renamed from: b */
    public final void m2612b() {
        try {
            throw this.f19224a;
        } catch (Exception unused) {
        }
    }
}
