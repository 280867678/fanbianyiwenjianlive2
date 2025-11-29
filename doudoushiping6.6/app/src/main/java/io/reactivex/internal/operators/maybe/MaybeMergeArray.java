package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.p551b.AbstractC20360c;

/* loaded from: classes.dex */
public final class MaybeMergeArray<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC18587w<? extends T>[] f57530b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.maybe.MaybeMergeArray$a */
    /* loaded from: classes.dex */
    public interface AbstractC18128a<T> extends AbstractC17831o<T> {
        int consumerIndex();

        void drop();

        T peek();

        @Override // java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a, io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        T poll();

        int producerIndex();
    }

    public MaybeMergeArray(AbstractC18587w<? extends T>[] wVarArr) {
        this.f57530b = wVarArr;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        AbstractC18128a aVar;
        AbstractC18587w[] wVarArr = this.f57530b;
        int length = wVarArr.length;
        if (length <= m16486a()) {
            aVar = new MpscFillOnceSimpleQueue(length);
        } else {
            aVar = new ClqSimpleQueue();
        }
        MergeMaybeObserver mergeMaybeObserver = new MergeMaybeObserver(cVar, length, aVar);
        cVar.onSubscribe(mergeMaybeObserver);
        AtomicThrowable atomicThrowable = mergeMaybeObserver.error;
        for (AbstractC18587w wVar : wVarArr) {
            if (!mergeMaybeObserver.isCancelled() && atomicThrowable.get() == null) {
                wVar.mo15538a(mergeMaybeObserver);
            } else {
                return;
            }
        }
    }

    /* loaded from: classes.dex */
    static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements AbstractC18584t<T> {
        private static final long serialVersionUID = -660395290758764731L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        long consumed;
        boolean outputFused;
        final AbstractC18128a<Object> queue;
        final int sourceCount;
        final C17788a set = new C17788a();
        final AtomicLong requested = new AtomicLong();
        final AtomicThrowable error = new AtomicThrowable();

        MergeMaybeObserver(AbstractC20360c<? super T> cVar, int i, AbstractC18128a<Object> aVar) {
            this.actual = cVar;
            this.sourceCount = i;
            this.queue = aVar;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T t;
            do {
                t = (T) this.queue.poll();
            } while (t == NotificationLite.COMPLETE);
            return t;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.queue.clear();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.set.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            this.set.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.queue.offer(t);
            drain();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            if (this.error.addThrowable(th)) {
                this.set.dispose();
                this.queue.offer(NotificationLite.COMPLETE);
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
        }

        boolean isCancelled() {
            return this.cancelled;
        }

        void drainNormal() {
            AbstractC20360c<? super T> cVar = this.actual;
            AbstractC18128a<Object> aVar = this.queue;
            long j = this.consumed;
            int i = 1;
            do {
                long j2 = this.requested.get();
                while (j != j2) {
                    if (this.cancelled) {
                        aVar.clear();
                        return;
                    } else if (this.error.get() != null) {
                        aVar.clear();
                        cVar.onError(this.error.terminate());
                        return;
                    } else if (aVar.consumerIndex() == this.sourceCount) {
                        cVar.onComplete();
                        return;
                    } else {
                        Object poll = aVar.poll();
                        if (poll == null) {
                            break;
                        } else if (poll != NotificationLite.COMPLETE) {
                            cVar.onNext(poll);
                            j++;
                        }
                    }
                }
                if (j == j2) {
                    if (this.error.get() != null) {
                        aVar.clear();
                        cVar.onError(this.error.terminate());
                        return;
                    }
                    while (aVar.peek() == NotificationLite.COMPLETE) {
                        aVar.drop();
                    }
                    if (aVar.consumerIndex() == this.sourceCount) {
                        cVar.onComplete();
                        return;
                    }
                }
                this.consumed = j;
                i = addAndGet(-i);
            } while (i != 0);
        }

        void drainFused() {
            AbstractC20360c<? super T> cVar = this.actual;
            AbstractC18128a<Object> aVar = this.queue;
            int i = 1;
            while (!this.cancelled) {
                Throwable th = this.error.get();
                if (th != null) {
                    aVar.clear();
                    cVar.onError(th);
                    return;
                }
                boolean z = aVar.producerIndex() == this.sourceCount;
                if (!aVar.isEmpty()) {
                    cVar.onNext(null);
                }
                if (z) {
                    cVar.onComplete();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
            aVar.clear();
        }

        void drain() {
            if (getAndIncrement() == 0) {
                if (this.outputFused) {
                    drainFused();
                } else {
                    drainNormal();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements AbstractC18128a<T> {
        private static final long serialVersionUID = -7969063454040569579L;
        int consumerIndex;
        final AtomicInteger producerIndex = new AtomicInteger();

        MpscFillOnceSimpleQueue(int i) {
            super(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t) {
            C17871a.m16931a((Object) t, "value is null");
            int andIncrement = this.producerIndex.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t);
            return true;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a, java.util.Queue, io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            int i = this.consumerIndex;
            if (i == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.producerIndex;
            do {
                T t = get(i);
                if (t != null) {
                    this.consumerIndex = i + 1;
                    lazySet(i, null);
                    return t;
                }
            } while (atomicInteger.get() != i);
            return null;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public T peek() {
            int i = this.consumerIndex;
            if (i == length()) {
                return null;
            }
            return get(i);
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public void drop() {
            int i = this.consumerIndex;
            lazySet(i, null);
            this.consumerIndex = i + 1;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.consumerIndex == producerIndex();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public int consumerIndex() {
            return this.consumerIndex;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public int producerIndex() {
            return this.producerIndex.get();
        }
    }

    /* loaded from: classes.dex */
    static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements AbstractC18128a<T> {
        private static final long serialVersionUID = -4025173261791142821L;
        int consumerIndex;
        final AtomicInteger producerIndex = new AtomicInteger();

        ClqSimpleQueue() {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t) {
            this.producerIndex.getAndIncrement();
            return super.offer(t);
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a, io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            T t = (T) super.poll();
            if (t != null) {
                this.consumerIndex++;
            }
            return t;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public int consumerIndex() {
            return this.consumerIndex;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public int producerIndex() {
            return this.producerIndex.get();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.AbstractC18128a
        public void drop() {
            poll();
        }
    }
}
