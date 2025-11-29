package e.t.a.h.f.k.n.a.a.a.b.a.r;

import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Danmakus.java */
/* loaded from: classes2.dex */
public class e implements l {

    /* renamed from: a  reason: collision with root package name */
    public Collection<d> f13423a;

    /* renamed from: b  reason: collision with root package name */
    public e f13424b;

    /* renamed from: c  reason: collision with root package name */
    public d f13425c;

    /* renamed from: d  reason: collision with root package name */
    public d f13426d;

    /* renamed from: e  reason: collision with root package name */
    public d f13427e;

    /* renamed from: f  reason: collision with root package name */
    public d f13428f;

    /* renamed from: g  reason: collision with root package name */
    public volatile AtomicInteger f13429g;

    /* renamed from: h  reason: collision with root package name */
    public int f13430h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f13431i;
    public Object j;

    public e() {
        this(0, false);
    }

    public void a(Collection<d> collection) {
        if (!this.f13431i || this.f13430h == 4) {
            this.f13423a = collection;
        } else {
            synchronized (this.j) {
                this.f13423a.clear();
                this.f13423a.addAll(collection);
                collection = this.f13423a;
            }
        }
        if (collection instanceof List) {
            this.f13430h = 4;
        }
        this.f13429g.set(collection == null ? 0 : collection.size());
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public l b(long j, long j2) {
        Collection<d> collection = this.f13423a;
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (this.f13424b == null) {
            if (this.f13430h == 4) {
                this.f13424b = new e(4);
                this.f13424b.j = this.j;
                synchronized (this.j) {
                    this.f13424b.a(this.f13423a);
                }
            } else {
                this.f13424b = new e(this.f13431i);
                this.f13424b.j = this.j;
            }
        }
        if (this.f13430h == 4) {
            return this.f13424b;
        }
        if (this.f13425c == null) {
            this.f13425c = a("start");
        }
        if (this.f13426d == null) {
            this.f13426d = a("end");
        }
        if (this.f13424b != null && j - this.f13425c.a() >= 0 && j2 <= this.f13426d.a()) {
            return this.f13424b;
        }
        this.f13425c.c(j);
        this.f13426d.c(j2);
        synchronized (this.j) {
            this.f13424b.a(((SortedSet) this.f13423a).subSet(this.f13425c, this.f13426d));
        }
        return this.f13424b;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public boolean c(d dVar) {
        synchronized (this.j) {
            if (this.f13423a != null) {
                try {
                    if (this.f13423a.add(dVar)) {
                        this.f13429g.incrementAndGet();
                        return true;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return false;
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public void clear() {
        synchronized (this.j) {
            if (this.f13423a != null) {
                this.f13423a.clear();
                this.f13429g.set(0);
            }
        }
        if (this.f13424b != null) {
            this.f13424b = null;
            this.f13425c = a("start");
            this.f13426d = a("end");
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public boolean isEmpty() {
        Collection<d> collection = this.f13423a;
        return collection == null || collection.isEmpty();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public int size() {
        return this.f13429g.get();
    }

    public e(int i2) {
        this(i2, false);
    }

    public e(int i2, boolean z) {
        this(i2, z, null);
    }

    public e(int i2, boolean z, l.a aVar) {
        this.f13429g = new AtomicInteger(0);
        this.f13430h = 0;
        this.j = new Object();
        if (i2 == 0) {
            if (aVar == null) {
                aVar = new l.d(z);
            }
        } else if (i2 == 1) {
            aVar = new l.e(z);
        } else {
            aVar = i2 == 2 ? new l.f(z) : null;
        }
        if (i2 == 4) {
            this.f13423a = new LinkedList();
        } else {
            this.f13431i = z;
            aVar.a(z);
            this.f13423a = new TreeSet(aVar);
        }
        this.f13430h = i2;
        this.f13429g.set(0);
    }

    public final Collection<d> c(long j, long j2) {
        Collection<d> collection;
        if (this.f13430h == 4 || (collection = this.f13423a) == null || collection.size() == 0) {
            return null;
        }
        if (this.f13424b == null) {
            this.f13424b = new e(this.f13431i);
            this.f13424b.j = this.j;
        }
        if (this.f13428f == null) {
            this.f13428f = a("start");
        }
        if (this.f13427e == null) {
            this.f13427e = a("end");
        }
        this.f13428f.c(j);
        this.f13427e.c(j2);
        return ((SortedSet) this.f13423a).subSet(this.f13428f, this.f13427e);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public boolean a(d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.q()) {
            dVar.a(false);
        }
        synchronized (this.j) {
            if (!this.f13423a.remove(dVar)) {
                return false;
            }
            this.f13429g.decrementAndGet();
            return true;
        }
    }

    public e(Collection<d> collection) {
        this.f13429g = new AtomicInteger(0);
        this.f13430h = 0;
        this.j = new Object();
        a(collection);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public l a(long j, long j2) {
        Collection<d> c2 = c(j, j2);
        if (c2 == null || c2.isEmpty()) {
            return null;
        }
        return new e(new LinkedList(c2));
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public d c() {
        Collection<d> collection = this.f13423a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f13430h == 4) {
            return (d) ((LinkedList) this.f13423a).peekLast();
        }
        return (d) ((SortedSet) this.f13423a).last();
    }

    public e(boolean z) {
        this(0, z);
    }

    public final d a(String str) {
        return new e.t.a.h.f.k.n.a.a.a.b.a.e(str);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public d a() {
        Collection<d> collection = this.f13423a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f13430h == 4) {
            return (d) ((LinkedList) this.f13423a).peek();
        }
        return (d) ((SortedSet) this.f13423a).first();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public void a(l.b<? super d, ?> bVar) {
        bVar.b();
        Iterator<d> it = this.f13423a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            d next = it.next();
            if (next != null) {
                int a2 = bVar.a(next);
                if (a2 == 1) {
                    break;
                } else if (a2 == 2) {
                    it.remove();
                    this.f13429g.decrementAndGet();
                } else if (a2 == 3) {
                    it.remove();
                    this.f13429g.decrementAndGet();
                    break;
                }
            }
        }
        bVar.a();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public boolean b(d dVar) {
        Collection<d> collection = this.f13423a;
        return collection != null && collection.contains(dVar);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public void b(l.b<? super d, ?> bVar) {
        synchronized (this.j) {
            a(bVar);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.l
    public Object b() {
        return this.j;
    }
}
