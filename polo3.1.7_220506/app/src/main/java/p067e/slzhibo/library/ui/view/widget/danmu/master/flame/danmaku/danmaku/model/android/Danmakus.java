package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.Danmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.e */
/* loaded from: classes2.dex */
public class Danmakus implements IDanmakus {

    /* renamed from: a */
    public Collection<BaseDanmaku> f19468a;

    /* renamed from: b */
    public Danmakus f19469b;

    /* renamed from: c */
    public BaseDanmaku f19470c;

    /* renamed from: d */
    public BaseDanmaku f19471d;

    /* renamed from: e */
    public BaseDanmaku f19472e;

    /* renamed from: f */
    public BaseDanmaku f19473f;

    /* renamed from: g */
    public volatile AtomicInteger f19474g;

    /* renamed from: h */
    public int f19475h;

    /* renamed from: i */
    public boolean f19476i;

    /* renamed from: j */
    public Object f19477j;

    public Danmakus() {
        this(0, false);
    }

    /* renamed from: a */
    public void m2334a(Collection<BaseDanmaku> collection) {
        if (!this.f19476i || this.f19475h == 4) {
            this.f19468a = collection;
        } else {
            synchronized (this.f19477j) {
                this.f19468a.clear();
                this.f19468a.addAll(collection);
                collection = this.f19468a;
            }
        }
        if (collection instanceof List) {
            this.f19475h = 4;
        }
        this.f19474g.set(collection == null ? 0 : collection.size());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: b */
    public IDanmakus mo2332b(long j, long j2) {
        Collection<BaseDanmaku> collection = this.f19468a;
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (this.f19469b == null) {
            if (this.f19475h == 4) {
                this.f19469b = new Danmakus(4);
                this.f19469b.f19477j = this.f19477j;
                synchronized (this.f19477j) {
                    this.f19469b.m2334a(this.f19468a);
                }
            } else {
                this.f19469b = new Danmakus(this.f19476i);
                this.f19469b.f19477j = this.f19477j;
            }
        }
        if (this.f19475h == 4) {
            return this.f19469b;
        }
        if (this.f19470c == null) {
            this.f19470c = m2335a("start");
        }
        if (this.f19471d == null) {
            this.f19471d = m2335a("end");
        }
        if (this.f19469b != null && j - this.f19470c.m2474a() >= 0 && j2 <= this.f19471d.m2474a()) {
            return this.f19469b;
        }
        this.f19470c.m2465c(j);
        this.f19471d.m2465c(j2);
        synchronized (this.f19477j) {
            this.f19469b.m2334a(((SortedSet) this.f19468a).subSet(this.f19470c, this.f19471d));
        }
        return this.f19469b;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: c */
    public boolean mo2327c(BaseDanmaku dVar) {
        synchronized (this.f19477j) {
            if (this.f19468a != null) {
                try {
                    if (this.f19468a.add(dVar)) {
                        this.f19474g.incrementAndGet();
                        return true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return false;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    public void clear() {
        synchronized (this.f19477j) {
            if (this.f19468a != null) {
                this.f19468a.clear();
                this.f19474g.set(0);
            }
        }
        if (this.f19469b != null) {
            this.f19469b = null;
            this.f19470c = m2335a("start");
            this.f19471d = m2335a("end");
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    public boolean isEmpty() {
        Collection<BaseDanmaku> collection = this.f19468a;
        return collection == null || collection.isEmpty();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    public int size() {
        return this.f19474g.get();
    }

    public Danmakus(int i) {
        this(i, false);
    }

    public Danmakus(int i, boolean z) {
        this(i, z, null);
    }

    public Danmakus(int i, boolean z, IDanmakus.C5858a aVar) {
        this.f19474g = new AtomicInteger(0);
        this.f19475h = 0;
        this.f19477j = new Object();
        if (i == 0) {
            if (aVar == null) {
                aVar = new IDanmakus.C5861d(z);
            }
        } else if (i == 1) {
            aVar = new IDanmakus.C5862e(z);
        } else {
            aVar = i == 2 ? new IDanmakus.C5863f(z) : null;
        }
        if (i == 4) {
            this.f19468a = new LinkedList();
        } else {
            this.f19476i = z;
            aVar.m2435a(z);
            this.f19468a = new TreeSet(aVar);
        }
        this.f19475h = i;
        this.f19474g.set(0);
    }

    /* renamed from: c */
    public final Collection<BaseDanmaku> m2328c(long j, long j2) {
        Collection<BaseDanmaku> collection;
        if (this.f19475h == 4 || (collection = this.f19468a) == null || collection.size() == 0) {
            return null;
        }
        if (this.f19469b == null) {
            this.f19469b = new Danmakus(this.f19476i);
            this.f19469b.f19477j = this.f19477j;
        }
        if (this.f19473f == null) {
            this.f19473f = m2335a("start");
        }
        if (this.f19472e == null) {
            this.f19472e = m2335a("end");
        }
        this.f19473f.m2465c(j);
        this.f19472e.m2465c(j2);
        return ((SortedSet) this.f19468a).subSet(this.f19473f, this.f19472e);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: a */
    public boolean mo2337a(BaseDanmaku dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.m2454q()) {
            dVar.m2469a(false);
        }
        synchronized (this.f19477j) {
            if (!this.f19468a.remove(dVar)) {
                return false;
            }
            this.f19474g.decrementAndGet();
            return true;
        }
    }

    public Danmakus(Collection<BaseDanmaku> collection) {
        this.f19474g = new AtomicInteger(0);
        this.f19475h = 0;
        this.f19477j = new Object();
        m2334a(collection);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: a */
    public IDanmakus mo2338a(long j, long j2) {
        Collection<BaseDanmaku> c = m2328c(j, j2);
        if (c == null || c.isEmpty()) {
            return null;
        }
        return new Danmakus(new LinkedList(c));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: c */
    public BaseDanmaku mo2329c() {
        Collection<BaseDanmaku> collection = this.f19468a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f19475h == 4) {
            return (BaseDanmaku) ((LinkedList) this.f19468a).peekLast();
        }
        return (BaseDanmaku) ((SortedSet) this.f19468a).last();
    }

    public Danmakus(boolean z) {
        this(0, z);
    }

    /* renamed from: a */
    public final BaseDanmaku m2335a(String str) {
        return new Danmaku(str);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: a */
    public BaseDanmaku mo2339a() {
        Collection<BaseDanmaku> collection = this.f19468a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f19475h == 4) {
            return (BaseDanmaku) ((LinkedList) this.f19468a).peek();
        }
        return (BaseDanmaku) ((SortedSet) this.f19468a).first();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: a */
    public void mo2336a(IDanmakus.AbstractC5859b<? super BaseDanmaku, ?> bVar) {
        bVar.mo2249b();
        Iterator<BaseDanmaku> it = this.f19468a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseDanmaku next = it.next();
            if (next != null) {
                int a = bVar.mo2219a(next);
                if (a == 1) {
                    break;
                } else if (a == 2) {
                    it.remove();
                    this.f19474g.decrementAndGet();
                } else if (a == 3) {
                    it.remove();
                    this.f19474g.decrementAndGet();
                    break;
                }
            }
        }
        bVar.mo2258a();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: b */
    public boolean mo2331b(BaseDanmaku dVar) {
        Collection<BaseDanmaku> collection = this.f19468a;
        return collection != null && collection.contains(dVar);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: b */
    public void mo2330b(IDanmakus.AbstractC5859b<? super BaseDanmaku, ?> bVar) {
        synchronized (this.f19477j) {
            mo2336a(bVar);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus
    /* renamed from: b */
    public Object mo2333b() {
        return this.f19477j;
    }
}
