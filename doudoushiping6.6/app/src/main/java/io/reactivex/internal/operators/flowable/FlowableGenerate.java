package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17816i;
import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableGenerate<T, S> extends AbstractC18536j<T> {

    /* renamed from: b */
    final Callable<S> f56817b;

    /* renamed from: c */
    final AbstractC17769c<S, AbstractC17816i<T>, S> f56818c;

    /* renamed from: d */
    final AbstractC17773g<? super S> f56819d;

    public FlowableGenerate(Callable<S> callable, AbstractC17769c<S, AbstractC17816i<T>, S> cVar, AbstractC17773g<? super S> gVar) {
        this.f56817b = callable;
        this.f56818c = cVar;
        this.f56819d = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        try {
            cVar.onSubscribe(new GeneratorSubscription(cVar, this.f56818c, this.f56819d, this.f56817b.call()));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* loaded from: classes.dex */
    static final class GeneratorSubscription<T, S> extends AtomicLong implements AbstractC17816i<T>, AbstractC20361d {
        private static final long serialVersionUID = 7565982551505011832L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        final AbstractC17773g<? super S> disposeState;
        final AbstractC17769c<S, ? super AbstractC17816i<T>, S> generator;
        boolean hasNext;
        S state;
        boolean terminate;

        GeneratorSubscription(AbstractC20360c<? super T> cVar, AbstractC17769c<S, ? super AbstractC17816i<T>, S> cVar2, AbstractC17773g<? super S> gVar, S s) {
            this.actual = cVar;
            this.generator = cVar2;
            this.disposeState = gVar;
            this.state = s;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j) && C18521b.m16577a(this, j) == 0) {
                S s = this.state;
                AbstractC17769c<S, ? super AbstractC17816i<T>, S> cVar = this.generator;
                long j2 = j;
                do {
                    long j3 = 0;
                    while (true) {
                        if (j3 == j2) {
                            j2 = get();
                            if (j3 == j2) {
                                this.state = s;
                                j2 = addAndGet(-j3);
                            }
                        } else if (this.cancelled) {
                            this.state = null;
                            m16897a(s);
                            return;
                        } else {
                            this.hasNext = false;
                            try {
                                s = cVar.apply(s, this);
                                if (this.terminate) {
                                    this.cancelled = true;
                                    this.state = null;
                                    m16897a(s);
                                    return;
                                }
                                j3++;
                            } catch (Throwable th) {
                                C17797a.m17024b(th);
                                this.cancelled = true;
                                this.state = null;
                                onError(th);
                                m16897a(s);
                                return;
                            }
                        }
                    }
                } while (j2 != 0);
            }
        }

        /* renamed from: a */
        private void m16897a(S s) {
            try {
                this.disposeState.accept(s);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (C18521b.m16577a(this, 1L) == 0) {
                    S s = this.state;
                    this.state = null;
                    m16897a(s);
                }
            }
        }

        @Override // io.reactivex.AbstractC17816i
        public void onNext(T t) {
            if (this.terminate) {
                return;
            }
            if (this.hasNext) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.hasNext = true;
                this.actual.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17816i
        public void onError(Throwable th) {
            if (this.terminate) {
                C17793a.m17090a(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.terminate = true;
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17816i
        public void onComplete() {
            if (!this.terminate) {
                this.terminate = true;
                this.actual.onComplete();
            }
        }
    }
}
