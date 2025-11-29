package org.apache.http.pool;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Future;
import org.apache.http.pool.PoolEntry;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public abstract class RouteSpecificPool<T, C, E extends PoolEntry<T, C>> {

    /* renamed from: a */
    public final T f44162a;

    /* renamed from: b */
    public final Set<E> f44163b = new HashSet();

    /* renamed from: c */
    public final LinkedList<E> f44164c = new LinkedList<>();

    /* renamed from: d */
    public final LinkedList<Future<E>> f44165d = new LinkedList<>();

    public RouteSpecificPool(T t) {
        this.f44162a = t;
    }

    /* renamed from: a */
    public int m559a() {
        return this.f44164c.size() + this.f44163b.size();
    }

    /* renamed from: b */
    public int m554b() {
        return this.f44164c.size();
    }

    /* renamed from: b */
    public abstract E mo553b(C c);

    /* renamed from: c */
    public E m550c(Object obj) {
        if (this.f44164c.isEmpty()) {
            return null;
        }
        if (obj != null) {
            Iterator<E> it = this.f44164c.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (obj.equals(next.m566f())) {
                    it.remove();
                    this.f44163b.add(next);
                    return next;
                }
            }
        }
        Iterator<E> it2 = this.f44164c.iterator();
        while (it2.hasNext()) {
            E next2 = it2.next();
            if (next2.m566f() == null) {
                it2.remove();
                this.f44163b.add(next2);
                return next2;
            }
        }
        return null;
    }

    /* renamed from: d */
    public int m549d() {
        return this.f44163b.size();
    }

    /* renamed from: e */
    public int m548e() {
        return this.f44165d.size();
    }

    /* renamed from: f */
    public Future<E> m547f() {
        return this.f44165d.poll();
    }

    /* renamed from: g */
    public void m546g() {
        Iterator<Future<E>> it = this.f44165d.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
        this.f44165d.clear();
        Iterator<E> it2 = this.f44164c.iterator();
        while (it2.hasNext()) {
            it2.next().mo574a();
        }
        this.f44164c.clear();
        for (E e : this.f44163b) {
            e.mo574a();
        }
        this.f44163b.clear();
    }

    public String toString() {
        return "[route: " + this.f44162a + "][leased: " + this.f44163b.size() + "][available: " + this.f44164c.size() + "][pending: " + this.f44165d.size() + "]";
    }

    /* renamed from: a */
    public boolean m556a(E e) {
        Args.m475a(e, "Pool entry");
        return this.f44164c.remove(e) || this.f44163b.remove(e);
    }

    /* renamed from: b */
    public void m552b(Future<E> future) {
        if (future != null) {
            this.f44165d.remove(future);
        }
    }

    /* renamed from: a */
    public void m555a(E e, boolean z) {
        Args.m475a(e, "Pool entry");
        Asserts.m466a(this.f44163b.remove(e), "Entry %s has not been leased from this pool", e);
        if (z) {
            this.f44164c.addFirst(e);
        }
    }

    /* renamed from: a */
    public E m558a(C c) {
        E b = mo553b((RouteSpecificPool<T, C, E>) c);
        this.f44163b.add(b);
        return b;
    }

    /* renamed from: a */
    public void m557a(Future<E> future) {
        if (future != null) {
            this.f44165d.add(future);
        }
    }

    /* renamed from: c */
    public E m551c() {
        if (this.f44164c.isEmpty()) {
            return null;
        }
        return this.f44164c.getLast();
    }
}
