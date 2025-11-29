package p468j.p469a.p470a.p471h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
import p468j.p469a.p470a.p472i.C7994c;

/* renamed from: j.a.a.h.b */
/* loaded from: classes2.dex */
public class C7989b<T> implements AbstractC7988a<Long, T> {

    /* renamed from: a */
    private final C7994c<Reference<T>> f31219a = new C7994c<>();

    /* renamed from: b */
    private final ReentrantLock f31220b = new ReentrantLock();

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: c */
    public void mo458c(int i) {
        this.f31219a.m451c(i);
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: d */
    public T get(Long l) {
        return m467e(l.longValue());
    }

    /* renamed from: e */
    public T m467e(long j) {
        this.f31220b.lock();
        try {
            Reference<T> m453a = this.f31219a.m453a(j);
            if (m453a == null) {
                return null;
            }
            return m453a.get();
        } finally {
            this.f31220b.unlock();
        }
    }

    /* renamed from: f */
    public T m466f(long j) {
        Reference<T> m453a = this.f31219a.m453a(j);
        if (m453a != null) {
            return m453a.get();
        }
        return null;
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: g */
    public T mo459b(Long l) {
        return m466f(l.longValue());
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: h */
    public void put(Long l, T t) {
        m463i(l.longValue(), t);
    }

    /* renamed from: i */
    public void m463i(long j, T t) {
        this.f31220b.lock();
        try {
            this.f31219a.m452b(j, new WeakReference(t));
        } finally {
            this.f31220b.unlock();
        }
    }

    /* renamed from: j */
    public void m462j(long j, T t) {
        this.f31219a.m452b(j, new WeakReference(t));
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    /* renamed from: k */
    public void mo460a(Long l, T t) {
        m462j(l.longValue(), t);
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    public void lock() {
        this.f31220b.lock();
    }

    @Override // p468j.p469a.p470a.p471h.AbstractC7988a
    public void unlock() {
        this.f31220b.unlock();
    }
}
