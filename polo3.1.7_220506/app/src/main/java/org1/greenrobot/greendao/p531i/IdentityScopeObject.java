package org1.greenrobot.greendao.p531i;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: h.a.b.i.c */
/* loaded from: classes2.dex */
public class IdentityScopeObject<K, T> implements IdentityScope<K, T> {

    /* renamed from: a */
    public final HashMap<K, Reference<T>> f21026a = new HashMap<>();

    /* renamed from: b */
    public final ReentrantLock f21027b = new ReentrantLock();

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    /* renamed from: a */
    public T mo206a(K k) {
        Reference<T> reference = this.f21026a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    /* renamed from: a */
    public void mo207a(int i) {
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public T get(K k) {
        this.f21027b.lock();
        try {
            Reference<T> reference = this.f21026a.get(k);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f21027b.unlock();
        }
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public void lock() {
        this.f21027b.lock();
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public void put(K k, T t) {
        this.f21027b.lock();
        try {
            this.f21026a.put(k, new WeakReference(t));
        } finally {
            this.f21027b.unlock();
        }
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public void remove(K k) {
        this.f21027b.lock();
        try {
            this.f21026a.remove(k);
        } finally {
            this.f21027b.unlock();
        }
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public void unlock() {
        this.f21027b.unlock();
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    /* renamed from: a */
    public void mo205a(K k, T t) {
        this.f21026a.put(k, new WeakReference(t));
    }
}
