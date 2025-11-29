package p465j.p466a.p467a.p468h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: j.a.a.h.c */
/* loaded from: classes2.dex */
public class C7597c<K, T> implements AbstractC7595a<K, T> {

    /* renamed from: a */
    private final HashMap<K, Reference<T>> f27500a = new HashMap<>();

    /* renamed from: b */
    private final ReentrantLock f27501b = new ReentrantLock();

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: a */
    public void mo26158a(K k, T t) {
        this.f27500a.put(k, new WeakReference(t));
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: b */
    public T mo26159b(K k) {
        Reference<T> reference = this.f27500a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: c */
    public void mo26160c(int i) {
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    public T get(K k) {
        this.f27501b.lock();
        try {
            Reference<T> reference = this.f27500a.get(k);
            if (reference == null) {
                return null;
            }
            return reference.get();
        } finally {
            this.f27501b.unlock();
        }
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    public void lock() {
        this.f27501b.lock();
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    public void put(K k, T t) {
        this.f27501b.lock();
        try {
            this.f27500a.put(k, new WeakReference(t));
        } finally {
            this.f27501b.unlock();
        }
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    public void unlock() {
        this.f27501b.unlock();
    }
}
