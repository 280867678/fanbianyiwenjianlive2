package master.flame.danmaku.p514a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.C19897g;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p519c.C19865c;

/* renamed from: master.flame.danmaku.a.b */
/* loaded from: classes.dex */
public class C19803b {

    /* renamed from: a */
    public static final int f60481a = 1;

    /* renamed from: b */
    public static final int f60482b = 2;

    /* renamed from: c */
    public static final int f60483c = 4;

    /* renamed from: d */
    public static final int f60484d = 8;

    /* renamed from: e */
    public static final int f60485e = 16;

    /* renamed from: f */
    public static final int f60486f = 32;

    /* renamed from: g */
    public static final int f60487g = 64;

    /* renamed from: h */
    public static final int f60488h = 128;

    /* renamed from: i */
    public static final int f60489i = 256;

    /* renamed from: j */
    public static final int f60490j = 512;

    /* renamed from: k */
    public static final String f60491k = "1010_Filter";

    /* renamed from: l */
    public static final String f60492l = "1011_Filter";

    /* renamed from: m */
    public static final String f60493m = "1012_Filter";

    /* renamed from: n */
    public static final String f60494n = "1013_Filter";

    /* renamed from: o */
    public static final String f60495o = "1014_Filter";

    /* renamed from: p */
    public static final String f60496p = "1015_Filter";

    /* renamed from: q */
    public static final String f60497q = "1016_Filter";

    /* renamed from: r */
    public static final String f60498r = "1017_Filter";

    /* renamed from: s */
    public static final String f60499s = "1018_Filter";

    /* renamed from: t */
    public static final String f60500t = "1019_Filter";

    /* renamed from: u */
    public static final String f60501u = "2000_Primary_Custom_Filter";

    /* renamed from: v */
    public final Exception f60502v = new Exception("not suuport this filter tag");

    /* renamed from: y */
    private final Map<String, AbstractC19809e<?>> f60505y = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: z */
    private final Map<String, AbstractC19809e<?>> f60506z = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: w */
    AbstractC19809e<?>[] f60503w = new AbstractC19809e[0];

    /* renamed from: x */
    AbstractC19809e<?>[] f60504x = new AbstractC19809e[0];

    /* renamed from: master.flame.danmaku.a.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19804a<T> implements AbstractC19809e<T> {
        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public void mo9279a() {
        }
    }

    /* renamed from: master.flame.danmaku.a.b$e */
    /* loaded from: classes.dex */
    public interface AbstractC19809e<T> {
        /* renamed from: a */
        void mo9279a();

        /* renamed from: a */
        void mo9271a(T t);

        /* renamed from: a */
        boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext);

