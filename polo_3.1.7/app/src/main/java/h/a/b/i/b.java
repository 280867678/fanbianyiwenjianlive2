package h.a.b.i;

import h.a.b.j.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: IdentityScopeLong.java */
/* loaded from: classes2.dex */
public class b<T> implements a<Long, T> {

    /* renamed from: a  reason: collision with root package name */
    public final c<Reference<T>> f14728a = new c<>();

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f14729b = new ReentrantLock();

    /* renamed from: b */
    public T a(Long l) {
        return b(l.longValue());
    }

    /* renamed from: c */
    public void remove(Long l) {
        this.f14729b.lock();
        try {
            this.f14728a.b(l.longValue());
        } finally {
            this.f14729b.unlock();
        }
    }

    @Override // h.a.b.i.a
    public void lock() {
        this.f14729b.lock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h.a.b.i.a
    public /* bridge */ /* synthetic */ void put(Long l, Object obj) {
        a2(l, (Long) obj);
    }

    @Override // h.a.b.i.a
    public void unlock() {
        this.f14729b.unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h.a.b.i.a
    public /* bridge */ /* synthetic */ void a(Long l, Object obj) {
        b(l, (Long) obj);
    }

    public T b(long j) {
        Reference<T> a2 = this.f14728a.a(j);
        if (a2 != null) {
            return a2.get();
        }
        return null;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public T get(Long l) {
        return a(l.longValue());
    }

    public T a(long j) {
        this.f14729b.lock();
        try {
            Reference<T> a2 = this.f14728a.a(j);
            if (a2 != null) {
                return a2.get();
            }
            return null;
        } finally {
            this.f14729b.unlock();
        }
    }

    public void b(Long l, T t) {
        b(l.longValue(), (long) t);
    }

    public void b(long j, T t) {
        this.f14728a.a(j, new WeakReference(t));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void a2(Long l, T t) {
        a(l.longValue(), (long) t);
    }

    public void a(long j, T t) {
        this.f14729b.lock();
        try {
            this.f14728a.a(j, new WeakReference(t));
        } finally {
            this.f14729b.unlock();
        }
    }

    @Override // h.a.b.i.a
    public void a(int i2) {
        this.f14728a.a(i2);
    }
}
