package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import java.util.Iterator;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableFromIterable<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final Iterable<? extends T> f56815b;

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.f56815b = iterable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        try {
            m16898a((AbstractC20360c) cVar, (Iterator) this.f56815b.iterator());
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* renamed from: a */
    public static <T> void m16898a(AbstractC20360c<? super T> cVar, Iterator<? extends T> it2) {
        try {
            if (!it2.hasNext()) {
                EmptySubscription.complete(cVar);
            } else if (cVar instanceof AbstractC17817a) {
                cVar.onSubscribe(new IteratorConditionalSubscription((AbstractC17817a) cVar, it2));
            } else {
                cVar.onSubscribe(new IteratorSubscription(cVar, it2));
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* loaded from: classes.dex */
    static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;

        /* renamed from: it */
        Iterator<? extends T> f56816it;
        boolean once;

        abstract void fastPath();

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public final int requestFusion(int i) {
            return i & 1;
        }

        abstract void slowPath(long j);

        BaseRangeSubscription(Iterator<? extends T> it2) {
            this.f56816it = it2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public final T poll() {
            Iterator<? extends T> it2 = this.f56816it;
            if (it2 == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            } else if (!it2.hasNext()) {
                return null;
            }
            return (T) C17871a.m16931a((Object) this.f56816it.next(), "Iterator.next() returned a null value");
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public final boolean isEmpty() {
            Iterator<? extends T> it2 = this.f56816it;
            return it2 == null || !it2.hasNext();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public final void clear() {
            this.f56816it = null;
        }

        @Override // org.p551b.AbstractC20361d
        public final void request(long j) {
            if (SubscriptionHelper.validate(j) && C18521b.m16577a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j);
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public final void cancel() {
            this.cancelled = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final AbstractC20360c<? super T> actual;

        IteratorSubscription(AbstractC20360c<? super T> cVar, Iterator<? extends T> it2) {
            super(it2);
            this.actual = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        void fastPath() {
            Iterator<? extends T> it2 = this.f56816it;
            AbstractC20360c<? super T> cVar = this.actual;
            while (!this.cancelled) {
                try {
                    Object obj = (T) it2.next();
                    if (!this.cancelled) {
                        if (obj == null) {
                            cVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        cVar.onNext(obj);
                        if (!this.cancelled) {
                            try {
                                if (!it2.hasNext()) {
                                    if (!this.cancelled) {
                                        cVar.onComplete();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                cVar.onError(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    cVar.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        void slowPath(long j) {
            Iterator<? extends T> it2 = this.f56816it;
            AbstractC20360c<? super T> cVar = this.actual;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2) {
                        j2 = get();
                        if (j3 == j2) {
                            j2 = addAndGet(-j3);
                        }
                    } else if (!this.cancelled) {
                        try {
                            Object obj = (T) it2.next();
                            if (!this.cancelled) {
                                if (obj == null) {
                                    cVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                    return;
                                }
                                cVar.onNext(obj);
                                if (!this.cancelled) {
                                    try {
                                        if (it2.hasNext()) {
                                            j3++;
                                        } else if (!this.cancelled) {
                                            cVar.onComplete();
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        C17797a.m17024b(th);
                                        cVar.onError(th);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            cVar.onError(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final AbstractC17817a<? super T> actual;

        IteratorConditionalSubscription(AbstractC17817a<? super T> aVar, Iterator<? extends T> it2) {
            super(it2);
            this.actual = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        void fastPath() {
            Iterator<? extends T> it2 = this.f56816it;
            AbstractC17817a<? super T> aVar = this.actual;
            while (!this.cancelled) {
                try {
                    Object obj = (T) it2.next();
                    if (!this.cancelled) {
                        if (obj == null) {
                            aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        aVar.tryOnNext(obj);
                        if (!this.cancelled) {
                            try {
                                if (!it2.hasNext()) {
                                    if (!this.cancelled) {
                                        aVar.onComplete();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                aVar.onError(th);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    aVar.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        void slowPath(long j) {
            Iterator<? extends T> it2 = this.f56816it;
            AbstractC17817a<? super T> aVar = this.actual;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2) {
                        j2 = get();
                        if (j3 == j2) {
                            j2 = addAndGet(-j3);
                        }
                    } else if (!this.cancelled) {
                        try {
                            Object obj = (T) it2.next();
                            if (!this.cancelled) {
                                if (obj == null) {
                                    aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                    return;
                                }
                                boolean tryOnNext = aVar.tryOnNext(obj);
                                if (!this.cancelled) {
                                    try {
                                        if (!it2.hasNext()) {
                                            if (!this.cancelled) {
                                                aVar.onComplete();
                                                return;
                                            }
                                            return;
                                        } else if (tryOnNext) {
                                            j3++;
                                        }
                                    } catch (Throwable th) {
                                        C17797a.m17024b(th);
                                        aVar.onError(th);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            aVar.onError(th2);
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }
    }
}