        /* renamed from: b */
        void mo9269b();
    }

    /* renamed from: master.flame.danmaku.a.b$j */
    /* loaded from: classes.dex */
    public static class C19814j extends AbstractC19804a<List<Integer>> {

        /* renamed from: a */
        final List<Integer> f60521a = Collections.synchronizedList(new ArrayList());

        /* renamed from: a */
        public void m9274a(Integer num) {
            if (!this.f60521a.contains(num)) {
                this.f60521a.add(num);
            }
        }

        /* renamed from: b */
        public void m9272b(Integer num) {
            if (this.f60521a.contains(num)) {
                this.f60521a.remove(num);
            }
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f60521a.contains(Integer.valueOf(dVar.mo8812o()));
            if (z2) {
                dVar.f60877P = 1 | dVar.f60877P;
            }
            return z2;
        }

        /* renamed from: a */
        public void mo9271a(List<Integer> list) {
            mo9269b();
            if (list != null) {
                for (Integer num : list) {
                    m9274a(num);
                }
            }
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public void mo9269b() {
            this.f60521a.clear();
        }
    }

    /* renamed from: master.flame.danmaku.a.b$h */
    /* loaded from: classes.dex */
    public static class C19812h extends AbstractC19804a<Integer> {

        /* renamed from: a */
        protected int f60517a = -1;

        /* renamed from: b */
        protected AbstractC19894d f60518b = null;

        /* renamed from: c */
        private float f60519c = 1.0f;

        /* renamed from: b */
        private boolean m9277b(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            if (this.f60517a > 0 && dVar.mo8812o() == 1) {
                AbstractC19894d dVar2 = this.f60518b;
                if (dVar2 == null || dVar2.m8908f()) {
                    this.f60518b = dVar;
                } else {
                    long s = dVar.m8900s() - this.f60518b.m8900s();
                    C19897g gVar = danmakuContext.f60740t.f60817m;
                    if ((s >= 0 && gVar != null && ((float) s) < ((float) gVar.f60902a) * this.f60519c) || i > this.f60517a) {
                        return true;
                    }
                    this.f60518b = dVar;
                    return false;
                }
            }
            return false;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public synchronized boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean b;
            b = m9277b(dVar, i, i2, fVar, z, danmakuContext);
            if (b) {
                dVar.f60877P |= 2;
            }
            return b;
        }

        /* renamed from: a */
        public void mo9271a(Integer num) {
            mo9269b();
            if (num != null && num.intValue() != this.f60517a) {
                this.f60517a = num.intValue() + (num.intValue() / 5);
                this.f60519c = 1.0f / this.f60517a;
            }
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public synchronized void mo9269b() {
            this.f60518b = null;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19804a, master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public void mo9279a() {
            mo9269b();
        }
    }

    /* renamed from: master.flame.danmaku.a.b$c */
    /* loaded from: classes.dex */
    public static class C19807c extends AbstractC19804a<Object> {

        /* renamed from: a */
        long f60513a = 20;

        /* renamed from: a */
        private synchronized boolean m9283a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z) {
            if (fVar != null) {
                if (dVar.m8907g()) {
                    return C19865c.m9098a() - fVar.f60900a >= this.f60513a;
                }
            }
            return false;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean a = m9283a(dVar, i, i2, fVar, z);
            if (a) {
                dVar.f60877P |= 4;
            }
            return a;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public void mo9271a(Object obj) {
            mo9269b();
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public synchronized void mo9269b() {
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19804a, master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public void mo9279a() {
            mo9269b();
        }
    }

    /* renamed from: master.flame.danmaku.a.b$i */
    /* loaded from: classes.dex */
    public static class C19813i extends AbstractC19804a<List<Integer>> {

        /* renamed from: a */
        public List<Integer> f60520a = new ArrayList();

        /* renamed from: a */
        private void m9276a(Integer num) {
            if (!this.f60520a.contains(num)) {
                this.f60520a.add(num);
            }
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && !this.f60520a.contains(Integer.valueOf(dVar.f60890q));
            if (z2) {
                dVar.f60877P |= 8;
            }
            return z2;
        }

        /* renamed from: a */
        public void mo9271a(List<Integer> list) {
            mo9269b();
            if (list != null) {
                for (Integer num : list) {
                    m9276a(num);
                }
            }
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public void mo9269b() {
            this.f60520a.clear();
        }
    }

    /* renamed from: master.flame.danmaku.a.b$k */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19815k<T> extends AbstractC19804a<List<T>> {

        /* renamed from: a */
        public List<T> f60522a = new ArrayList();

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public abstract boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext);

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo9271a(Object obj) {
            m9270a((List) ((List) obj));
        }

        /* renamed from: b */
        private void m9268b(T t) {
            if (!this.f60522a.contains(t)) {
                this.f60522a.add(t);
            }
        }

        /* renamed from: a */
        public void m9270a(List<T> list) {
            mo9269b();
            if (list != null) {
                for (T t : list) {
                    m9268b(t);
                }
            }
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public void mo9269b() {
            this.f60522a.clear();
        }
    }

    /* renamed from: master.flame.danmaku.a.b$m */
    /* loaded from: classes.dex */
    public static class C19817m extends AbstractC19815k<Integer> {
        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19815k, master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f60522a.contains(Integer.valueOf(dVar.f60872K));
            if (z2) {
                dVar.f60877P |= 16;
            }
            return z2;
        }
    }

    /* renamed from: master.flame.danmaku.a.b$l */
    /* loaded from: classes.dex */
    public static class C19816l extends AbstractC19815k<String> {
        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19815k, master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = dVar != null && this.f60522a.contains(dVar.f60873L);
            if (z2) {
                dVar.f60877P |= 32;
            }
            return z2;
        }
    }

    /* renamed from: master.flame.danmaku.a.b$d */
    /* loaded from: classes.dex */
    public static class C19808d extends AbstractC19804a<Boolean> {

        /* renamed from: a */
        private Boolean f60514a = false;

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean z2 = this.f60514a.booleanValue() && dVar.f60874M;
            if (z2) {
                dVar.f60877P |= 64;
            }
            return z2;
        }

        /* renamed from: a */
        public void mo9271a(Boolean bool) {
            this.f60514a = bool;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public void mo9269b() {
            this.f60514a = false;
        }
    }

    /* renamed from: master.flame.danmaku.a.b$b */
    /* loaded from: classes.dex */
    public static class C19805b extends AbstractC19804a<Void> {

        /* renamed from: a */
        protected final AbstractC19903m f60507a = new C19884e(4);

        /* renamed from: b */
        protected final LinkedHashMap<String, AbstractC19894d> f60508b = new LinkedHashMap<>();

        /* renamed from: c */
        private final AbstractC19903m f60509c = new C19884e(4);

        /* renamed from: a */
        public void mo9271a(Void r1) {
        }

        /* renamed from: a */
        private final void m9285a(AbstractC19903m mVar, final long j) {
            mVar.mo8875a(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.a.b.b.1

                /* renamed from: a */
                long f60510a = C19865c.m9098a();

                /* renamed from: a */
                public int mo8721a(AbstractC19894d dVar) {
                    if (C19865c.m9098a() - this.f60510a > j) {
                        return 1;
                    }
                    return dVar.m8908f() ? 2 : 1;
                }
            });
        }

        /* renamed from: a */
        private void m9287a(LinkedHashMap<String, AbstractC19894d> linkedHashMap, int i) {
            Iterator<Map.Entry<String, AbstractC19894d>> it2 = linkedHashMap.entrySet().iterator();
            long a = C19865c.m9098a();
            while (it2.hasNext()) {
                try {
                    if (it2.next().getValue().m8908f()) {
                        it2.remove();
                        if (C19865c.m9098a() - a > i) {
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
        public synchronized boolean m9286a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z) {
            m9285a(this.f60507a, 2L);
            m9285a(this.f60509c, 2L);
            m9287a(this.f60508b, 3);
            if (this.f60507a.mo8868c(dVar) && !dVar.m8907g()) {
                return true;
            }
            if (this.f60509c.mo8868c(dVar)) {
                return false;
            }
            if (this.f60508b.containsKey(dVar.f60886m)) {
                this.f60508b.put(String.valueOf(dVar.f60886m), dVar);
                this.f60507a.mo8871b(dVar);
                this.f60507a.mo8876a(dVar);
                return true;
            }
            this.f60508b.put(String.valueOf(dVar.f60886m), dVar);
            this.f60509c.mo8876a(dVar);
            return false;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            boolean a = m9286a(dVar, i, i2, fVar, z);
            if (a) {
                dVar.f60877P |= 128;
            }
            return a;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public synchronized void mo9269b() {
            this.f60509c.mo8873b();
            this.f60507a.mo8873b();
            this.f60508b.clear();
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19804a, master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public void mo9279a() {
            mo9269b();
        }
    }

    /* renamed from: master.flame.danmaku.a.b$f */
    /* loaded from: classes.dex */
    public static class C19810f extends AbstractC19804a<Map<Integer, Integer>> {

        /* renamed from: a */
        private Map<Integer, Integer> f60515a;

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Integer> map = this.f60515a;
            boolean z2 = false;
            if (map != null) {
                Integer num = map.get(Integer.valueOf(dVar.mo8812o()));
                if (num != null && i >= num.intValue()) {
                    z2 = true;
                }
                if (z2) {
                    dVar.f60877P |= 256;
                }
            }
            return z2;
        }

        /* renamed from: a */
        public void mo9271a(Map<Integer, Integer> map) {
            this.f60515a = map;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public void mo9269b() {
            this.f60515a = null;
        }
    }

    /* renamed from: master.flame.danmaku.a.b$g */
    /* loaded from: classes.dex */
    public static class C19811g extends AbstractC19804a<Map<Integer, Boolean>> {

        /* renamed from: a */
        private Map<Integer, Boolean> f60516a;

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: a */
        public boolean mo9267a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
            Map<Integer, Boolean> map = this.f60516a;
            boolean z2 = false;
            if (map != null) {
                Boolean bool = map.get(Integer.valueOf(dVar.mo8812o()));
                if (bool != null && bool.booleanValue() && z) {
                    z2 = true;
                }
                if (z2) {
                    dVar.f60877P |= 512;
                }
            }
            return z2;
        }

        /* renamed from: a */
        public void mo9271a(Map<Integer, Boolean> map) {
            this.f60516a = map;
        }

        @Override // master.flame.danmaku.p514a.C19803b.AbstractC19809e
        /* renamed from: b */
        public void mo9269b() {
            this.f60516a = null;
        }
    }

    /* renamed from: a */
    public void m9298a(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
        AbstractC19809e<?>[] eVarArr;
        for (AbstractC19809e<?> eVar : this.f60503w) {
            if (eVar != null) {
                boolean a = eVar.mo9267a(dVar, i, i2, fVar, z, danmakuContext);
                dVar.f60878Q = danmakuContext.f60738r.f60913c;
                if (a) {
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public boolean m9293b(AbstractC19894d dVar, int i, int i2, C19896f fVar, boolean z, DanmakuContext danmakuContext) {
        AbstractC19809e<?>[] eVarArr;
        for (AbstractC19809e<?> eVar : this.f60504x) {
            if (eVar != null) {
                boolean a = eVar.mo9267a(dVar, i, i2, fVar, z, danmakuContext);
                dVar.f60878Q = danmakuContext.f60738r.f60913c;
                if (a) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public AbstractC19809e<?> m9301a(String str) {
        return m9300a(str, true);
    }

    /* renamed from: a */
    public AbstractC19809e<?> m9300a(String str, boolean z) {
        AbstractC19809e<?> eVar = (z ? this.f60505y : this.f60506z).get(str);
        return eVar == null ? m9295b(str, z) : eVar;
    }

    /* renamed from: b */
    public AbstractC19809e<?> m9296b(String str) {
        return m9295b(str, true);
    }

    /* renamed from: b */
    public AbstractC19809e<?> m9295b(String str, boolean z) {
        if (str == null) {
            m9289d();
            return null;
        }
        AbstractC19809e<?> eVar = this.f60505y.get(str);
        if (eVar == null) {
            if (f60491k.equals(str)) {
                eVar = new C19814j();
            } else if (f60492l.equals(str)) {
                eVar = new C19812h();
            } else if (f60493m.equals(str)) {
                eVar = new C19807c();
            } else if (f60494n.equals(str)) {
                eVar = new C19813i();
            } else if (f60495o.equals(str)) {
                eVar = new C19817m();
            } else if (f60496p.equals(str)) {
                eVar = new C19816l();
            } else if (f60497q.equals(str)) {
                eVar = new C19808d();
            } else if (f60498r.equals(str)) {
                eVar = new C19805b();
            } else if (f60499s.equals(str)) {
                eVar = new C19810f();
            } else if (f60500t.equals(str)) {
                eVar = new C19811g();
            }
        }
        if (eVar == null) {
            m9289d();
            return null;
        }
        eVar.mo9271a(null);
        if (z) {
            this.f60505y.put(str, eVar);
            this.f60503w = (AbstractC19809e[]) this.f60505y.values().toArray(this.f60503w);
        } else {
            this.f60506z.put(str, eVar);
            this.f60504x = (AbstractC19809e[]) this.f60506z.values().toArray(this.f60504x);
        }
        return eVar;
    }

    /* renamed from: a */
    public void m9299a(AbstractC19804a aVar) {
        Map<String, AbstractC19809e<?>> map = this.f60505y;
        map.put("2000_Primary_Custom_Filter_" + aVar.hashCode(), aVar);
        this.f60503w = (AbstractC19809e[]) this.f60505y.values().toArray(this.f60503w);
    }

    /* renamed from: c */
    public void m9291c(String str) {
        m9290c(str, true);
    }

    /* renamed from: c */
    public void m9290c(String str, boolean z) {
        AbstractC19809e<?> remove = (z ? this.f60505y : this.f60506z).remove(str);
        if (remove != null) {
            remove.mo9279a();
            if (z) {
                this.f60503w = (AbstractC19809e[]) this.f60505y.values().toArray(this.f60503w);
            } else {
                this.f60504x = (AbstractC19809e[]) this.f60506z.values().toArray(this.f60504x);
            }
        }
    }

    /* renamed from: b */
    public void m9294b(AbstractC19804a aVar) {
        Map<String, AbstractC19809e<?>> map = this.f60505y;
        map.remove("2000_Primary_Custom_Filter_" + aVar.hashCode());
        this.f60503w = (AbstractC19809e[]) this.f60505y.values().toArray(this.f60503w);
    }

    /* renamed from: a */
    public void m9302a() {
        AbstractC19809e<?>[] eVarArr;
        AbstractC19809e<?>[] eVarArr2;
        for (AbstractC19809e<?> eVar : this.f60503w) {
            if (eVar != null) {
                eVar.mo9279a();
            }
        }
        for (AbstractC19809e<?> eVar2 : this.f60504x) {
            if (eVar2 != null) {
                eVar2.mo9279a();
            }
        }
    }

    /* renamed from: b */
    public void m9297b() {
        AbstractC19809e<?>[] eVarArr;
        AbstractC19809e<?>[] eVarArr2;
        for (AbstractC19809e<?> eVar : this.f60503w) {
            if (eVar != null) {
                eVar.mo9269b();
            }
        }
        for (AbstractC19809e<?> eVar2 : this.f60504x) {
            if (eVar2 != null) {
                eVar2.mo9269b();
            }
        }
    }

    /* renamed from: c */
    public void m9292c() {
        m9302a();
        this.f60505y.clear();
        this.f60503w = new AbstractC19809e[0];
        this.f60506z.clear();
        this.f60504x = new AbstractC19809e[0];
    }

    /* renamed from: d */
    private void m9289d() {
        try {
            throw this.f60502v;
        } catch (Exception unused) {
        }
    }
}
