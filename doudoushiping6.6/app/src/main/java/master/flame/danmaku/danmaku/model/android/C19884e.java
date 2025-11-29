package master.flame.danmaku.danmaku.model.android;

import com.google.android.exoplayer2.text.p214f.C6639b;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.C19895e;

/* renamed from: master.flame.danmaku.danmaku.model.android.e */
/* loaded from: classes.dex */
public class C19884e implements AbstractC19903m {

    /* renamed from: e */
    public Collection<AbstractC19894d> f60824e;

    /* renamed from: f */
    private C19884e f60825f;

    /* renamed from: g */
    private AbstractC19894d f60826g;

    /* renamed from: h */
    private AbstractC19894d f60827h;

    /* renamed from: i */
    private AbstractC19894d f60828i;

    /* renamed from: j */
    private AbstractC19894d f60829j;

    /* renamed from: k */
    private volatile AtomicInteger f60830k;

    /* renamed from: l */
    private int f60831l;

    /* renamed from: m */
    private AbstractC19903m.C19904a f60832m;

    /* renamed from: n */
    private boolean f60833n;

    /* renamed from: o */
    private Object f60834o;

    public C19884e() {
        this(0, false);
    }

    public C19884e(int i) {
        this(i, false);
    }

    public C19884e(int i, boolean z) {
        this(i, z, null);
    }

    public C19884e(int i, boolean z, AbstractC19903m.C19904a aVar) {
        this.f60830k = new AtomicInteger(0);
        this.f60831l = 0;
        this.f60834o = new Object();
        if (i == 0) {
            if (aVar == null) {
                aVar = new AbstractC19903m.C19907d(z);
            }
        } else if (i == 1) {
            aVar = new AbstractC19903m.C19908e(z);
        } else {
            aVar = i == 2 ? new AbstractC19903m.C19909f(z) : null;
        }
        if (i == 4) {
            this.f60824e = new LinkedList();
        } else {
            this.f60833n = z;
            aVar.m8863a(z);
            this.f60824e = new TreeSet(aVar);
            this.f60832m = aVar;
        }
        this.f60831l = i;
        this.f60830k.set(0);
    }

    public C19884e(Collection<AbstractC19894d> collection) {
        this.f60830k = new AtomicInteger(0);
        this.f60831l = 0;
        this.f60834o = new Object();
        m8963a(collection);
    }

    public C19884e(boolean z) {
        this(0, z);
    }

