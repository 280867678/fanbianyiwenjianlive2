package io.reactivex.internal.operators.flowable;

import android.support.p004v7.widget.RecyclerView;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p489e.p491b.AbstractFlowableWithUpstream;
import io1.reactivex.p484b0.p497i.BackpressureHelper;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureDrop<T> extends AbstractFlowableWithUpstream<T, T> implements Consumer<T> {

    /* renamed from: d */
    public final Consumer<? super T> f21153d = this;

    /* loaded from: classes2.dex */
    public static final class BackpressureDropSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, AbstractC6273c {
        public static final long serialVersionUID = -6246093802440953054L;
        public boolean done;
        public final Subscriber<? super T> downstream;
        public final Consumer<? super T> onDrop;
        public AbstractC6273c upstream;

        public BackpressureDropSubscriber(Subscriber<? super T> bVar, Consumer<? super T> eVar) {
            this.downstream = bVar;
            this.onDrop = eVar;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // p522h.p534b.Subscriber
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.m586b(th);
                return;
            }
            this.done = true;
            this.downstream.onError(th);
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!this.done) {
                if (get() != 0) {
                    this.downstream.onNext(t);
                    BackpressureHelper.m626b(this, 1L);
                    return;
                }
                try {
                    this.onDrop.accept(t);
                } catch (Throwable th) {
                    Exceptions.m440b(th);
                    cancel();
                    onError(th);
                }
            }
        }

        @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
        public void onSubscribe(AbstractC6273c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(RecyclerView.FOREVER_NS);
            }
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                BackpressureHelper.m627a(this, j);
            }
        }
    }

    public FlowableOnBackpressureDrop(Flowable<T> fVar) {
        super(fVar);
    }

    @Override // p481f.p482a.p483a0.Consumer
    public void accept(T t) {
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f20548c.m564a((FlowableSubscriber) new BackpressureDropSubscriber(bVar, this.f21153d));
    }
}
