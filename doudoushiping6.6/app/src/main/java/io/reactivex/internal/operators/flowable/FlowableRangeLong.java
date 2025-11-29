package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableRangeLong extends AbstractC18536j<Long> {

    /* renamed from: b */
    final long f56928b;

    /* renamed from: c */
    final long f56929c;

    public FlowableRangeLong(long j, long j2) {
        this.f56928b = j;
        this.f56929c = j + j2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Long> cVar) {
        if (cVar instanceof AbstractC17817a) {
            cVar.onSubscribe(new RangeConditionalSubscription((AbstractC17817a) cVar, this.f56928b, this.f56929c));
        } else {
            cVar.onSubscribe(new RangeSubscription(cVar, this.f56928b, this.f56929c));
        }
    }

    /* loaded from: classes.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        final long end;
        long index;

        abstract void fastPath();

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public final int requestFusion(int i) {
            return i & 1;
        }

        abstract void slowPath(long j);

        BaseRangeSubscription(long j, long j2) {
            this.index = j;
            this.end = j2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public final Long poll() {
            long j = this.index;
            if (j == this.end) {
                return null;
            }
            this.index = 1 + j;
            return Long.valueOf(j);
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
        final AbstractC20360c<? super Long> actual;

        RangeSubscription(AbstractC20360c<? super Long> cVar, long j, long j2) {
            super(j, j2);
            this.actual = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void fastPath() {
            long j = this.end;
            AbstractC20360c<? super Long> cVar = this.actual;
            for (long j2 = this.index; j2 != j; j2++) {
                if (!this.cancelled) {
                    cVar.onNext(Long.valueOf(j2));
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                cVar.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void slowPath(long j) {
            long j2 = this.end;
            long j3 = this.index;
            AbstractC20360c<? super Long> cVar = this.actual;
            long j4 = j3;
            long j5 = j;
            do {
                long j6 = 0;
                while (true) {
                    if (j6 == j5 || j4 == j2) {
                        if (j4 != j2) {
                            j5 = get();
                            if (j6 == j5) {
                                this.index = j4;
                                j5 = addAndGet(-j6);
                            }
                        } else if (!this.cancelled) {
                            cVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        cVar.onNext(Long.valueOf(j4));
                        j6++;
                        j4++;
                    } else {
                        return;
                    }
                }
            } while (j5 != 0);
        }
    }

    /* loaded from: classes.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        private static final long serialVersionUID = 2587302975077663557L;
        final AbstractC17817a<? super Long> actual;

        RangeConditionalSubscription(AbstractC17817a<? super Long> aVar, long j, long j2) {
            super(j, j2);
            this.actual = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void fastPath() {
            long j = this.end;
            AbstractC17817a<? super Long> aVar = this.actual;
            for (long j2 = this.index; j2 != j; j2++) {
                if (!this.cancelled) {
                    aVar.tryOnNext(Long.valueOf(j2));
                } else {
                    return;
                }
            }
            if (!this.cancelled) {
                aVar.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        void slowPath(long j) {
            long j2 = this.end;
            long j3 = this.index;
            AbstractC17817a<? super Long> aVar = this.actual;
            long j4 = j3;
            long j5 = j;
            do {
                long j6 = 0;
                while (true) {
                    if (j6 == j5 || j4 == j2) {
                        if (j4 != j2) {
                            j5 = get();
                            if (j6 == j5) {
                                this.index = j4;
                                j5 = addAndGet(-j6);
                            }
                        } else if (!this.cancelled) {
                            aVar.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } else if (!this.cancelled) {
                        if (aVar.tryOnNext(Long.valueOf(j4))) {
                            j6++;
                        }
                        j4++;
                    } else {
                        return;
                    }
                }
            } while (j5 != 0);
        }
    }
}
