package p462j.p463a.p464a.p465h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: j.a.a.h.c */
/* loaded from: classes2.dex */
public class C7624c<K, T> implements AbstractC7622a<K, T> {

    /* renamed from: a */
    private final HashMap<K, Reference<T>> f30349a = new HashMap<>();

    /* renamed from: b */
    private final ReentrantLock f30350b = new ReentrantLock();

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: a */
    public void mo428a(K k, T t) {
        this.f30349a.put(k, new WeakReference(t));
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: b */
    public T mo427b(K k) {
        Reference<T> reference = this.f30349a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: c */
    public void mo426c(int i) {
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    public T get(K k) {
        this.f30350b.lock();
        try {
            Reference<T> reference = this.f30349a.get(k);
            if (reference == null) {
                return null;
            }
            return reference.get();
        } finally {
            this.f30350b.unlock();
        }
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    public void lock() {
        this.f30350b.lock();
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    public void put(K k, T t) {
        this.f30350b.lock();
        try {
            this.f30349a.put(k, new WeakReference(t));
        } finally {
            this.f30350b.unlock();
        }
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    public void unlock() {
        this.f30350b.unlock();
    }
}
