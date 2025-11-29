package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes2.dex */
public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractC17985a<T, U> {

    /* renamed from: c */
    final Callable<U> f56724c;

    /* renamed from: d */
    final AbstractC20359b<? extends Open> f56725d;

    /* renamed from: e */
    final AbstractC17774h<? super Open, ? extends AbstractC20359b<? extends Close>> f56726e;

    public FlowableBufferBoundary(AbstractC18536j<T> jVar, AbstractC20359b<? extends Open> bVar, AbstractC17774h<? super Open, ? extends AbstractC20359b<? extends Close>> hVar, Callable<U> callable) {
        super(jVar);
        this.f56725d = bVar;
        this.f56726e = hVar;
        this.f56724c = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(cVar, this.f56725d, this.f56726e, this.f56724c);
        cVar.onSubscribe(bufferBoundarySubscriber);
        this.f57088b.m16385a((AbstractC18541o) bufferBoundarySubscriber);
    }

    /* loaded from: classes.dex */
    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -8466418554264089604L;
        final AbstractC20360c<? super C> actual;
        final AbstractC17774h<? super Open, ? extends AbstractC20359b<? extends Close>> bufferClose;
        final AbstractC20359b<? extends Open> bufferOpen;
        final Callable<C> bufferSupplier;
        volatile boolean cancelled;
        volatile boolean done;
        long emitted;
        long index;
        final C18470a<C> queue = new C18470a<>(AbstractC18536j.m16486a());
        final C17788a subscribers = new C17788a();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<AbstractC20361d> upstream = new AtomicReference<>();
        Map<Long, C> buffers = new LinkedHashMap();
        final AtomicThrowable errors = new AtomicThrowable();

        BufferBoundarySubscriber(AbstractC20360c<? super C> cVar, AbstractC20359b<? extends Open> bVar, AbstractC17774h<? super Open, ? extends AbstractC20359b<? extends Close>> hVar, Callable<C> callable) {
            this.actual = cVar;
            this.bufferSupplier = callable;
            this.bufferOpen = bVar;
            this.bufferClose = hVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this.upstream, dVar)) {
                BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
                this.subscribers.mo16997a(bufferOpenSubscriber);
                this.bufferOpen.subscribe(bufferOpenSubscriber);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            synchronized (this) {
                Map<Long, C> map = this.buffers;
                if (map != null) {
                    for (C c : map.values()) {
                        c.add(t);
                    }
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.subscribers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.subscribers.dispose();
            synchronized (this) {
                Map<Long, C> map = this.buffers;
                if (map != null) {
                    for (C c : map.values()) {
                        this.queue.offer(c);
                    }
                    this.buffers = null;
                    this.done = true;
                    drain();
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            C18521b.m16577a(this.requested, j);
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (SubscriptionHelper.cancel(this.upstream)) {
                this.cancelled = true;
                this.subscribers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                if (getAndIncrement() != 0) {
                    this.queue.clear();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void open(Open open) {
            try {
                Collection collection = (Collection) C17871a.m16931a(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
                AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.bufferClose.apply(open), "The bufferClose returned a null Publisher");
                long j = this.index;
                this.index = 1 + j;
                synchronized (this) {
                    Map<Long, C> map = this.buffers;
                    if (map != 0) {
                        map.put(Long.valueOf(j), collection);
                        BufferCloseSubscriber bufferCloseSubscriber = new BufferCloseSubscriber(this, j);
                        this.subscribers.mo16997a(bufferCloseSubscriber);
                        bVar.subscribe(bufferCloseSubscriber);
                    }
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                SubscriptionHelper.cancel(this.upstream);
                onError(th);
            }
        }

        void openComplete(BufferOpenSubscriber<Open> bufferOpenSubscriber) {
            this.subscribers.mo16993c(bufferOpenSubscriber);
            if (this.subscribers.m17129b() == 0) {
                SubscriptionHelper.cancel(this.upstream);
                this.done = true;
                drain();
            }
        }

        void close(BufferCloseSubscriber<T, C> bufferCloseSubscriber, long j) {
            boolean z;
            this.subscribers.mo16993c(bufferCloseSubscriber);
            if (this.subscribers.m17129b() == 0) {
                SubscriptionHelper.cancel(this.upstream);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                if (this.buffers != null) {
                    this.queue.offer(this.buffers.remove(Long.valueOf(j)));
                    if (z) {
                        this.done = true;
                    }
                    drain();
                }
            }
        }

        void boundaryError(AbstractC17789b bVar, Throwable th) {
            SubscriptionHelper.cancel(this.upstream);
            this.subscribers.mo16993c(bVar);
            onError(th);
        }

        void drain() {
            if (getAndIncrement() == 0) {
                long j = this.emitted;
                AbstractC20360c<? super C> cVar = this.actual;
                C18470a<C> aVar = this.queue;
                int i = 1;
                do {
                    long j2 = this.requested.get();
                    while (j != j2) {
                        if (this.cancelled) {
                            aVar.clear();
                            return;
                        }
                        boolean z = this.done;
                        if (!z || this.errors.get() == null) {
                            C poll = aVar.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                cVar.onComplete();
                                return;
                            } else if (z2) {
                                break;
                            } else {
                                cVar.onNext(poll);
                                j++;
                            }
                        } else {
                            aVar.clear();
                            cVar.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (j == j2) {
                        if (this.cancelled) {
                            aVar.clear();
                            return;
                        } else if (this.done) {
                            if (this.errors.get() != null) {
                                aVar.clear();
                                cVar.onError(this.errors.terminate());
                                return;
                            } else if (aVar.isEmpty()) {
                                cVar.onComplete();
                                return;
                            }
                        }
                    }
                    this.emitted = j;
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        /* loaded from: classes.dex */
        static final class BufferOpenSubscriber<Open> extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<Open> {
            private static final long serialVersionUID = -8498650778633225126L;
            final BufferBoundarySubscriber<?, ?, Open, ?> parent;

            BufferOpenSubscriber(BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber) {
                this.parent = bufferBoundarySubscriber;
            }

            @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
            public void onSubscribe(AbstractC20361d dVar) {
                SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
            }

            @Override // org.p551b.AbstractC20360c
            public void onNext(Open open) {
                this.parent.open(open);
            }

            @Override // org.p551b.AbstractC20360c
            public void onError(Throwable th) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.parent.boundaryError(this, th);
            }

            @Override // org.p551b.AbstractC20360c
            public void onComplete() {
                lazySet(SubscriptionHelper.CANCELLED);
                this.parent.openComplete(this);
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public void dispose() {
                SubscriptionHelper.cancel(this);
            }

            @Override // io.reactivex.disposables.AbstractC17789b
            public boolean isDisposed() {
                return get() == SubscriptionHelper.CANCELLED;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<Object> {
        private static final long serialVersionUID = -8498650778633225126L;
        final long index;
        final BufferBoundarySubscriber<T, C, ?, ?> parent;

        BufferCloseSubscriber(BufferBoundarySubscriber<T, C, ?, ?> bufferBoundarySubscriber, long j) {
            this.parent = bufferBoundarySubscriber;
            this.index = j;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            AbstractC20361d dVar = get();
            if (dVar != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                dVar.cancel();
                this.parent.close(this, this.index);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.parent.boundaryError(this, th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.parent.close(this, this.index);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }
    }
}
