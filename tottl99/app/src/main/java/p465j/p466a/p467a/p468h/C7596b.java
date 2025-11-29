package p465j.p466a.p467a.p468h;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
import p465j.p466a.p467a.p469i.C7601c;

/* renamed from: j.a.a.h.b */
/* loaded from: classes2.dex */
public class C7596b<T> implements AbstractC7595a<Long, T> {

    /* renamed from: a */
    private final C7601c<Reference<T>> f27498a = new C7601c<>();

    /* renamed from: b */
    private final ReentrantLock f27499b = new ReentrantLock();

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: c */
    public void mo26160c(int i) {
        this.f27498a.mo26219c(i);
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: d */
    public T get(Long l) {
        return mo26166e(l.longValue());
    }

    /* renamed from: e */
    public T mo26166e(long j) {
        this.f27499b.lock();
        try {
            Reference<T> mo26217a = this.f27498a.mo26217a(j);
            if (mo26217a == null) {
                return null;
            }
            return mo26217a.get();
        } finally {
            this.f27499b.unlock();
        }
    }

    /* renamed from: f */
    public T mo26167f(long j) {
        Reference<T> mo26217a = this.f27498a.mo26217a(j);
        if (mo26217a != null) {
            return mo26217a.get();
        }
        return null;
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: g */
    public T mo26159b(Long l) {
        return mo26167f(l.longValue());
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: h */
    public void put(Long l, T t) {
        mo26170i(l.longValue(), t);
    }

    /* renamed from: i */
    public void mo26170i(long j, T t) {
        this.f27499b.lock();
        try {
            this.f27498a.mo26218b(j, new WeakReference(t));
        } finally {
            this.f27499b.unlock();
        }
    }

    /* renamed from: j */
    public void mo26171j(long j, T t) {
        this.f27498a.mo26218b(j, new WeakReference(t));
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    /* renamed from: k */
    public void mo26158a(Long l, T t) {
        mo26171j(l.longValue(), t);
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    public void lock() {
        this.f27499b.lock();
    }

    @Override // p465j.p466a.p467a.p468h.AbstractC7595a
    public void unlock() {
        this.f27499b.unlock();
    }
}
