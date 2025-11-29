package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableRange extends AbstractC18536j<Integer> {

    /* renamed from: b */
    final int f56926b;

    /* renamed from: c */
    final int f56927c;

    public FlowableRange(int i, int i2) {
        this.f56926b = i;
        this.f56927c = i + i2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Integer> cVar) {
        if (cVar instanceof AbstractC17817a) {
            cVar.onSubscribe(new RangeConditionalSubscription((AbstractC17817a) cVar, this.f56926b, this.f56927c));
        } else {
            cVar.onSubscribe(new RangeSubscription(cVar, this.f56926b, this.f56927c));
        }
    }

    /* loaded from: classes.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final int end;
        int index;

        abstract void fastPath();

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public final int requestFusion(int i) {
            return i & 1;
        }

        abstract void slowPath(long j);

        BaseRangeSubscription(int i, int i2) {
            this.index = i;
            this.end = i2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public final Integer poll() {
            int i = this.index;
            if (i == this.end) {
                return null;
            }
            this.index = i + 1;
            return Integer.valueOf(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public final boolean isEmpty() {
            return this.index == this.end;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public final void clear() {
            this.index = this.end;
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

    /* loaded from: classes.dex */
    static final class RangeSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final AbstractC20360c<? super Integer> actual;

        RangeSubscription(AbstractC20360c<? super Integer> cVar, int i, int i2) {
            super(i, i2);
            this.actual = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void fastPath() {
            int i = this.end;
            AbstractC20360c<? super Integer> cVar = this.actual;
            for (int i2 = this.index; i2 != i; i2++) {
                if (!this.cancelled) {
                    cVar.onNext(Integer.valueOf(i2));
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                cVar.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void slowPath(long j) {
            int i = this.end;
            int i2 = this.index;
            AbstractC20360c<? super Integer> cVar = this.actual;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2 || i2 == i) {
                        if (i2 != i) {
                            j2 = get();
                            if (j3 == j2) {
                                this.index = i2;
                                j2 = addAndGet(-j3);
                            }
                        } else if (!this.cancelled) {
                            cVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        cVar.onNext(Integer.valueOf(i2));
                        j3++;
                        i2++;
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }
    }

    /* loaded from: classes.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final AbstractC17817a<? super Integer> actual;

        RangeConditionalSubscription(AbstractC17817a<? super Integer> aVar, int i, int i2) {
            super(i, i2);
            this.actual = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void fastPath() {
            int i = this.end;
            AbstractC17817a<? super Integer> aVar = this.actual;
            for (int i2 = this.index; i2 != i; i2++) {
                if (!this.cancelled) {
                    aVar.tryOnNext(Integer.valueOf(i2));
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                aVar.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        void slowPath(long j) {
            int i = this.end;
            int i2 = this.index;
            AbstractC17817a<? super Integer> aVar = this.actual;
            long j2 = j;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == j2 || i2 == i) {
                        if (i2 != i) {
                            j2 = get();
                            if (j3 == j2) {
                                this.index = i2;
                                j2 = addAndGet(-j3);
                            }
                        } else if (!this.cancelled) {
                            aVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        if (aVar.tryOnNext(Integer.valueOf(i2))) {
                            j3++;
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            } while (j2 != 0);
        }
    }
}
