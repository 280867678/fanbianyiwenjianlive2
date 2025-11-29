package e.a.a.c;

import e.a.a.d.b.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: DanmakuFilters.java */
/* loaded from: classes.dex */
public class b {
    public static final int FILTER_TYPE_DUPLICATE_MERGE = 128;
    public static final int FILTER_TYPE_ELAPSED_TIME = 4;
    public static final int FILTER_TYPE_MAXIMUM_LINES = 256;
    public static final int FILTER_TYPE_OVERLAPPING = 512;
    public static final int FILTER_TYPE_TEXTCOLOR = 8;
    public static final int FILTER_TYPE_TYPE = 1;
    public static final int FILTER_TYPE_USER_GUEST = 64;
    public static final int FILTER_TYPE_USER_HASH = 32;
    public static final int FILTER_TYPE_USER_ID = 16;
    public static final int FILYER_TYPE_QUANTITY = 2;
    public static final String TAG_DUPLICATE_FILTER = "1017_Filter";
    public static final String TAG_ELAPSED_TIME_FILTER = "1012_Filter";
    public static final String TAG_GUEST_FILTER = "1016_Filter";
    public static final String TAG_MAXIMUN_LINES_FILTER = "1018_Filter";
    public static final String TAG_OVERLAPPING_FILTER = "1019_Filter";
    public static final String TAG_PRIMARY_CUSTOM_FILTER = "2000_Primary_Custom_Filter";
    public static final String TAG_QUANTITY_DANMAKU_FILTER = "1011_Filter";
    public static final String TAG_TEXT_COLOR_DANMAKU_FILTER = "1013_Filter";
    public static final String TAG_TYPE_DANMAKU_FILTER = "1010_Filter";
    public static final String TAG_USER_HASH_FILTER = "1015_Filter";
    public static final String TAG_USER_ID_FILTER = "1014_Filter";

    /* renamed from: a  reason: collision with root package name */
    public final Exception f11142a = new Exception("not suuport this filter tag");

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, e<?>> f11143b = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, e<?>> f11144c = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: d  reason: collision with root package name */
    e<?>[] f11145d = new e[0];

