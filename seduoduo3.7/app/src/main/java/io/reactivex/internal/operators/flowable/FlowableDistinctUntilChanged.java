package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableDistinctUntilChanged<T, K> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super T, K> f36224c;

    /* renamed from: d */
    public final BiPredicate<? super K, ? super K> f36225d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f35855b.m5745a((FlowableSubscriber) new DistinctUntilChangedConditionalSubscriber((ConditionalSubscriber) subscriber, this.f36224c, this.f36225d));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new DistinctUntilChangedSubscriber(subscriber, this.f36224c, this.f36225d));
        }
    }

    /* loaded from: classes2.dex */
    static final class DistinctUntilChangedConditionalSubscriber<T, K> extends BasicFuseableConditionalSubscriber<T, T> {

        /* renamed from: f */
        public final Function<? super T, K> f36226f;

        /* renamed from: g */
        public final BiPredicate<? super K, ? super K> f36227g;

        /* renamed from: h */
        public K f36228h;

        /* renamed from: i */
        public boolean f36229i;

        public DistinctUntilChangedConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(conditionalSubscriber);
            this.f36226f = function;
            this.f36227g = biPredicate;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b((DistinctUntilChangedConditionalSubscriber<T, K>) t)) {
                this.f39726b.mo287c(1L);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (this.f39728d) {
                return false;
            }
            if (this.f39729e != 0) {
                return this.f39725a.mo4858b(t);
            }
            try {
                K apply = this.f36226f.apply(t);
                if (this.f36229i) {
                    boolean test = this.f36227g.test((K) this.f36228h, apply);
                    this.f36228h = apply;
                    if (test) {
                        return false;
                    }
                } else {
                    this.f36229i = true;
                    this.f36228h = apply;
                }
                this.f39725a.mo291a((FlowableSubscriber) t);
                return true;
            } catch (Throwable th) {
                m4743b(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            while (true) {
                T poll = this.f39727c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f36226f.apply(poll);
                if (!this.f36229i) {
                    this.f36229i = true;
                    this.f36228h = apply;
                    return poll;
                } else if (!this.f36227g.test((K) this.f36228h, apply)) {
                    this.f36228h = apply;
                    return poll;
                } else {
                    this.f36228h = apply;
                    if (this.f39729e != 1) {
                        this.f39726b.mo287c(1L);
                    }
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4744b(i);
        }
    }

    /* loaded from: classes2.dex */
    static final class DistinctUntilChangedSubscriber<T, K> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {

        /* renamed from: f */
        public final Function<? super T, K> f36230f;

        /* renamed from: g */
        public final BiPredicate<? super K, ? super K> f36231g;

        /* renamed from: h */
        public K f36232h;

        /* renamed from: i */
        public boolean f36233i;

        public DistinctUntilChangedSubscriber(Subscriber<? super T> subscriber, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(subscriber);
            this.f36230f = function;
            this.f36231g = biPredicate;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b((DistinctUntilChangedSubscriber<T, K>) t)) {
                this.f39731b.mo287c(1L);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (this.f39733d) {
                return false;
            }
            if (this.f39734e != 0) {
                this.f39730a.mo291a((Subscriber<? super R>) t);
                return true;
            }
            try {
                K apply = this.f36230f.apply(t);
                if (this.f36233i) {
                    boolean test = this.f36231g.test((K) this.f36232h, apply);
                    this.f36232h = apply;
                    if (test) {
                        return false;
                    }
                } else {
                    this.f36233i = true;
                    this.f36232h = apply;
                }
                this.f39730a.mo291a((Subscriber<? super R>) t);
                return true;
            } catch (Throwable th) {
                m4739b(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            while (true) {
                T poll = this.f39732c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f36230f.apply(poll);
                if (!this.f36233i) {
                    this.f36233i = true;
                    this.f36232h = apply;
                    return poll;
                } else if (!this.f36231g.test((K) this.f36232h, apply)) {
                    this.f36232h = apply;
                    return poll;
                } else {
                    this.f36232h = apply;
                    if (this.f39734e != 1) {
                        this.f39731b.mo287c(1L);
                    }
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4740b(i);
        }
    }
}
