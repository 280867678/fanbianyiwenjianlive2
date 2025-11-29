package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableFilter<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Predicate<? super T> f36295c;

    public FlowableFilter(Flowable<T> flowable, Predicate<? super T> predicate) {
        super(flowable);
        this.f36295c = predicate;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f35855b.m5745a((FlowableSubscriber) new FilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.f36295c));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new FilterSubscriber(subscriber, this.f36295c));
        }
    }

    /* loaded from: classes2.dex */
    static final class FilterConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* renamed from: f */
        public final Predicate<? super T> f36296f;

        public FilterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate) {
            super(conditionalSubscriber);
            this.f36296f = predicate;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b((FilterConditionalSubscriber<T>) t)) {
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
                return this.f39725a.mo4858b(null);
            }
            try {
                return this.f36296f.test(t) && this.f39725a.mo4858b(t);
            } catch (Throwable th) {
                m4743b(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            QueueSubscription<T> queueSubscription = this.f39727c;
            Predicate<? super T> predicate = this.f36296f;
            while (true) {
                T poll = queueSubscription.poll();
                if (poll == null) {
                    return null;
                }
                if (predicate.test(poll)) {
                    return poll;
                }
                if (this.f39729e == 2) {
                    queueSubscription.mo287c(1L);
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
    static final class FilterSubscriber<T> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {

        /* renamed from: f */
        public final Predicate<? super T> f36297f;

        public FilterSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            super(subscriber);
            this.f36297f = predicate;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b((FilterSubscriber<T>) t)) {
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
                this.f39730a.mo291a((Subscriber<? super R>) null);
                return true;
            }
            try {
                boolean test = this.f36297f.test(t);
                if (test) {
                    this.f39730a.mo291a((Subscriber<? super R>) t);
                }
                return test;
            } catch (Throwable th) {
                m4739b(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            QueueSubscription<T> queueSubscription = this.f39732c;
            Predicate<? super T> predicate = this.f36297f;
            while (true) {
                T poll = queueSubscription.poll();
                if (poll == null) {
                    return null;
                }
                if (predicate.test(poll)) {
                    return poll;
                }
                if (this.f39734e == 2) {
                    queueSubscription.mo287c(1L);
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
