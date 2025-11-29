package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableMap<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final Function<? super T, ? extends U> f36583c;

    public FlowableMap(Flowable<T> flowable, Function<? super T, ? extends U> function) {
        super(flowable);
        this.f36583c = function;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f35855b.m5745a((FlowableSubscriber) new MapConditionalSubscriber((ConditionalSubscriber) subscriber, this.f36583c));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new MapSubscriber(subscriber, this.f36583c));
        }
    }

    /* loaded from: classes2.dex */
    static final class MapConditionalSubscriber<T, U> extends BasicFuseableConditionalSubscriber<T, U> {

        /* renamed from: f */
        public final Function<? super T, ? extends U> f36584f;

        public MapConditionalSubscriber(ConditionalSubscriber<? super U> conditionalSubscriber, Function<? super T, ? extends U> function) {
            super(conditionalSubscriber);
            this.f36584f = function;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39728d) {
                if (this.f39729e != 0) {
                    this.f39725a.mo291a((FlowableSubscriber) null);
                    return;
                }
                try {
                    U apply = this.f36584f.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
                    this.f39725a.mo291a((FlowableSubscriber) apply);
                } catch (Throwable th) {
                    m4743b(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (this.f39728d) {
                return false;
            }
            try {
                U apply = this.f36584f.apply(t);
                ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
                return this.f39725a.mo4858b(apply);
            } catch (Throwable th) {
                m4743b(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public U poll() throws Exception {
            T poll = this.f39727c.poll();
            if (poll == null) {
                return null;
            }
            U apply = this.f36584f.apply(poll);
            ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
            return apply;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4744b(i);
        }
    }

    /* loaded from: classes2.dex */
    static final class MapSubscriber<T, U> extends BasicFuseableSubscriber<T, U> {

        /* renamed from: f */
        public final Function<? super T, ? extends U> f36585f;

        public MapSubscriber(Subscriber<? super U> subscriber, Function<? super T, ? extends U> function) {
            super(subscriber);
            this.f36585f = function;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39733d) {
                if (this.f39734e != 0) {
                    this.f39730a.mo291a((Subscriber<? super R>) null);
                    return;
                }
                try {
                    U apply = this.f36585f.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
                    this.f39730a.mo291a((Subscriber<? super R>) apply);
                } catch (Throwable th) {
                    m4739b(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public U poll() throws Exception {
            T poll = this.f39732c.poll();
            if (poll == null) {
                return null;
            }
            U apply = this.f36585f.apply(poll);
            ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
            return apply;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4740b(i);
        }
    }
}
