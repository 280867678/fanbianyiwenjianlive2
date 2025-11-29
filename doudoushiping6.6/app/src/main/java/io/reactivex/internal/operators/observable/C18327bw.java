package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17883k;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.observers.C18560l;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.operators.observable.bw */
/* loaded from: classes3.dex */
public final class C18327bw<T, B, V> extends AbstractC18238a<T, AbstractC18590z<T>> {

    /* renamed from: b */
    final AbstractC17740ae<B> f58277b;

    /* renamed from: c */
    final AbstractC17774h<? super B, ? extends AbstractC17740ae<V>> f58278c;

    /* renamed from: d */
    final int f58279d;

    public C18327bw(AbstractC17740ae<T> aeVar, AbstractC17740ae<B> aeVar2, AbstractC17774h<? super B, ? extends AbstractC17740ae<V>> hVar, int i) {
        super(aeVar);
        this.f58277b = aeVar2;
        this.f58278c = hVar;
        this.f58279d = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super AbstractC18590z<T>> agVar) {
        this.f58049a.subscribe(new C18330c(new C18560l(agVar), this.f58277b, this.f58278c, this.f58279d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.bw$c */
    /* loaded from: classes.dex */
    public static final class C18330c<T, B, V> extends AbstractC17883k<T, Object, AbstractC18590z<T>> implements AbstractC17789b {

        /* renamed from: K */
        final AbstractC17740ae<B> f58284K;

        /* renamed from: L */
        final AbstractC17774h<? super B, ? extends AbstractC17740ae<V>> f58285L;

        /* renamed from: M */
        final int f58286M;

        /* renamed from: O */
        AbstractC17789b f58288O;

        /* renamed from: P */
        final AtomicReference<AbstractC17789b> f58289P = new AtomicReference<>();

        /* renamed from: R */
        final AtomicLong f58291R = new AtomicLong();

        /* renamed from: N */
        final C17788a f58287N = new C17788a();

        /* renamed from: Q */
        final List<UnicastSubject<T>> f58290Q = new ArrayList();

        @Override // io.reactivex.internal.observers.AbstractC17883k, io.reactivex.internal.util.AbstractC18529j
        /* renamed from: a */
        public void mo16550a(AbstractC17742ag<? super AbstractC18590z<T>> agVar, Object obj) {
        }

        C18330c(AbstractC17742ag<? super AbstractC18590z<T>> agVar, AbstractC17740ae<B> aeVar, AbstractC17774h<? super B, ? extends AbstractC17740ae<V>> hVar, int i) {
            super(agVar, new MpscLinkedQueue());
            this.f58284K = aeVar;
            this.f58285L = hVar;
            this.f58286M = i;
            this.f58291R.lazySet(1L);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58288O, bVar)) {
                this.f58288O = bVar;
                this.f56532a.onSubscribe(this);
                if (!this.f56534c) {
                    C18329b bVar2 = new C18329b(this);
                    if (this.f58289P.compareAndSet(null, bVar2)) {
                        this.f58291R.getAndIncrement();
                        this.f58284K.subscribe(bVar2);
                    }
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (m16915d()) {
                for (UnicastSubject<T> unicastSubject : this.f58290Q) {
                    unicastSubject.onNext(t);
                }
                if (mo16551a(-1) == 0) {
                    return;
                }
            } else {
                this.f56533b.offer(NotificationLite.next(t));
                if (!mo16548c()) {
                    return;
                }
            }
            m16712g();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f56535d) {
                C17793a.m17090a(th);
                return;
            }
            this.f56536e = th;
            this.f56535d = true;
            if (mo16548c()) {
                m16712g();
            }
            if (this.f58291R.decrementAndGet() == 0) {
                this.f58287N.dispose();
            }
            this.f56532a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f56535d) {
                this.f56535d = true;
                if (mo16548c()) {
                    m16712g();
                }
                if (this.f58291R.decrementAndGet() == 0) {
                    this.f58287N.dispose();
                }
                this.f56532a.onComplete();
            }
        }

        /* renamed from: a */
        void m16714a(Throwable th) {
            this.f58288O.dispose();
            this.f58287N.dispose();
            onError(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56534c = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56534c;
        }

        /* renamed from: f */
        void m16713f() {
            this.f58287N.dispose();
            DisposableHelper.dispose(this.f58289P);
        }

        /* renamed from: g */
        void m16712g() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f56533b;
            AbstractC17742ag<? super V> agVar = this.f56532a;
            List<UnicastSubject<T>> list = this.f58290Q;
            int i = 1;
            while (true) {
                boolean z = this.f56535d;
                Object poll = mpscLinkedQueue.poll();
                boolean z2 = poll == null;
                if (z && z2) {
                    m16713f();
                    Throwable th = this.f56536e;
                    if (th != null) {
                        for (UnicastSubject<T> unicastSubject : list) {
                            unicastSubject.onError(th);
                        }
                    } else {
                        for (UnicastSubject<T> unicastSubject2 : list) {
                            unicastSubject2.onComplete();
                        }
                    }
                    list.clear();
                    return;
                } else if (z2) {
                    i = mo16551a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (poll instanceof C18331d) {
                    C18331d dVar = (C18331d) poll;
                    if (dVar.f58292a != null) {
                        if (list.remove(dVar.f58292a)) {
                            dVar.f58292a.onComplete();
                            if (this.f58291R.decrementAndGet() == 0) {
                                m16713f();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f56534c) {
                        UnicastSubject<T> i2 = UnicastSubject.m15590i(this.f58286M);
                        list.add(i2);
                        agVar.onNext(i2);
                        try {
                            AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f58285L.apply((B) dVar.f58293b), "The ObservableSource supplied is null");
                            C18328a aVar = new C18328a(this, i2);
                            if (this.f58287N.mo16997a(aVar)) {
                                this.f58291R.getAndIncrement();
                                aeVar.subscribe(aVar);
                            }
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            this.f56534c = true;
                            agVar.onError(th2);
                        }
                    }
                } else {
                    for (UnicastSubject<T> unicastSubject3 : list) {
                        unicastSubject3.onNext((T) NotificationLite.getValue(poll));
                    }
                }
            }
        }

        /* renamed from: a */
        void m16715a(B b) {
            this.f56533b.offer(new C18331d(null, b));
            if (mo16548c()) {
                m16712g();
            }
        }

        /* renamed from: a */
        void m16716a(C18328a<T, V> aVar) {
            this.f58287N.mo16993c(aVar);
            this.f56533b.offer(new C18331d(aVar.f58281b, null));
            if (mo16548c()) {
                m16712g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.bw$d */
    /* loaded from: classes.dex */
    public static final class C18331d<T, B> {

        /* renamed from: a */
        final UnicastSubject<T> f58292a;

        /* renamed from: b */
        final B f58293b;

        C18331d(UnicastSubject<T> unicastSubject, B b) {
            this.f58292a = unicastSubject;
            this.f58293b = b;
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bw$b */
    /* loaded from: classes.dex */
    static final class C18329b<T, B> extends AbstractC18552d<B> {

        /* renamed from: a */
        final C18330c<T, B, ?> f58283a;

        C18329b(C18330c<T, B, ?> cVar) {
            this.f58283a = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(B b) {
            this.f58283a.m16715a((C18330c<T, B, ?>) b);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58283a.m16714a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58283a.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.bw$a */
    /* loaded from: classes.dex */
    public static final class C18328a<T, V> extends AbstractC18552d<V> {

        /* renamed from: a */
        final C18330c<T, ?, V> f58280a;

        /* renamed from: b */
        final UnicastSubject<T> f58281b;

        /* renamed from: c */
        boolean f58282c;

        C18328a(C18330c<T, ?, V> cVar, UnicastSubject<T> unicastSubject) {
            this.f58280a = cVar;
            this.f58281b = unicastSubject;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(V v) {
            dispose();
            onComplete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58282c) {
                C17793a.m17090a(th);
                return;
            }
            this.f58282c = true;
            this.f58280a.m16714a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58282c) {
                this.f58282c = true;
                this.f58280a.m16716a((C18328a) this);
            }
        }
    }
}
