package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.C18533n;
import io.reactivex.p468c.AbstractC17771e;
import io.reactivex.p470e.C17793a;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractC17985a<T, C> {

    /* renamed from: c */
    final int f56712c;

    /* renamed from: d */
    final int f56713d;

    /* renamed from: e */
    final Callable<C> f56714e;

    public FlowableBuffer(AbstractC18536j<T> jVar, int i, int i2, Callable<C> callable) {
        super(jVar);
        this.f56712c = i;
        this.f56713d = i2;
        this.f56714e = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super C> cVar) {
        int i = this.f56712c;
        int i2 = this.f56713d;
        if (i == i2) {
            this.f57088b.m16385a((AbstractC18541o) new C17935a(cVar, this.f56712c, this.f56714e));
        } else if (i2 > i) {
            this.f57088b.m16385a((AbstractC18541o) new PublisherBufferSkipSubscriber(cVar, this.f56712c, this.f56713d, this.f56714e));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new PublisherBufferOverlappingSubscriber(cVar, this.f56712c, this.f56713d, this.f56714e));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableBuffer$a */
    /* loaded from: classes.dex */
    static final class C17935a<T, C extends Collection<? super T>> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super C> f56717a;

        /* renamed from: b */
        final Callable<C> f56718b;

        /* renamed from: c */
        final int f56719c;

        /* renamed from: d */
        C f56720d;

        /* renamed from: e */
        AbstractC20361d f56721e;

        /* renamed from: f */
        boolean f56722f;

        /* renamed from: g */
        int f56723g;

        C17935a(AbstractC20360c<? super C> cVar, int i, Callable<C> callable) {
            this.f56717a = cVar;
            this.f56719c = i;
            this.f56718b = callable;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                this.f56721e.request(C18521b.m16576b(j, this.f56719c));
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56721e.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56721e, dVar)) {
                this.f56721e = dVar;
                this.f56717a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f56722f) {
                C c = this.f56720d;
                if (c == null) {
                    try {
                        c = (C) C17871a.m16931a(this.f56718b.call(), "The bufferSupplier returned a null buffer");
                        this.f56720d = c;
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        cancel();
                        onError(th);
                        return;
                    }
                }
                c.add(t);
                int i = this.f56723g + 1;
                if (i == this.f56719c) {
                    this.f56723g = 0;
                    this.f56720d = null;
                    this.f56717a.onNext(c);
                    return;
                }
                this.f56723g = i;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f56722f) {
                C17793a.m17090a(th);
                return;
            }
            this.f56722f = true;
            this.f56717a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f56722f) {
                this.f56722f = true;
                C c = this.f56720d;
                if (c != null && !c.isEmpty()) {
                    this.f56717a.onNext(c);
                }
                this.f56717a.onComplete();
            }
        }
    }

    /* loaded from: classes.dex */
    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -5616169793639412593L;
        final AbstractC20360c<? super C> actual;
        C buffer;
        final Callable<C> bufferSupplier;
        boolean done;
        int index;

        /* renamed from: s */
        AbstractC20361d f56716s;
        final int size;
        final int skip;

        PublisherBufferSkipSubscriber(AbstractC20360c<? super C> cVar, int i, int i2, Callable<C> callable) {
            this.actual = cVar;
            this.size = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (!SubscriptionHelper.validate(j)) {
                return;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.f56716s.request(C18521b.m16576b(this.skip, j));
                return;
            }
            this.f56716s.request(C18521b.m16578a(C18521b.m16576b(j, this.size), C18521b.m16576b(this.skip - this.size, j - 1)));
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56716s.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56716s, dVar)) {
                this.f56716s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                C c = this.buffer;
                int i = this.index;
                int i2 = i + 1;
                if (i == 0) {
                    try {
                        c = (C) C17871a.m16931a(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                        this.buffer = c;
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        cancel();
                        onError(th);
                        return;
                    }
                }
                if (c != null) {
                    c.add(t);
                    if (c.size() == this.size) {
                        this.buffer = null;
                        this.actual.onNext(c);
                    }
                }
                if (i2 == this.skip) {
                    i2 = 0;
                }
                this.index = i2;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.buffer = null;
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                C c = this.buffer;
                this.buffer = null;
                if (c != null) {
                    this.actual.onNext(c);
                }
                this.actual.onComplete();
            }
        }
    }

    /* loaded from: classes.dex */
    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements AbstractC17771e, AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -7370244972039324525L;
        final AbstractC20360c<? super C> actual;
        final Callable<C> bufferSupplier;
        volatile boolean cancelled;
        boolean done;
        int index;
        long produced;

        /* renamed from: s */
        AbstractC20361d f56715s;
        final int size;
        final int skip;
        final AtomicBoolean once = new AtomicBoolean();
        final ArrayDeque<C> buffers = new ArrayDeque<>();

        PublisherBufferOverlappingSubscriber(AbstractC20360c<? super C> cVar, int i, int i2, Callable<C> callable) {
            this.actual = cVar;
            this.size = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }

        @Override // io.reactivex.p468c.AbstractC17771e
        public boolean getAsBoolean() {
            return this.cancelled;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j) && !C18533n.m16528a(j, this.actual, this.buffers, this, this)) {
                if (this.once.get() || !this.once.compareAndSet(false, true)) {
                    this.f56715s.request(C18521b.m16576b(this.skip, j));
                    return;
                }
                this.f56715s.request(C18521b.m16578a(this.size, C18521b.m16576b(this.skip, j - 1)));
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            this.f56715s.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56715s, dVar)) {
                this.f56715s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                ArrayDeque<C> arrayDeque = this.buffers;
                int i = this.index;
                int i2 = i + 1;
                if (i == 0) {
                    try {
                        arrayDeque.offer((Collection) C17871a.m16931a(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer"));
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        cancel();
                        onError(th);
                        return;
                    }
                }
                Collection collection = (Collection) arrayDeque.peek();
                if (collection != null && collection.size() + 1 == this.size) {
                    arrayDeque.poll();
                    collection.add(t);
                    this.produced++;
                    this.actual.onNext(collection);
                }
                Iterator it2 = arrayDeque.iterator();
                while (it2.hasNext()) {
                    ((Collection) it2.next()).add(t);
                }
                if (i2 == this.skip) {
                    i2 = 0;
                }
                this.index = i2;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.buffers.clear();
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                long j = this.produced;
                if (j != 0) {
                    C18521b.m16574c(this, j);
                }
                C18533n.m16524a(this.actual, this.buffers, this, this);
            }
        }
    }
}
