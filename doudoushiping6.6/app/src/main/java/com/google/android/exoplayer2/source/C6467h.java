package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6881y;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6591z;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.source.h */
/* loaded from: classes4.dex */
public class C6467h extends AbstractC6461e<C6473e> implements C6881y.AbstractC6883b {

    /* renamed from: a */
    private static final int f20365a = 0;

    /* renamed from: b */
    private static final int f20366b = 1;

    /* renamed from: c */
    private static final int f20367c = 2;

    /* renamed from: d */
    private static final int f20368d = 3;

    /* renamed from: e */
    private static final int f20369e = 4;

    /* renamed from: f */
    private static final int f20370f = 5;

    /* renamed from: g */
    private static final int f20371g = 6;

    /* renamed from: h */
    private final List<C6473e> f20372h;

    /* renamed from: i */
    private final List<C6473e> f20373i;

    /* renamed from: j */
    private final C6473e f20374j;

    /* renamed from: k */
    private final Map<AbstractC6539r, C6473e> f20375k;

    /* renamed from: l */
    private final List<C6472d> f20376l;

    /* renamed from: m */
    private final boolean f20377m;

    /* renamed from: n */
    private final AbstractC5959af.C5962b f20378n;

    /* renamed from: o */
    private AbstractC6242i f20379o;

    /* renamed from: p */
    private boolean f20380p;

    /* renamed from: q */
    private AbstractC6591z f20381q;

    /* renamed from: r */
    private int f20382r;

    /* renamed from: s */
    private int f20383s;

    public C6467h() {
        this(false, (AbstractC6591z) new AbstractC6591z.C6592a(0));
    }

    public C6467h(boolean z) {
        this(z, new AbstractC6591z.C6592a(0));
    }

    public C6467h(boolean z, AbstractC6591z zVar) {
        this(z, zVar, new AbstractC6541s[0]);
    }

    public C6467h(AbstractC6541s... sVarArr) {
        this(false, sVarArr);
    }

    public C6467h(boolean z, AbstractC6541s... sVarArr) {
        this(z, new AbstractC6591z.C6592a(0), sVarArr);
    }

    public C6467h(boolean z, AbstractC6591z zVar, AbstractC6541s... sVarArr) {
        for (AbstractC6541s sVar : sVarArr) {
            C6808a.m47828a(sVar);
        }
        this.f20381q = zVar.mo48765a() > 0 ? zVar.mo48758d() : zVar;
        this.f20375k = new IdentityHashMap();
        this.f20372h = new ArrayList();
        this.f20373i = new ArrayList();
        this.f20376l = new ArrayList();
        this.f20374j = new C6473e(null);
        this.f20377m = z;
        this.f20378n = new AbstractC5959af.C5962b();
        m49250a((Collection<AbstractC6541s>) Arrays.asList(sVarArr));
    }

