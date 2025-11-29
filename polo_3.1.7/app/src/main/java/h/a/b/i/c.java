package h.a.b.i;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: IdentityScopeObject.java */
/* loaded from: classes2.dex */
public class c<K, T> implements a<K, T> {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<K, Reference<T>> f14730a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f14731b = new ReentrantLock();

    @Override // h.a.b.i.a
    public T a(K k) {
        Reference<T> reference = this.f14730a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // h.a.b.i.a
    public void a(int i2) {
    }

    @Override // h.a.b.i.a
    public T get(K k) {
        this.f14731b.lock();
        try {
            Reference<T> reference = this.f14730a.get(k);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f14731b.unlock();
        }
    }

    @Override // h.a.b.i.a
    public void lock() {
        this.f14731b.lock();
    }

    @Override // h.a.b.i.a
    public void put(K k, T t) {
        this.f14731b.lock();
        try {
            this.f14730a.put(k, new WeakReference(t));
        } finally {
            this.f14731b.unlock();
        }
    }

    @Override // h.a.b.i.a
    public void remove(K k) {
        this.f14731b.lock();
        try {
            this.f14730a.remove(k);
        } finally {
            this.f14731b.unlock();
        }
    }

    @Override // h.a.b.i.a
    public void unlock() {
        this.f14731b.unlock();
    }

    @Override // h.a.b.i.a
    public void a(K k, T t) {
        this.f14730a.put(k, new WeakReference(t));
    }
}
