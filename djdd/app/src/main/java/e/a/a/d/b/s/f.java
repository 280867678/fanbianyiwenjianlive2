package e.a.a.d.b.s;

import e.a.a.d.b.d;
import e.a.a.d.b.e;
import e.a.a.d.b.m;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Danmakus.java */
/* loaded from: classes.dex */
public class f implements m {

    /* renamed from: a  reason: collision with root package name */
    public Collection<d> f11301a;

    /* renamed from: b  reason: collision with root package name */
    private f f11302b;

    /* renamed from: c  reason: collision with root package name */
    private d f11303c;

    /* renamed from: d  reason: collision with root package name */
    private d f11304d;

    /* renamed from: e  reason: collision with root package name */
    private d f11305e;

    /* renamed from: f  reason: collision with root package name */
    private d f11306f;

    /* renamed from: g  reason: collision with root package name */
    private volatile AtomicInteger f11307g;

    /* renamed from: h  reason: collision with root package name */
    private int f11308h;

    /* renamed from: i  reason: collision with root package name */
    private m.a f11309i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f11310j;

    /* renamed from: k  reason: collision with root package name */
    private Object f11311k;

    public f() {
        this(0, false);
    }

    private Collection<d> c(long j2, long j3) {
        Collection<d> collection;
        if (this.f11308h == 4 || (collection = this.f11301a) == null || collection.size() == 0) {
            return null;
        }
        if (this.f11302b == null) {
            this.f11302b = new f(this.f11310j);
            this.f11302b.f11311k = this.f11311k;
        }
        if (this.f11306f == null) {
            this.f11306f = a("start");
        }
        if (this.f11305e == null) {
            this.f11305e = a("end");
        }
        this.f11306f.c(j2);
        this.f11305e.c(j3);
        return ((SortedSet) this.f11301a).subSet(this.f11306f, this.f11305e);
    }

    public void a(Collection<d> collection) {
        if (!this.f11310j || this.f11308h == 4) {
            this.f11301a = collection;
        } else {
            synchronized (this.f11311k) {
                this.f11301a.clear();
                this.f11301a.addAll(collection);
                collection = this.f11301a;
            }
        }
        if (collection instanceof List) {
            this.f11308h = 4;
        }
        this.f11307g.set(collection == null ? 0 : collection.size());
    }