    /* renamed from: a */
    public final synchronized void m49255a(AbstractC6541s sVar) {
        m49264a(this.f20372h.size(), sVar, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49254a(AbstractC6541s sVar, @AbstractC0209ag Runnable runnable) {
        m49264a(this.f20372h.size(), sVar, runnable);
    }

    /* renamed from: a */
    public final synchronized void m49265a(int i, AbstractC6541s sVar) {
        m49264a(i, sVar, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49264a(int i, AbstractC6541s sVar, @AbstractC0209ag Runnable runnable) {
        C6808a.m47828a(sVar);
        C6473e eVar = new C6473e(sVar);
        this.f20372h.add(i, eVar);
        if (this.f20379o != null) {
            this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(0).m47374a(new C6474f(i, eVar, runnable)).m47364i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m49250a(Collection<AbstractC6541s> collection) {
        m49261a(this.f20372h.size(), collection, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49249a(Collection<AbstractC6541s> collection, @AbstractC0209ag Runnable runnable) {
        m49261a(this.f20372h.size(), collection, runnable);
    }

    /* renamed from: a */
    public final synchronized void m49262a(int i, Collection<AbstractC6541s> collection) {
        m49261a(i, collection, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49261a(int i, Collection<AbstractC6541s> collection, @AbstractC0209ag Runnable runnable) {
        for (AbstractC6541s sVar : collection) {
            C6808a.m47828a(sVar);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (AbstractC6541s sVar2 : collection) {
            arrayList.add(new C6473e(sVar2));
        }
        this.f20372h.addAll(i, arrayList);
        if (this.f20379o != null && !collection.isEmpty()) {
            this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(1).m47374a(new C6474f(i, arrayList, runnable)).m47364i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m49270a(int i) {
        m49263a(i, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49263a(int i, @AbstractC0209ag Runnable runnable) {
        this.f20372h.remove(i);
        if (this.f20379o != null) {
            this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(2).m47374a(new C6474f(i, null, runnable)).m47364i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public final synchronized void m49269a(int i, int i2) {
        m49267a(i, i2, (Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49267a(int i, int i2, @AbstractC0209ag Runnable runnable) {
        if (i != i2) {
            this.f20372h.add(i2, this.f20372h.remove(i));
            if (this.f20379o != null) {
                this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(3).m47374a(new C6474f(i, Integer.valueOf(i2), runnable)).m47364i();
            } else if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m49245c() {
        m49251a((Runnable) null);
    }

    /* renamed from: a */
    public final synchronized void m49251a(@AbstractC0209ag Runnable runnable) {
        this.f20372h.clear();
        if (this.f20379o != null) {
            this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(4).m47374a(runnable != null ? new C6472d(runnable) : null).m47364i();
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: d */
    public final synchronized int m49243d() {
        return this.f20372h.size();
    }

    /* renamed from: b */
    public final synchronized AbstractC6541s m49248b(int i) {
        return this.f20372h.get(i).f20397a;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public final synchronized void mo48930a(AbstractC6242i iVar, boolean z) {
        super.mo48930a(iVar, z);
        this.f20379o = iVar;
        if (this.f20372h.isEmpty()) {
            m49241e();
        } else {
            this.f20381q = this.f20381q.mo48763a(0, this.f20372h.size());
            m49246b(0, this.f20372h);
            m49260a((C6472d) null);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public final AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        C6473e eVar = this.f20373i.get(m49242d(aVar.f20812a));
        C6519k kVar = new C6519k(eVar.f20397a, aVar.m48971a(aVar.f20812a - eVar.f20402f), bVar);
        this.f20375k.put(kVar, eVar);
        eVar.f20405i.add(kVar);
        if (eVar.f20403g) {
            kVar.m49044f();
        }
        return kVar;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public final void mo48929a(AbstractC6539r rVar) {
        C6473e remove = this.f20375k.remove(rVar);
        ((C6519k) rVar).m49043g();
        remove.f20405i.remove(rVar);
        if (remove.f20405i.isEmpty() && remove.f20404h) {
            m49275a((C6467h) remove);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public final void mo48931a() {
        super.mo48931a();
        this.f20373i.clear();
        this.f20379o = null;
        this.f20381q = this.f20381q.mo48758d();
        this.f20382r = 0;
        this.f20383s = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void mo48989a(C6473e eVar, AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        m49258a(eVar, afVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC0209ag
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public AbstractC6541s.C6542a mo49252a(C6473e eVar, AbstractC6541s.C6542a aVar) {
        for (int i = 0; i < eVar.f20405i.size(); i++) {
            if (eVar.f20405i.get(i).f20717b.f20815d == aVar.f20815d) {
                return aVar.m48971a(aVar.f20812a + eVar.f20402f);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo49253a(C6473e eVar, int i) {
        return i + eVar.f20401e;
    }

    @Override // com.google.android.exoplayer2.C6881y.AbstractC6883b
    /* renamed from: a */
    public final void mo47359a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 0:
                C6474f fVar = (C6474f) obj;
                this.f20381q = this.f20381q.mo48763a(fVar.f20406a, 1);
                m49266a(fVar.f20406a, (C6473e) fVar.f20407b);
                m49260a(fVar.f20408c);
                return;
            case 1:
                C6474f fVar2 = (C6474f) obj;
                this.f20381q = this.f20381q.mo48763a(fVar2.f20406a, ((Collection) fVar2.f20407b).size());
                m49246b(fVar2.f20406a, (Collection) fVar2.f20407b);
                m49260a(fVar2.f20408c);
                return;
            case 2:
                C6474f fVar3 = (C6474f) obj;
                this.f20381q = this.f20381q.mo48759c(fVar3.f20406a);
                m49244c(fVar3.f20406a);
                m49260a(fVar3.f20408c);
                return;
            case 3:
                C6474f fVar4 = (C6474f) obj;
                this.f20381q = this.f20381q.mo48759c(fVar4.f20406a);
                this.f20381q = this.f20381q.mo48763a(((Integer) fVar4.f20407b).intValue(), 1);
                m49247b(fVar4.f20406a, ((Integer) fVar4.f20407b).intValue());
                m49260a(fVar4.f20408c);
                return;
            case 4:
                m49240f();
                m49260a((C6472d) obj);
                return;
            case 5:
                m49241e();
                return;
            case 6:
                List list = (List) obj;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((C6472d) list.get(i2)).m49237a();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m49260a(@AbstractC0209ag C6472d dVar) {
        if (!this.f20380p) {
            this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(5).m47364i();
            this.f20380p = true;
        }
        if (dVar != null) {
            this.f20376l.add(dVar);
        }
    }

    /* renamed from: e */
    private void m49241e() {
        this.f20380p = false;
        List emptyList = this.f20376l.isEmpty() ? Collections.emptyList() : new ArrayList(this.f20376l);
        this.f20376l.clear();
        m49516a(new C6469a(this.f20373i, this.f20382r, this.f20383s, this.f20381q, this.f20377m), (Object) null);
        if (!emptyList.isEmpty()) {
            this.f20379o.mo50106a((C6881y.AbstractC6883b) this).m47378a(6).m47374a(emptyList).m47364i();
        }
    }

    /* renamed from: a */
    private void m49266a(int i, C6473e eVar) {
        if (i > 0) {
            C6473e eVar2 = this.f20373i.get(i - 1);
            eVar.m49236a(i, eVar2.f20401e + eVar2.f20399c.mo48984b(), eVar2.f20402f + eVar2.f20399c.mo48981c());
        } else {
            eVar.m49236a(i, 0, 0);
        }
        m49268a(i, 1, eVar.f20399c.mo48984b(), eVar.f20399c.mo48981c());
        this.f20373i.add(i, eVar);
        m49273a((C6467h) eVar, eVar.f20397a);
    }

    /* renamed from: b */
    private void m49246b(int i, Collection<C6473e> collection) {
        for (C6473e eVar : collection) {
            i++;
            m49266a(i, eVar);
        }
    }

    /* renamed from: a */
    private void m49258a(C6473e eVar, AbstractC5959af afVar) {
        if (eVar != null) {
            C6470b bVar = eVar.f20399c;
            if (bVar.m49238d() != afVar) {
                int b = afVar.mo48984b() - bVar.mo48984b();
                int c = afVar.mo48981c() - bVar.mo48981c();
                if (!(b == 0 && c == 0)) {
                    m49268a(eVar.f20400d + 1, 0, b, c);
                }
                eVar.f20399c = bVar.m49239a(afVar);
                if (!eVar.f20403g && !afVar.m51031a()) {
                    afVar.m51028a(0, this.f20378n);
                    long f = this.f20378n.m51000f() + this.f20378n.m51004b();
                    for (int i = 0; i < eVar.f20405i.size(); i++) {
                        C6519k kVar = eVar.f20405i.get(i);
                        kVar.m49045d(f);
                        kVar.m49044f();
                    }
                    eVar.f20403g = true;
                }
                m49260a((C6472d) null);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: f */
    private void m49240f() {
        for (int size = this.f20373i.size() - 1; size >= 0; size--) {
            m49244c(size);
        }
    }

    /* renamed from: c */
    private void m49244c(int i) {
        C6473e remove = this.f20373i.remove(i);
        C6470b bVar = remove.f20399c;
        m49268a(i, -1, -bVar.mo48984b(), -bVar.mo48981c());
        remove.f20404h = true;
        if (remove.f20405i.isEmpty()) {
            m49275a((C6467h) remove);
        }
    }

    /* renamed from: b */
    private void m49247b(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        int i3 = this.f20373i.get(min).f20401e;
        int i4 = this.f20373i.get(min).f20402f;
        List<C6473e> list = this.f20373i;
        list.add(i2, list.remove(i));
        while (min <= max) {
            C6473e eVar = this.f20373i.get(min);
            eVar.f20401e = i3;
            eVar.f20402f = i4;
            i3 += eVar.f20399c.mo48984b();
            i4 += eVar.f20399c.mo48981c();
            min++;
        }
    }

    /* renamed from: a */
    private void m49268a(int i, int i2, int i3, int i4) {
        this.f20382r += i3;
        this.f20383s += i4;
        while (i < this.f20373i.size()) {
            this.f20373i.get(i).f20400d += i2;
            this.f20373i.get(i).f20401e += i3;
            this.f20373i.get(i).f20402f += i4;
            i++;
        }
    }

    /* renamed from: d */
    private int m49242d(int i) {
        C6473e eVar = this.f20374j;
        eVar.f20402f = i;
        int binarySearch = Collections.binarySearch(this.f20373i, eVar);
        if (binarySearch < 0) {
            return (-binarySearch) - 2;
        }
        while (binarySearch < this.f20373i.size() - 1) {
            int i2 = binarySearch + 1;
            if (this.f20373i.get(i2).f20402f != i) {
                break;
            }
            binarySearch = i2;
        }
        return binarySearch;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.h$e */
    /* loaded from: classes4.dex */
    public static final class C6473e implements Comparable<C6473e> {

        /* renamed from: a */
        public final AbstractC6541s f20397a;

        /* renamed from: d */
        public int f20400d;

        /* renamed from: e */
        public int f20401e;

        /* renamed from: f */
        public int f20402f;

        /* renamed from: g */
        public boolean f20403g;

        /* renamed from: h */
        public boolean f20404h;

        /* renamed from: c */
        public C6470b f20399c = new C6470b();

        /* renamed from: i */
        public List<C6519k> f20405i = new ArrayList();

        /* renamed from: b */
        public final Object f20398b = new Object();

        public C6473e(AbstractC6541s sVar) {
            this.f20397a = sVar;
        }

        /* renamed from: a */
        public void m49236a(int i, int i2, int i3) {
            this.f20400d = i;
            this.f20401e = i2;
            this.f20402f = i3;
            this.f20403g = false;
            this.f20404h = false;
            this.f20405i.clear();
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6473e eVar) {
            return this.f20402f - eVar.f20402f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.h$d */
    /* loaded from: classes4.dex */
    public static final class C6472d {

        /* renamed from: a */
        public final Handler f20395a;

        /* renamed from: b */
        public final Runnable f20396b;

        public C6472d(Runnable runnable) {
            this.f20396b = runnable;
            this.f20395a = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        }

        /* renamed from: a */
        public void m49237a() {
            this.f20395a.post(this.f20396b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.h$f */
    /* loaded from: classes4.dex */
    public static final class C6474f<T> {

        /* renamed from: a */
        public final int f20406a;

        /* renamed from: b */
        public final T f20407b;
        @AbstractC0209ag

        /* renamed from: c */
        public final C6472d f20408c;

        public C6474f(int i, T t, @AbstractC0209ag Runnable runnable) {
            this.f20406a = i;
            this.f20408c = runnable != null ? new C6472d(runnable) : null;
            this.f20407b = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.h$a */
    /* loaded from: classes4.dex */
    public static final class C6469a extends AbstractC6355a {

        /* renamed from: b */
        private final int f20384b;

        /* renamed from: c */
        private final int f20385c;

        /* renamed from: d */
        private final int[] f20386d;

        /* renamed from: e */
        private final int[] f20387e;

        /* renamed from: f */
        private final AbstractC5959af[] f20388f;

        /* renamed from: g */
        private final Object[] f20389g;

        /* renamed from: h */
        private final HashMap<Object, Integer> f20390h = new HashMap<>();

        public C6469a(Collection<C6473e> collection, int i, int i2, AbstractC6591z zVar, boolean z) {
            super(z, zVar);
            this.f20384b = i;
            this.f20385c = i2;
            int size = collection.size();
            this.f20386d = new int[size];
            this.f20387e = new int[size];
            this.f20388f = new AbstractC5959af[size];
            this.f20389g = new Object[size];
            int i3 = 0;
            for (C6473e eVar : collection) {
                this.f20388f[i3] = eVar.f20399c;
                this.f20386d[i3] = eVar.f20402f;
                this.f20387e[i3] = eVar.f20401e;
                this.f20389g[i3] = eVar.f20398b;
                HashMap<Object, Integer> hashMap = this.f20390h;
                Object obj = this.f20389g[i3];
                i3++;
                hashMap.put(obj, Integer.valueOf(i3));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: a */
        protected int mo48985a(int i) {
            return C6812ad.m47764a(this.f20386d, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: b */
        protected int mo48983b(int i) {
            return C6812ad.m47764a(this.f20387e, i + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: b */
        protected int mo48982b(Object obj) {
            Integer num = this.f20390h.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: c */
        protected AbstractC5959af mo48980c(int i) {
            return this.f20388f[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: d */
        protected int mo48979d(int i) {
            return this.f20386d[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: e */
        protected int mo48978e(int i) {
            return this.f20387e[i];
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: f */
        protected Object mo48977f(int i) {
            return this.f20389g[i];
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: b */
        public int mo48984b() {
            return this.f20384b;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: c */
        public int mo48981c() {
            return this.f20385c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.h$b */
    /* loaded from: classes4.dex */
    public static final class C6470b extends AbstractC6535p {

        /* renamed from: c */
        private static final Object f20391c = new Object();

        /* renamed from: d */
        private static final AbstractC5959af.C5961a f20392d = new AbstractC5959af.C5961a();

        /* renamed from: e */
        private static final C6471c f20393e = new C6471c();

        /* renamed from: f */
        private final Object f20394f;

        public C6470b() {
            this(f20393e, null);
        }

        private C6470b(AbstractC5959af afVar, Object obj) {
            super(afVar);
            this.f20394f = obj;
        }

        /* renamed from: a */
        public C6470b m49239a(AbstractC5959af afVar) {
            return new C6470b(afVar, (this.f20394f != null || afVar.mo48981c() <= 0) ? this.f20394f : afVar.mo48994a(0, f20392d, true).f17297b);
        }

        /* renamed from: d */
        public AbstractC5959af m49238d() {
            return this.f20804b;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
            this.f20804b.mo48994a(i, aVar, z);
            if (C6812ad.m47778a(aVar.f17297b, this.f20394f)) {
                aVar.f17297b = f20391c;
            }
            return aVar;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public int mo48992a(Object obj) {
            AbstractC5959af afVar = this.f20804b;
            if (f20391c.equals(obj)) {
                obj = this.f20394f;
            }
            return afVar.mo48992a(obj);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.h$c */
    /* loaded from: classes4.dex */
    private static final class C6471c extends AbstractC5959af {
        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public int mo48992a(Object obj) {
            return obj == null ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: b */
        public int mo48984b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: c */
        public int mo48981c() {
            return 1;
        }

        private C6471c() {
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5962b mo48993a(int i, AbstractC5959af.C5962b bVar, boolean z, long j) {
            long j2 = 0;
            if (j > 0) {
                j2 = C6011c.f17743b;
            }
            return bVar.m51005a(null, C6011c.f17743b, C6011c.f17743b, false, true, j2, C6011c.f17743b, 0, 0, 0L);
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
            return aVar.m51019a(null, null, 0, C6011c.f17743b, 0L);
        }
    }
}
