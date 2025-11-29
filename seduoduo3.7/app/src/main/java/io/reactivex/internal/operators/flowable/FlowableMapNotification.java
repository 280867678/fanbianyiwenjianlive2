package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableMapNotification<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends R> f36586c;

    /* renamed from: d */
    public final Function<? super Throwable, ? extends R> f36587d;

    /* renamed from: e */
    public final Callable<? extends R> f36588e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new MapNotificationSubscriber(subscriber, this.f36586c, this.f36587d, this.f36588e));
    }

    /* loaded from: classes2.dex */
    static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {

        /* renamed from: e */
        public final Function<? super T, ? extends R> f36589e;

        /* renamed from: f */
        public final Function<? super Throwable, ? extends R> f36590f;

        /* renamed from: g */
        public final Callable<? extends R> f36591g;

        public MapNotificationSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends R> function, Function<? super Throwable, ? extends R> function2, Callable<? extends R> callable) {
            super(subscriber);
            this.f36589e = function;
            this.f36590f = function2;
            this.f36591g = callable;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            try {
                R apply = this.f36589e.apply(t);
                ObjectHelper.m5573a(apply, "The onNext publisher returned is null");
                this.f39777d++;
                this.f39774a.mo291a((Subscriber<? super R>) apply);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39774a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            try {
                R call = this.f36591g.call();
                ObjectHelper.m5573a(call, "The onComplete publisher returned is null");
                m4724d(call);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39774a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            try {
                R apply = this.f36590f.apply(th);
                ObjectHelper.m5573a(apply, "The onError publisher returned is null");
                m4724d(apply);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f39774a.mo290a((Throwable) new CompositeException(th, th2));
            }
        }
    }
}