    @Override // e.a.a.d.b.m
    public boolean b(d dVar) {
        synchronized (this.f11311k) {
            if (this.f11301a != null) {
                try {
                    if (this.f11301a.add(dVar)) {
                        this.f11307g.incrementAndGet();
                        return true;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return false;
        }
    }

    @Override // e.a.a.d.b.m
    public void clear() {
        synchronized (this.f11311k) {
            if (this.f11301a != null) {
                this.f11301a.clear();
                this.f11307g.set(0);
            }
        }
        if (this.f11302b != null) {
            this.f11302b = null;
            this.f11303c = a("start");
            this.f11304d = a("end");
        }
    }

    @Override // e.a.a.d.b.m
    public Collection<d> d() {
        return this.f11301a;
    }

    @Override // e.a.a.d.b.m
    public boolean isEmpty() {
        Collection<d> collection = this.f11301a;
        return collection == null || collection.isEmpty();
    }

    @Override // e.a.a.d.b.m
    public int size() {
        return this.f11307g.get();
    }

    public f(int i2) {
        this(i2, false);
    }

    public f(int i2, boolean z) {
        this(i2, z, null);
    }

    public f(int i2, boolean z, m.a aVar) {
        this.f11307g = new AtomicInteger(0);
        this.f11308h = 0;
        this.f11311k = new Object();
        if (i2 == 0) {
            if (aVar == null) {
                aVar = new m.d(z);
            }
        } else if (i2 == 1) {
            aVar = new m.e(z);
        } else {
            aVar = i2 == 2 ? new m.f(z) : null;
        }
        if (i2 == 4) {
            this.f11301a = new LinkedList();
        } else {
            this.f11310j = z;
            aVar.a(z);
            this.f11301a = new TreeSet(aVar);
            this.f11309i = aVar;
        }
        this.f11308h = i2;
        this.f11307g.set(0);
    }

    @Override // e.a.a.d.b.m
    public m b(long j2, long j3) {
        Collection<d> collection = this.f11301a;
        if (collection == null || collection.size() == 0) {
            return null;
        }
        if (this.f11302b == null) {
            if (this.f11308h == 4) {
                this.f11302b = new f(4);
                this.f11302b.f11311k = this.f11311k;
                synchronized (this.f11311k) {
                    this.f11302b.a(this.f11301a);
                }
            } else {
                this.f11302b = new f(this.f11310j);
                this.f11302b.f11311k = this.f11311k;
            }
        }
        if (this.f11308h == 4) {
            return this.f11302b;
        }
        if (this.f11303c == null) {
            this.f11303c = a("start");
        }
        if (this.f11304d == null) {
            this.f11304d = a("end");
        }
        if (this.f11302b != null && j2 - this.f11303c.a() >= 0 && j3 <= this.f11304d.a()) {
            return this.f11302b;
        }
        this.f11303c.c(j2);
        this.f11304d.c(j3);
        synchronized (this.f11311k) {
            this.f11302b.a(((SortedSet) this.f11301a).subSet(this.f11303c, this.f11304d));
        }
        return this.f11302b;
    }

    @Override // e.a.a.d.b.m
    public boolean a(d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.q()) {
            dVar.a(false);
        }
        synchronized (this.f11311k) {
            if (!this.f11301a.remove(dVar)) {
                return false;
            }
            this.f11307g.decrementAndGet();
            return true;
        }
    }

    @Override // e.a.a.d.b.m
    public d c() {
        Collection<d> collection = this.f11301a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f11308h == 4) {
            return (d) ((LinkedList) this.f11301a).peekLast();
        }
        return (d) ((SortedSet) this.f11301a).last();
    }

    @Override // e.a.a.d.b.m
    public boolean c(d dVar) {
        Collection<d> collection = this.f11301a;
        return collection != null && collection.contains(dVar);
    }

    public f(Collection<d> collection) {
        this.f11307g = new AtomicInteger(0);
        this.f11308h = 0;
        this.f11311k = new Object();
        a(collection);
    }

    @Override // e.a.a.d.b.m
    public m a(long j2, long j3) {
        Collection<d> c2 = c(j2, j3);
        if (c2 == null || c2.isEmpty()) {
            return null;
        }
        return new f(new LinkedList(c2));
    }

    private d a(String str) {
        return new e(str);
    }

    public f(boolean z) {
        this(0, z);
    }

    @Override // e.a.a.d.b.m
    public d a() {
        Collection<d> collection = this.f11301a;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (this.f11308h == 4) {
            return (d) ((LinkedList) this.f11301a).peek();
        }
        return (d) ((SortedSet) this.f11301a).first();
    }

    @Override // e.a.a.d.b.m
    public void a(boolean z) {
        this.f11310j = z;
        this.f11304d = null;
        this.f11303c = null;
        if (this.f11302b == null) {
            this.f11302b = new f(z);
            this.f11302b.f11311k = this.f11311k;
        }
        this.f11302b.b(z);
    }

    @Override // e.a.a.d.b.m
    public void a(m.b<? super d, ?> bVar) {
        bVar.b();
        Iterator<d> it = this.f11301a.iterator();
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
                    this.f11307g.decrementAndGet();
                } else if (a2 == 3) {
                    it.remove();
                    this.f11307g.decrementAndGet();
                    break;
                }
            }
        }
        bVar.a();
    }

    private void b(boolean z) {
        this.f11309i.a(z);
        this.f11310j = z;
    }

    @Override // e.a.a.d.b.m
    public void b(m.b<? super d, ?> bVar) {
        synchronized (this.f11311k) {
            a(bVar);
        }
    }

    @Override // e.a.a.d.b.m
    public Object b() {
        return this.f11311k;
    }
}
