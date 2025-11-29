package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableDistinct<T, K> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super T, K> f36220c;

    /* renamed from: d */
    public final Callable<? extends Collection<? super K>> f36221d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        try {
            Collection<? super K> call = this.f36221d.call();
            ObjectHelper.m5573a(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f35855b.m5745a((FlowableSubscriber) new DistinctSubscriber(subscriber, this.f36220c, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class DistinctSubscriber<T, K> extends BasicFuseableSubscriber<T, T> {

        /* renamed from: f */
        public final Collection<? super K> f36222f;

        /* renamed from: g */
        public final Function<? super T, K> f36223g;

        public DistinctSubscriber(Subscriber<? super T> subscriber, Function<? super T, K> function, Collection<? super K> collection) {
            super(subscriber);
            this.f36223g = function;
            this.f36222f = collection;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39733d) {
                if (this.f39734e == 0) {
                    try {
                        K apply = this.f36223g.apply(t);
                        ObjectHelper.m5573a(apply, "The keySelector returned a null key");
                        if (this.f36222f.add(apply)) {
                            this.f39730a.mo291a((Subscriber<? super R>) t);
                        } else {
                            this.f39731b.mo287c(1L);
                        }
                    } catch (Throwable th) {
                        m4739b(th);
                    }
                } else {
                    this.f39730a.mo291a((Subscriber<? super R>) null);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39733d) {
                this.f39733d = true;
                this.f36222f.clear();
                this.f39730a.mo288c();
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36222f.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll;
            while (true) {
                poll = this.f39732c.poll();
                if (poll == null) {
                    break;
                }
                Collection<? super K> collection = this.f36222f;
                Object obj = (K) this.f36223g.apply(poll);
                ObjectHelper.m5573a(obj, "The keySelector returned a null key");
                if (collection.add(obj)) {
                    break;
                } else if (this.f39734e == 2) {
                    this.f39731b.mo287c(1L);
                }
            }
            return poll;
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39733d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39733d = true;
            this.f36222f.clear();
            this.f39730a.mo290a(th);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4740b(i);
        }
    }
}
