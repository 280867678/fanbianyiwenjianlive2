package org1.greenrobot.greendao.p531i;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
import org1.greenrobot.greendao.p532j.LongHashMap;

/* renamed from: h.a.b.i.b */
/* loaded from: classes2.dex */
public class IdentityScopeLong<T> implements IdentityScope<Long, T> {

    /* renamed from: a */
    public final LongHashMap<Reference<T>> f21024a = new LongHashMap<>();

    /* renamed from: b */
    public final ReentrantLock f21025b = new ReentrantLock();

    /* renamed from: b */
    public T mo206a(Long l) {
        return m212b(l.longValue());
    }

    /* renamed from: c */
    public void remove(Long l) {
        this.f21025b.lock();
        try {
            this.f21024a.m197b(l.longValue());
        } finally {
            this.f21025b.unlock();
        }
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public void lock() {
        this.f21025b.lock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public /* bridge */ /* synthetic */ void put(Long l, Object obj) {
        m213a(l, (Long) obj);
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    public void unlock() {
        this.f21025b.unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p522h.p523a.p528b.p531i.IdentityScope
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo205a(Long l, Object obj) {
        m209b(l, (Long) obj);
    }

    /* renamed from: b */
    public T m212b(long j) {
        Reference<T> a = this.f21024a.m200a(j);
        if (a != null) {
            return a.get();
        }
        return null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public T get(Long l) {
        return m216a(l.longValue());
    }

    /* renamed from: a */
    public T m216a(long j) {
        this.f21025b.lock();
        try {
            Reference<T> a = this.f21024a.m200a(j);
            if (a != null) {
                return a.get();
            }
            return null;
        } finally {
            this.f21025b.unlock();
        }
    }

    /* renamed from: b */
    public void m209b(Long l, T t) {
        m211b(l.longValue(), (long) t);
    }

    /* renamed from: b */
    public void m211b(long j, T t) {
        this.f21024a.m199a(j, new WeakReference(t));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void m213a(Long l, T t) {
        m215a(l.longValue(), (long) t);
    }

    /* renamed from: a */
    public void m215a(long j, T t) {
        this.f21025b.lock();
        try {
            this.f21024a.m199a(j, new WeakReference(t));
        } finally {
            this.f21025b.unlock();
        }
    }

    @Override // p522h.p523a.p528b.p531i.IdentityScope
    /* renamed from: a */
    public void mo207a(int i) {
        this.f21024a.m201a(i);
    }
}
