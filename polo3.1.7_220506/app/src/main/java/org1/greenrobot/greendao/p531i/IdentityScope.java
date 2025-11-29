package org1.greenrobot.greendao.p531i;

/* renamed from: h.a.b.i.a */
/* loaded from: classes2.dex */
public interface IdentityScope<K, T> {
    /* renamed from: a */
    T mo206a(K k);

    /* renamed from: a */
    void mo207a(int i);

    /* renamed from: a */
    void mo205a(K k, T t);

    T get(K k);

    void lock();

    void put(K k, T t);

    void remove(K k);

    void unlock();
}
