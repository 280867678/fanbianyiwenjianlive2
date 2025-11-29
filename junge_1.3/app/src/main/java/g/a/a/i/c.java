package g.a.a.i;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class c<K, T> implements a<K, T> {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<K, Reference<T>> f3500a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f3501b = new ReentrantLock();

    @Override // g.a.a.i.a
    public void a(K k, T t) {
        this.f3500a.put(k, new WeakReference(t));
    }

    @Override // g.a.a.i.a
    public boolean b(K k, T t) {
        boolean z;
        this.f3501b.lock();
        try {
            if (get(k) != t || t == null) {
                z = false;
            } else {
                remove(k);
                z = true;
            }
            return z;
        } finally {
            this.f3501b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void c() {
        this.f3501b.unlock();
    }

    @Override // g.a.a.i.a
    public void clear() {
        this.f3501b.lock();
        try {
            this.f3500a.clear();
        } finally {
            this.f3501b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void d(Iterable<K> iterable) {
        this.f3501b.lock();
        try {
            for (K k : iterable) {
                this.f3500a.remove(k);
            }
        } finally {
            this.f3501b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void e() {
        this.f3501b.lock();
    }

    @Override // g.a.a.i.a
    public T f(K k) {
        Reference<T> reference = this.f3500a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // g.a.a.i.a
    public void g(int i) {
    }

    @Override // g.a.a.i.a
    public T get(K k) {
        this.f3501b.lock();
        try {
            Reference<T> reference = this.f3500a.get(k);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f3501b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void put(K k, T t) {
        this.f3501b.lock();
        try {
            this.f3500a.put(k, new WeakReference(t));
        } finally {
            this.f3501b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void remove(K k) {
        this.f3501b.lock();
        try {
            this.f3500a.remove(k);
        } finally {
            this.f3501b.unlock();
        }
    }
}
