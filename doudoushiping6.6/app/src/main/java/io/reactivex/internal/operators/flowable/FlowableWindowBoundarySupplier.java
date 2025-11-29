package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.AbstractC18580b;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableWindowBoundarySupplier<T, B> extends AbstractC17985a<T, AbstractC18536j<T>> {

    /* renamed from: c */
    final Callable<? extends AbstractC20359b<B>> f57069c;

    /* renamed from: d */
    final int f57070d;

    public FlowableWindowBoundarySupplier(AbstractC18536j<T> jVar, Callable<? extends AbstractC20359b<B>> callable, int i) {
        super(jVar);
        this.f57069c = callable;
        this.f57070d = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super AbstractC18536j<T>> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new WindowBoundaryMainSubscriber(cVar, this.f57070d, this.f57069c));
    }

    /* loaded from: classes.dex */
    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        static final C17982a<Object, Object> BOUNDARY_DISPOSED = new C17982a<>(null);
        static final Object NEXT_WINDOW = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final int capacityHint;
        volatile boolean done;
        final AbstractC20360c<? super AbstractC18536j<T>> downstream;
        long emitted;
        final Callable<? extends AbstractC20359b<B>> other;
        AbstractC20361d upstream;
        UnicastProcessor<T> window;
        final AtomicReference<C17982a<T, B>> boundarySubscriber = new AtomicReference<>();
        final AtomicInteger windows = new AtomicInteger(1);
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicBoolean stopWindows = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();

        WindowBoundaryMainSubscriber(AbstractC20360c<? super AbstractC18536j<T>> cVar, int i, Callable<? extends AbstractC20359b<B>> callable) {
            this.downstream = cVar;
            this.capacityHint = i;
            this.other = callable;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.downstream.onSubscribe(this);
                this.queue.offer(NEXT_WINDOW);
                drain();
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            disposeBoundary();
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            disposeBoundary();
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.stopWindows.compareAndSet(false, true)) {
                disposeBoundary();
                if (this.windows.decrementAndGet() == 0) {
                    this.upstream.cancel();
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            C18521b.m16577a(this.requested, j);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void disposeBoundary() {
            AbstractC17789b bVar = (AbstractC17789b) this.boundarySubscriber.getAndSet(BOUNDARY_DISPOSED);
            if (bVar != null && bVar != BOUNDARY_DISPOSED) {
                bVar.dispose();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }

        void innerNext(C17982a<T, B> aVar) {
            this.boundarySubscriber.compareAndSet(aVar, null);
            this.queue.offer(NEXT_WINDOW);
            drain();
        }

        void innerError(Throwable th) {
            this.upstream.cancel();
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void innerComplete() {
            this.upstream.cancel();
            this.done = true;
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super AbstractC18536j<T>> cVar = this.downstream;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                long j = this.emitted;
                int i = 1;
                while (this.windows.get() != 0) {
                    UnicastProcessor<T> unicastProcessor = this.window;
                    boolean z = this.done;
                    if (!z || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate == null) {
                                if (unicastProcessor != 0) {
                                    this.window = null;
                                    unicastProcessor.onComplete();
                                }
                                cVar.onComplete();
                                return;
                            }
                            if (unicastProcessor != 0) {
                                this.window = null;
                                unicastProcessor.onError(terminate);
                            }
                            cVar.onError(terminate);
                            return;
                        } else if (z2) {
                            this.emitted = j;
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else if (poll != NEXT_WINDOW) {
                            unicastProcessor.onNext(poll);
                        } else {
                            if (unicastProcessor != 0) {
                                this.window = null;
                                unicastProcessor.onComplete();
                            }
                            if (!this.stopWindows.get()) {
                                if (j != this.requested.get()) {
                                    UnicastProcessor<T> a = UnicastProcessor.m15825a(this.capacityHint, (Runnable) this);
                                    this.window = a;
                                    this.windows.getAndIncrement();
                                    try {
                                        AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.other.call(), "The other Callable returned a null Publisher");
                                        C17982a<T, B> aVar = new C17982a<>(this);
                                        if (this.boundarySubscriber.compareAndSet(null, aVar)) {
                                            bVar.subscribe(aVar);
                                            j++;
                                            cVar.onNext(a);
                                        }
                                    } catch (Throwable th) {
                                        C17797a.m17024b(th);
                                        atomicThrowable.addThrowable(th);
                                        this.done = true;
                                    }
                                } else {
                                    this.upstream.cancel();
                                    disposeBoundary();
                                    atomicThrowable.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                    this.done = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable terminate2 = atomicThrowable.terminate();
                        if (unicastProcessor != 0) {
                            this.window = null;
                            unicastProcessor.onError(terminate2);
                        }
                        cVar.onError(terminate2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.window = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableWindowBoundarySupplier$a */
    /* loaded from: classes.dex */
    public static final class C17982a<T, B> extends AbstractC18580b<B> {

        /* renamed from: a */
        final WindowBoundaryMainSubscriber<T, B> f57071a;

        /* renamed from: b */
        boolean f57072b;

        C17982a(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.f57071a = windowBoundaryMainSubscriber;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(B b) {
            if (!this.f57072b) {
                this.f57072b = true;
                dispose();
                this.f57071a.innerNext(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57072b) {
                C17793a.m17090a(th);
                return;
            }
            this.f57072b = true;
            this.f57071a.innerError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57072b) {
                this.f57072b = true;
                this.f57071a.innerComplete();
            }
        }
    }
}
