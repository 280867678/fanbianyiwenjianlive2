package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

@AbstractC17757d
/* loaded from: classes2.dex */
public final class FlowableSwitchMapSingle<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC18536j<T> f57696b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> f57697c;

    /* renamed from: d */
    final boolean f57698d;

    public FlowableSwitchMapSingle(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z) {
        this.f57696b = jVar;
        this.f57697c = hVar;
        this.f57698d = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57696b.m16385a((AbstractC18541o) new SwitchMapSingleSubscriber(cVar, this.f57697c, this.f57698d));
    }

    /* loaded from: classes.dex */
    static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        static final SwitchMapSingleObserver<Object> INNER_DISPOSED = new SwitchMapSingleObserver<>(null);
        private static final long serialVersionUID = -5402190102429853762L;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final AbstractC20360c<? super R> downstream;
        long emitted;
        final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> mapper;
        AbstractC20361d upstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<SwitchMapSingleObserver<R>> inner = new AtomicReference<>();

        SwitchMapSingleSubscriber(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, boolean z) {
            this.downstream = cVar;
            this.mapper = hVar;
            this.delayErrors = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            SwitchMapSingleObserver<R> switchMapSingleObserver;
            SwitchMapSingleObserver<R> switchMapSingleObserver2 = this.inner.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.dispose();
            }
            try {
                AbstractC17761ao aoVar = (AbstractC17761ao) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver<R> switchMapSingleObserver3 = new SwitchMapSingleObserver<>(this);
                do {
                    switchMapSingleObserver = this.inner.get();
                    if (switchMapSingleObserver == INNER_DISPOSED) {
                        return;
                    }
                } while (!this.inner.compareAndSet(switchMapSingleObserver, switchMapSingleObserver3));
                aoVar.mo17163a(switchMapSingleObserver3);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.upstream.cancel();
                this.inner.getAndSet(INNER_DISPOSED);
                onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    disposeInner();
                }
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void disposeInner() {
            SwitchMapSingleObserver<Object> switchMapSingleObserver = (SwitchMapSingleObserver) this.inner.getAndSet(INNER_DISPOSED);
            if (switchMapSingleObserver != null && switchMapSingleObserver != INNER_DISPOSED) {
                switchMapSingleObserver.dispose();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            C18521b.m16577a(this.requested, j);
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            disposeInner();
        }

        void innerError(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th) {
            if (!this.inner.compareAndSet(switchMapSingleObserver, null) || !this.errors.addThrowable(th)) {
                C17793a.m17090a(th);
                return;
            }
            if (!this.delayErrors) {
                this.upstream.cancel();
                disposeInner();
            }
            drain();
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super R> cVar = this.downstream;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
                AtomicLong atomicLong = this.requested;
                long j = this.emitted;
                int i = 1;
                while (!this.cancelled) {
                    if (atomicThrowable.get() == null || this.delayErrors) {
                        boolean z = this.done;
                        SwitchMapSingleObserver<R> switchMapSingleObserver = atomicReference.get();
                        boolean z2 = switchMapSingleObserver == null;
                        if (z && z2) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate != null) {
                                cVar.onError(terminate);
                                return;
                            } else {
                                cVar.onComplete();
                                return;
                            }
                        } else if (z2 || switchMapSingleObserver.item == null || j == atomicLong.get()) {
                            this.emitted = j;
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            atomicReference.compareAndSet(switchMapSingleObserver, null);
                            cVar.onNext((R) switchMapSingleObserver.item);
                            j++;
                        }
                    } else {
                        cVar.onError(atomicThrowable.terminate());
                        return;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class SwitchMapSingleObserver<R> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<R> {
            private static final long serialVersionUID = 8042919737683345351L;
            volatile R item;
            final SwitchMapSingleSubscriber<?, R> parent;

            SwitchMapSingleObserver(SwitchMapSingleSubscriber<?, R> switchMapSingleSubscriber) {
                this.parent = switchMapSingleSubscriber;
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSuccess(R r) {
                this.item = r;
                this.parent.drain();
            }

            @Override // io.reactivex.AbstractC17751al
            public void onError(Throwable th) {
                this.parent.innerError(this, th);
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
