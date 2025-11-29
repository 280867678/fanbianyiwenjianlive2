package p468j.p469a.p470a.p471h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: j.a.a.h.c */
/* loaded from: classes2.dex */
public class C7990c<K, T> implements AbstractC7988a<K, T> {

    /* renamed from: a */
    private final HashMap<K, Reference<T>> f31221a = new HashMap<>();

    /* renamed from: b */
    private final ReentrantLock f31222b = new ReentrantLock();

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: a */
    public void mo460a(K k, T t) {
        this.f31221a.put(k, new WeakReference(t));
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: b */
    public T mo459b(K k) {
        Reference<T> reference = this.f31221a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: c */
    public void mo458c(int i) {
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    public T get(K k) {
        this.f31222b.lock();
        try {
            Reference<T> reference = this.f31221a.get(k);
            if (reference == null) {
                return null;
            }
            return reference.get();
        } finally {
            this.f31222b.unlock();
        }
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    public void lock() {
        this.f31222b.lock();
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    public void put(K k, T t) {
        this.f31222b.lock();
        try {
            this.f31221a.put(k, new WeakReference(t));
        } finally {
            this.f31222b.unlock();
        }
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    public void unlock() {
        this.f31222b.unlock();
    }
}