    /* renamed from: a */
    public void m8963a(Collection<AbstractC19894d> collection) {
        if (!this.f60833n || this.f60831l == 4) {
            this.f60824e = collection;
        } else {
            synchronized (this.f60834o) {
                this.f60824e.clear();
                this.f60824e.addAll(collection);
                collection = this.f60824e;
            }
        }
        if (collection instanceof List) {
            this.f60831l = 4;
        }
        this.f60830k.set(collection == null ? 0 : collection.size());
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: a */
    public boolean mo8876a(AbstractC19894d dVar) {
        synchronized (this.f60834o) {
            if (this.f60824e != null) {
                try {
                    if (this.f60824e.add(dVar)) {
                        this.f60830k.incrementAndGet();
                        return true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return false;
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: b */
    public boolean mo8871b(AbstractC19894d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.m8907g()) {
            dVar.m8917a(false);
        }
        synchronized (this.f60834o) {
            if (!this.f60824e.remove(dVar)) {
                return false;
            }
            this.f60830k.decrementAndGet();
            return true;
        }
    }

    /* renamed from: c */
    private Collection<AbstractC19894d> m8961c(long j, long j2) {
        Collection<AbstractC19894d> collection;
        if (this.f60831l == 4 || (collection = this.f60824e) == null || collection.size() == 0) {
            return null;
        }
        if (this.f60825f == null) {
            this.f60825f = new C19884e(this.f60833n);
            this.f60825f.f60834o = this.f60834o;
        }
        if (this.f60829j == null) {
            this.f60829j = m8964a(C6639b.f21503L);
        }
        if (this.f60828i == null) {
            this.f60828i = m8964a(C6639b.f21504M);
        }
        this.f60829j.m8909d(j);
        this.f60828i.m8909d(j2);
        return ((SortedSet) this.f60824e).subSet(this.f60829j, this.f60828i);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: a */
    public AbstractC19903m mo8877a(long j, long j2) {
        Collection<AbstractC19894d> c = m8961c(j, j2);
        if (c == null || c.isEmpty()) {
            return null;
        }
        return new C19884e(new LinkedList(c));
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: b */
    public AbstractC19903m mo8872b(long j, long j2) {
        Collection<AbstractC19894d> collection = this.f60824e;
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (this.f60825f == null) {
            if (this.f60831l == 4) {
                this.f60825f = new C19884e(4);
                this.f60825f.f60834o = this.f60834o;
                synchronized (this.f60834o) {
                    this.f60825f.m8963a(this.f60824e);
                }
            } else {
                this.f60825f = new C19884e(this.f60833n);
                this.f60825f.f60834o = this.f60834o;
            }
        }
        if (this.f60831l == 4) {
            return this.f60825f;
        }
        if (this.f60826g == null) {
            this.f60826g = m8964a(C6639b.f21503L);
        }
        if (this.f60827h == null) {
            this.f60827h = m8964a(C6639b.f21504M);
        }
        if (this.f60825f != null && j - this.f60826g.m8900s() >= 0 && j2 <= this.f60827h.m8900s()) {
            return this.f60825f;
        }
        this.f60826g.m8909d(j);
        this.f60827h.m8909d(j2);
        synchronized (this.f60834o) {
            this.f60825f.m8963a(((SortedSet) this.f60824e).subSet(this.f60826g, this.f60827h));
        }
        return this.f60825f;
    }

    /* renamed from: a */
    private AbstractC19894d m8964a(String str) {
        return new C19895e(str);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: a */
    public int mo8878a() {
        return this.f60830k.get();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: b */
    public void mo8873b() {
        synchronized (this.f60834o) {
            if (this.f60824e != null) {
                this.f60824e.clear();
                this.f60830k.set(0);
            }
        }
        if (this.f60825f != null) {
            this.f60825f = null;
            this.f60826g = m8964a(C6639b.f21503L);
            this.f60827h = m8964a(C6639b.f21504M);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: c */
    public AbstractC19894d mo8869c() {
        Collection<AbstractC19894d> collection = this.f60824e;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f60831l == 4) {
            return (AbstractC19894d) ((LinkedList) this.f60824e).peek();
        }
        return (AbstractC19894d) ((SortedSet) this.f60824e).first();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: d */
    public AbstractC19894d mo8867d() {
        Collection<AbstractC19894d> collection = this.f60824e;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f60831l == 4) {
            return (AbstractC19894d) ((LinkedList) this.f60824e).peekLast();
        }
        return (AbstractC19894d) ((SortedSet) this.f60824e).last();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: c */
    public boolean mo8868c(AbstractC19894d dVar) {
        Collection<AbstractC19894d> collection = this.f60824e;
        return collection != null && collection.contains(dVar);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: e */
    public boolean mo8866e() {
        Collection<AbstractC19894d> collection = this.f60824e;
        return collection == null || collection.isEmpty();
    }

    /* renamed from: b */
    private void m8962b(boolean z) {
        this.f60832m.m8863a(z);
        this.f60833n = z;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: a */
    public void mo8874a(boolean z) {
        this.f60833n = z;
        this.f60827h = null;
        this.f60826g = null;
        if (this.f60825f == null) {
            this.f60825f = new C19884e(z);
            this.f60825f.f60834o = this.f60834o;
        }
        this.f60825f.m8962b(z);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: f */
    public Collection<AbstractC19894d> mo8865f() {
        return this.f60824e;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: a */
    public void mo8875a(AbstractC19903m.AbstractC19905b<? super AbstractC19894d, ?> bVar) {
        synchronized (this.f60834o) {
            mo8870b(bVar);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: b */
    public void mo8870b(AbstractC19903m.AbstractC19905b<? super AbstractC19894d, ?> bVar) {
        bVar.mo8861c();
        Iterator<AbstractC19894d> it2 = this.f60824e.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            AbstractC19894d next = it2.next();
            if (next != null) {
                int a = bVar.mo8721a(next);
                if (a == 1) {
                    break;
                } else if (a == 2) {
                    it2.remove();
                    this.f60830k.decrementAndGet();
                } else if (a == 3) {
                    it2.remove();
                    this.f60830k.decrementAndGet();
                    break;
                }
            }
        }
        bVar.mo8860d();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19903m
    /* renamed from: g */
    public Object mo8864g() {
        return this.f60834o;
    }
}
