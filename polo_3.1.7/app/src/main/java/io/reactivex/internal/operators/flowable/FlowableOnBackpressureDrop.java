package io.reactivex.internal.operators.flowable;

import android.support.v7.widget.RecyclerView;
import f.a.a0.e;
import f.a.b0.e.b.a;
import f.a.f;
import f.a.g;
import h.b.b;
import h.b.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureDrop<T> extends a<T, T> implements e<T> {

    /* renamed from: d  reason: collision with root package name */
    public final e<? super T> f14836d = this;

    /* loaded from: classes2.dex */
    public static final class BackpressureDropSubscriber<T> extends AtomicLong implements g<T>, c {
        public static final long serialVersionUID = -6246093802440953054L;
        public boolean done;
        public final b<? super T> downstream;
        public final e<? super T> onDrop;
        public c upstream;

        public BackpressureDropSubscriber(b<? super T> bVar, e<? super T> eVar) {
            this.downstream = bVar;
            this.onDrop = eVar;
        }

        @Override // h.b.c
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // h.b.b
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }

        @Override // h.b.b
        public void onError(Throwable th) {
            if (this.done) {
                f.a.e0.a.b(th);
                return;
            }
            this.done = true;
            this.downstream.onError(th);
        }

        @Override // h.b.b
        public void onNext(T t) {
            if (!this.done) {
                if (get() != 0) {
                    this.downstream.onNext(t);
                    f.a.b0.i.b.b(this, 1L);
                    return;
                }
                try {
                    this.onDrop.accept(t);
                } catch (Throwable th) {
                    f.a.z.a.b(th);
                    cancel();
                    onError(th);
                }
            }
        }

        @Override // f.a.g, h.b.b
        public void onSubscribe(c cVar) {
            if (SubscriptionHelper.validate(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.onSubscribe(this);
                cVar.request(RecyclerView.FOREVER_NS);
            }
        }

        @Override // h.b.c
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                f.a.b0.i.b.a(this, j);
            }
        }
    }

    public FlowableOnBackpressureDrop(f<T> fVar) {
        super(fVar);
    }

    @Override // f.a.a0.e
    public void accept(T t) {
    }

    @Override // f.a.f
    public void b(b<? super T> bVar) {
        this.f14285c.a((g) new BackpressureDropSubscriber(bVar, this.f14836d));
    }
}
