package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class UnicastSubject<T> extends AbstractC18578c<T> {

    /* renamed from: a */
    final C18470a<T> f59157a;

    /* renamed from: b */
    final AtomicReference<AbstractC17742ag<? super T>> f59158b;

    /* renamed from: c */
    final AtomicReference<Runnable> f59159c;

    /* renamed from: d */
    final boolean f59160d;

    /* renamed from: e */
    volatile boolean f59161e;

    /* renamed from: f */
    volatile boolean f59162f;

    /* renamed from: g */
    Throwable f59163g;

    /* renamed from: h */
    final AtomicBoolean f59164h;

    /* renamed from: i */
    final BasicIntQueueDisposable<T> f59165i;

    /* renamed from: j */
    boolean f59166j;

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> UnicastSubject<T> m15598a() {
        return new UnicastSubject<>(m15232d(), true);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: i */
    public static <T> UnicastSubject<T> m15590i(int i) {
        return new UnicastSubject<>(i, true);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> UnicastSubject<T> m15597a(int i, Runnable runnable) {
        return new UnicastSubject<>(i, runnable, true);
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public static <T> UnicastSubject<T> m15596a(int i, Runnable runnable, boolean z) {
        return new UnicastSubject<>(i, runnable, z);
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: b */
    public static <T> UnicastSubject<T> m15593b(boolean z) {
        return new UnicastSubject<>(m15232d(), z);
    }

    UnicastSubject(int i, boolean z) {
        this.f59157a = new C18470a<>(C17871a.m16936a(i, "capacityHint"));
        this.f59159c = new AtomicReference<>();
        this.f59160d = z;
        this.f59158b = new AtomicReference<>();
        this.f59164h = new AtomicBoolean();
        this.f59165i = new UnicastQueueDisposable();
    }

    UnicastSubject(int i, Runnable runnable) {
        this(i, runnable, true);
    }

    UnicastSubject(int i, Runnable runnable, boolean z) {
        this.f59157a = new C18470a<>(C17871a.m16936a(i, "capacityHint"));
        this.f59159c = new AtomicReference<>(C17871a.m16931a(runnable, "onTerminate"));
        this.f59160d = z;
        this.f59158b = new AtomicReference<>();
        this.f59164h = new AtomicBoolean();
        this.f59165i = new UnicastQueueDisposable();
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        if (this.f59164h.get() || !this.f59164h.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), agVar);
            return;
        }
        agVar.onSubscribe(this.f59165i);
        this.f59158b.lazySet(agVar);
        if (this.f59161e) {
            this.f59158b.lazySet(null);
        } else {
            m15599U();
        }
    }

    /* renamed from: T */
    void m15600T() {
        Runnable runnable = this.f59159c.get();
        if (runnable != null && this.f59159c.compareAndSet(runnable, null)) {
            runnable.run();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59162f || this.f59161e) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f59162f && !this.f59161e) {
            this.f59157a.offer(t);
            m15599U();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59162f || this.f59161e) {
            C17793a.m17090a(th);
            return;
        }
        this.f59163g = th;
        this.f59162f = true;
        m15600T();
        m15599U();
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f59162f && !this.f59161e) {
            this.f59162f = true;
            m15600T();
            m15599U();
        }
    }

    /* renamed from: b */
    void m15594b(AbstractC17742ag<? super T> agVar) {
        C18470a<T> aVar = this.f59157a;
        boolean z = !this.f59160d;
        boolean z2 = true;
        int i = 1;
        while (!this.f59161e) {
            boolean z3 = this.f59162f;
            Object obj = (T) this.f59157a.poll();
            boolean z4 = obj == null;
            if (z3) {
                if (z && z2) {
                    if (!m15595a((AbstractC17831o) aVar, (AbstractC17742ag) agVar)) {
                        z2 = false;
                    } else {
                        return;
                    }
                }
                if (z4) {
                    m15591h((AbstractC17742ag) agVar);
                    return;
                }
            }
            if (z4) {
                i = this.f59165i.addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                agVar.onNext(obj);
            }
        }
        this.f59158b.lazySet(null);
        aVar.clear();
    }

    /* renamed from: g */
    void m15592g(AbstractC17742ag<? super T> agVar) {
        C18470a<T> aVar = this.f59157a;
        int i = 1;
        boolean z = !this.f59160d;
        while (!this.f59161e) {
            boolean z2 = this.f59162f;
            if (!z || !z2 || !m15595a((AbstractC17831o) aVar, (AbstractC17742ag) agVar)) {
                agVar.onNext(null);
                if (z2) {
                    m15591h((AbstractC17742ag) agVar);
                    return;
                }
                i = this.f59165i.addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                return;
            }
        }
        this.f59158b.lazySet(null);
        aVar.clear();
    }

    /* renamed from: h */
    void m15591h(AbstractC17742ag<? super T> agVar) {
        this.f59158b.lazySet(null);
        Throwable th = this.f59163g;
        if (th != null) {
            agVar.onError(th);
        } else {
            agVar.onComplete();
        }
    }

    /* renamed from: a */
    boolean m15595a(AbstractC17831o<T> oVar, AbstractC17742ag<? super T> agVar) {
        Throwable th = this.f59163g;
        if (th == null) {
            return false;
        }
        this.f59158b.lazySet(null);
        oVar.clear();
        agVar.onError(th);
        return true;
    }

    /* renamed from: U */
    void m15599U() {
        if (this.f59165i.getAndIncrement() == 0) {
            AbstractC17742ag<? super T> agVar = this.f59158b.get();
            int i = 1;
            while (agVar == null) {
                i = this.f59165i.addAndGet(-i);
                if (i != 0) {
                    agVar = this.f59158b.get();
                } else {
                    return;
                }
            }
            if (this.f59166j) {
                m15592g((AbstractC17742ag) agVar);
            } else {
                m15594b((AbstractC17742ag) agVar);
            }
        }
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: b */
    public boolean mo15571b() {
        return this.f59158b.get() != null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    @AbstractC17759f
    /* renamed from: S */
    public Throwable mo15573S() {
        if (this.f59162f) {
            return this.f59163g;
        }
        return null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: c */
    public boolean mo15570c() {
        return this.f59162f && this.f59163g != null;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: R */
    public boolean mo15574R() {
        return this.f59162f && this.f59163g == null;
    }

    /* loaded from: classes.dex */
    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        UnicastQueueDisposable() {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.f59166j = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            return UnicastSubject.this.f59157a.poll();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return UnicastSubject.this.f59157a.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            UnicastSubject.this.f59157a.clear();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!UnicastSubject.this.f59161e) {
                UnicastSubject unicastSubject = UnicastSubject.this;
                unicastSubject.f59161e = true;
                unicastSubject.m15600T();
                UnicastSubject.this.f59158b.lazySet(null);
                if (UnicastSubject.this.f59165i.getAndIncrement() == 0) {
                    UnicastSubject.this.f59158b.lazySet(null);
                    UnicastSubject.this.f59157a.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return UnicastSubject.this.f59161e;
        }
    }
}
