package p462j.p463a.p464a.p465h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
import p462j.p463a.p464a.p466i.C7628c;

/* renamed from: j.a.a.h.b */
/* loaded from: classes2.dex */
public class C7623b<T> implements AbstractC7622a<Long, T> {

    /* renamed from: a */
    private final C7628c<Reference<T>> f30347a = new C7628c<>();

    /* renamed from: b */
    private final ReentrantLock f30348b = new ReentrantLock();

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: c */
    public void mo426c(int i) {
        this.f30347a.m419c(i);
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: d */
    public T get(Long l) {
        return m435e(l.longValue());
    }

    /* renamed from: e */
    public T m435e(long j) {
        this.f30348b.lock();
        try {
            Reference<T> m421a = this.f30347a.m421a(j);
            if (m421a == null) {
                return null;
            }
            return m421a.get();
        } finally {
            this.f30348b.unlock();
        }
    }

    /* renamed from: f */
    public T m434f(long j) {
        Reference<T> m421a = this.f30347a.m421a(j);
        if (m421a != null) {
            return m421a.get();
        }
        return null;
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: g */
    public T mo427b(Long l) {
        return m434f(l.longValue());
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: h */
    public void put(Long l, T t) {
        m431i(l.longValue(), t);
    }

    /* renamed from: i */
    public void m431i(long j, T t) {
        this.f30348b.lock();
        try {
            this.f30347a.m420b(j, new WeakReference(t));
        } finally {
            this.f30348b.unlock();
        }
    }

    /* renamed from: j */
    public void m430j(long j, T t) {
        this.f30347a.m420b(j, new WeakReference(t));
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    /* renamed from: k */
    public void mo428a(Long l, T t) {
        m430j(l.longValue(), t);
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    public void lock() {
        this.f30348b.lock();
    }

    @Override // p462j.p463a.p464a.p465h.AbstractC7622a
    public void unlock() {
        this.f30348b.unlock();
    }
}