    /* renamed from: e  reason: collision with root package name */
    e<?>[] f11146e = new e[0];

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static abstract class a<T> implements e<T> {
        @Override // e.a.a.c.b.e
        public void clear() {
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* renamed from: e.a.a.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0315b extends a<Void> {

        /* renamed from: a  reason: collision with root package name */
        protected final e.a.a.d.b.m f11147a = new e.a.a.d.b.s.f(4);

        /* renamed from: b  reason: collision with root package name */
        protected final LinkedHashMap<String, e.a.a.d.b.d> f11148b = new LinkedHashMap<>();

        /* renamed from: c  reason: collision with root package name */
        private final e.a.a.d.b.m f11149c = new e.a.a.d.b.s.f(4);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DanmakuFilters.java */
        /* renamed from: e.a.a.c.b$b$a */
        /* loaded from: classes.dex */
        public class a extends m.c<e.a.a.d.b.d> {

            /* renamed from: a  reason: collision with root package name */
            long f11150a = e.a.a.d.e.c.a();

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f11151b;

            a(long j2) {
                this.f11151b = j2;
            }

            public int a(e.a.a.d.b.d dVar) {
                if (e.a.a.d.e.c.a() - this.f11150a > this.f11151b) {
                    return 1;
                }
                return dVar.t() ? 2 : 1;
            }
        }

        public void a(Void r1) {
        }

        @Override // e.a.a.c.b.a, e.a.a.c.b.e
        public void clear() {
            reset();
        }

        @Override // e.a.a.c.b.e
        public synchronized void reset() {
            this.f11149c.clear();
            this.f11147a.clear();
            this.f11148b.clear();
        }

        private final void a(e.a.a.d.b.m mVar, long j2) {
            mVar.b(new a(j2));
        }

        private void a(LinkedHashMap<String, e.a.a.d.b.d> linkedHashMap, int i2) {
            Iterator<Map.Entry<String, e.a.a.d.b.d>> it = linkedHashMap.entrySet().iterator();
            long a2 = e.a.a.d.e.c.a();
            while (it.hasNext()) {
                try {
                    if (it.next().getValue().t()) {
                        it.remove();
                        if (e.a.a.d.e.c.a() - a2 > i2) {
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

        public synchronized boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z) {
            a(this.f11147a, 2L);
            a(this.f11149c, 2L);
            a(this.f11148b, 3);
            if (this.f11147a.c(dVar) && !dVar.q()) {
                return true;
            }
            if (this.f11149c.c(dVar)) {
                return false;
            }
            if (this.f11148b.containsKey(dVar.f11211c)) {
                this.f11148b.put(String.valueOf(dVar.f11211c), dVar);
                this.f11147a.a(dVar);
                this.f11147a.b(dVar);
                return true;
            }
            this.f11148b.put(String.valueOf(dVar.f11211c), dVar);
            this.f11149c.b(dVar);
            return false;
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean a2 = a(dVar, i2, i3, fVar, z);
            if (a2) {
                dVar.G |= b.FILTER_TYPE_DUPLICATE_MERGE;
            }
            return a2;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class d extends a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        private Boolean f11154a = false;

        @Override // e.a.a.c.b.e
        public void reset() {
            this.f11154a = false;
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean z2 = this.f11154a.booleanValue() && dVar.D;
            if (z2) {
                dVar.G |= 64;
            }
            return z2;
        }

        public void a(Boolean bool) {
            this.f11154a = bool;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public interface e<T> {
        void a(T t);

        boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2);

        void clear();

        void reset();
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class f extends a<Map<Integer, Integer>> {

        /* renamed from: a  reason: collision with root package name */
        private Map<Integer, Integer> f11155a;

        @Override // e.a.a.c.b.e
        public void reset() {
            this.f11155a = null;
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            Map<Integer, Integer> map = this.f11155a;
            boolean z2 = false;
            if (map != null) {
                Integer num = map.get(Integer.valueOf(dVar.k()));
                if (num != null && i2 >= num.intValue()) {
                    z2 = true;
                }
                if (z2) {
                    dVar.G |= 256;
                }
            }
            return z2;
        }

        public void a(Map<Integer, Integer> map) {
            this.f11155a = map;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class g extends a<Map<Integer, Boolean>> {

        /* renamed from: a  reason: collision with root package name */
        private Map<Integer, Boolean> f11156a;

        @Override // e.a.a.c.b.e
        public void reset() {
            this.f11156a = null;
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            Map<Integer, Boolean> map = this.f11156a;
            boolean z2 = false;
            if (map != null) {
                Boolean bool = map.get(Integer.valueOf(dVar.k()));
                if (bool != null && bool.booleanValue() && z) {
                    z2 = true;
                }
                if (z2) {
                    dVar.G |= b.FILTER_TYPE_OVERLAPPING;
                }
            }
            return z2;
        }

        public void a(Map<Integer, Boolean> map) {
            this.f11156a = map;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class h extends a<Integer> {

        /* renamed from: a  reason: collision with root package name */
        protected int f11157a = -1;

        /* renamed from: b  reason: collision with root package name */
        protected e.a.a.d.b.d f11158b = null;

        /* renamed from: c  reason: collision with root package name */
        private float f11159c = 1.0f;

        private boolean b(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            if (this.f11157a > 0 && dVar.k() == 1) {
                e.a.a.d.b.d dVar3 = this.f11158b;
                if (dVar3 == null || dVar3.t()) {
                    this.f11158b = dVar;
                } else {
                    long a2 = dVar.a() - this.f11158b.a();
                    e.a.a.d.b.g gVar = dVar2.A.f11296g;
                    if ((a2 >= 0 && gVar != null && ((float) a2) < ((float) gVar.f11224c) * this.f11159c) || i2 > this.f11157a) {
                        return true;
                    }
                    this.f11158b = dVar;
                    return false;
                }
            }
            return false;
        }

        @Override // e.a.a.c.b.a, e.a.a.c.b.e
        public void clear() {
            reset();
        }

        @Override // e.a.a.c.b.e
        public synchronized void reset() {
            this.f11158b = null;
        }

        @Override // e.a.a.c.b.e
        public synchronized boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean b2;
            b2 = b(dVar, i2, i3, fVar, z, dVar2);
            if (b2) {
                dVar.G |= 2;
            }
            return b2;
        }

        public void a(Integer num) {
            reset();
            if (num != null && num.intValue() != this.f11157a) {
                this.f11157a = num.intValue() + (num.intValue() / 5);
                this.f11159c = 1.0f / this.f11157a;
            }
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class i extends a<List<Integer>> {

        /* renamed from: a  reason: collision with root package name */
        public List<Integer> f11160a = new ArrayList();

        @Override // e.a.a.c.b.e
        public void reset() {
            this.f11160a.clear();
        }

        private void a(Integer num) {
            if (!this.f11160a.contains(num)) {
                this.f11160a.add(num);
            }
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean z2 = dVar != null && !this.f11160a.contains(Integer.valueOf(dVar.f11215g));
            if (z2) {
                dVar.G |= 8;
            }
            return z2;
        }

        public void a(List<Integer> list) {
            reset();
            if (list != null) {
                for (Integer num : list) {
                    a(num);
                }
            }
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class j extends a<List<Integer>> {

        /* renamed from: a  reason: collision with root package name */
        final List<Integer> f11161a = Collections.synchronizedList(new ArrayList());

        public void b(Integer num) {
            if (!this.f11161a.contains(num)) {
                this.f11161a.add(num);
            }
        }

        @Override // e.a.a.c.b.e
        public void reset() {
            this.f11161a.clear();
        }

        public void a(Integer num) {
            if (this.f11161a.contains(num)) {
                this.f11161a.remove(num);
            }
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean z2 = dVar != null && this.f11161a.contains(Integer.valueOf(dVar.k()));
            if (z2) {
                dVar.G = 1 | dVar.G;
            }
            return z2;
        }

        public void a(List<Integer> list) {
            reset();
            if (list != null) {
                for (Integer num : list) {
                    b(num);
                }
            }
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static abstract class k<T> extends a<List<T>> {

        /* renamed from: a  reason: collision with root package name */
        public List<T> f11162a = new ArrayList();

        private void b(T t) {
            if (!this.f11162a.contains(t)) {
                this.f11162a.add(t);
            }
        }

        @Override // e.a.a.c.b.e
        public /* bridge */ /* synthetic */ void a(Object obj) {
            a((List) ((List) obj));
        }

        @Override // e.a.a.c.b.e
        public abstract boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2);

        @Override // e.a.a.c.b.e
        public void reset() {
            this.f11162a.clear();
        }

        public void a(List<T> list) {
            reset();
            if (list != null) {
                for (T t : list) {
                    b(t);
                }
            }
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class l extends k<String> {
        @Override // e.a.a.c.b.k, e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean z2 = dVar != null && this.f11162a.contains(dVar.C);
            if (z2) {
                dVar.G |= 32;
            }
            return z2;
        }
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class m extends k<Integer> {
        @Override // e.a.a.c.b.k, e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean z2 = dVar != null && this.f11162a.contains(Integer.valueOf(dVar.B));
            if (z2) {
                dVar.G |= 16;
            }
            return z2;
        }
    }

    private void d() {
        try {
            throw this.f11142a;
        } catch (Exception unused) {
        }
    }

    public void a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
        e<?>[] eVarArr;
        for (e<?> eVar : this.f11145d) {
            if (eVar != null) {
                boolean a2 = eVar.a(dVar, i2, i3, fVar, z, dVar2);
                dVar.H = dVar2.y.f11227c;
                if (a2) {
                    return;
                }
            }
        }
    }

    public boolean b(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
        e<?>[] eVarArr;
        for (e<?> eVar : this.f11146e) {
            if (eVar != null) {
                boolean a2 = eVar.a(dVar, i2, i3, fVar, z, dVar2);
                dVar.H = dVar2.y.f11227c;
                if (a2) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c(String str) {
        c(str, true);
    }

    public void c(String str, boolean z) {
        e<?> remove = (z ? this.f11143b : this.f11144c).remove(str);
        if (remove != null) {
            remove.clear();
            if (z) {
                this.f11145d = (e[]) this.f11143b.values().toArray(this.f11145d);
            } else {
                this.f11146e = (e[]) this.f11144c.values().toArray(this.f11146e);
            }
        }
    }

    public e<?> a(String str) {
        return a(str, true);
    }

    public e<?> b(String str) {
        return b(str, true);
    }

    public e<?> a(String str, boolean z) {
        e<?> eVar = (z ? this.f11143b : this.f11144c).get(str);
        return eVar == null ? b(str, z) : eVar;
    }

    public e<?> b(String str, boolean z) {
        if (str == null) {
            d();
            return null;
        }
        e<?> eVar = this.f11143b.get(str);
        if (eVar == null) {
            if (TAG_TYPE_DANMAKU_FILTER.equals(str)) {
                eVar = new j();
            } else if (TAG_QUANTITY_DANMAKU_FILTER.equals(str)) {
                eVar = new h();
            } else if (TAG_ELAPSED_TIME_FILTER.equals(str)) {
                eVar = new c();
            } else if (TAG_TEXT_COLOR_DANMAKU_FILTER.equals(str)) {
                eVar = new i();
            } else if (TAG_USER_ID_FILTER.equals(str)) {
                eVar = new m();
            } else if (TAG_USER_HASH_FILTER.equals(str)) {
                eVar = new l();
            } else if (TAG_GUEST_FILTER.equals(str)) {
                eVar = new d();
            } else if (TAG_DUPLICATE_FILTER.equals(str)) {
                eVar = new C0315b();
            } else if (TAG_MAXIMUN_LINES_FILTER.equals(str)) {
                eVar = new f();
            } else if (TAG_OVERLAPPING_FILTER.equals(str)) {
                eVar = new g();
            }
        }
        if (eVar == null) {
            d();
            return null;
        }
        eVar.a(null);
        if (z) {
            this.f11143b.put(str, eVar);
            this.f11145d = (e[]) this.f11143b.values().toArray(this.f11145d);
        } else {
            this.f11144c.put(str, eVar);
            this.f11146e = (e[]) this.f11144c.values().toArray(this.f11146e);
        }
        return eVar;
    }

    /* compiled from: DanmakuFilters.java */
    /* loaded from: classes.dex */
    public static class c extends a<Object> {

        /* renamed from: a  reason: collision with root package name */
        long f11153a = 20;

        private synchronized boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z) {
            if (fVar != null) {
                if (dVar.q()) {
                    return e.a.a.d.e.c.a() - fVar.f11220a >= this.f11153a;
                }
            }
            return false;
        }

        @Override // e.a.a.c.b.a, e.a.a.c.b.e
        public void clear() {
            reset();
        }

        @Override // e.a.a.c.b.e
        public synchronized void reset() {
        }

        @Override // e.a.a.c.b.e
        public boolean a(e.a.a.d.b.d dVar, int i2, int i3, e.a.a.d.b.f fVar, boolean z, e.a.a.d.b.s.d dVar2) {
            boolean a2 = a(dVar, i2, i3, fVar, z);
            if (a2) {
                dVar.G |= 4;
            }
            return a2;
        }

        @Override // e.a.a.c.b.e
        public void a(Object obj) {
            reset();
        }
    }

    public void c() {
        e<?>[] eVarArr;
        e<?>[] eVarArr2;
        for (e<?> eVar : this.f11145d) {
            if (eVar != null) {
                eVar.reset();
            }
        }
        for (e<?> eVar2 : this.f11146e) {
            if (eVar2 != null) {
                eVar2.reset();
            }
        }
    }

    public void a(a aVar) {
        Map<String, e<?>> map = this.f11143b;
        map.put("2000_Primary_Custom_Filter_" + aVar.hashCode(), aVar);
        this.f11145d = (e[]) this.f11143b.values().toArray(this.f11145d);
    }

    public void a() {
        e<?>[] eVarArr;
        e<?>[] eVarArr2;
        for (e<?> eVar : this.f11145d) {
            if (eVar != null) {
                eVar.clear();
            }
        }
        for (e<?> eVar2 : this.f11146e) {
            if (eVar2 != null) {
                eVar2.clear();
            }
        }
    }

    public void b(a aVar) {
        Map<String, e<?>> map = this.f11143b;
        map.remove("2000_Primary_Custom_Filter_" + aVar.hashCode());
        this.f11145d = (e[]) this.f11143b.values().toArray(this.f11145d);
    }

    public void b() {
        a();
        this.f11143b.clear();
        this.f11145d = new e[0];
        this.f11144c.clear();
        this.f11146e = new e[0];
    }
}
