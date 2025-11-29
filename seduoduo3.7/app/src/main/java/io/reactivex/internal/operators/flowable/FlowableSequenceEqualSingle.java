package io.reactivex.internal.operators.flowable;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqual;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* loaded from: classes2.dex */
public final class FlowableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {

    /* renamed from: a */
    public final Publisher<? extends T> f36941a;

    /* renamed from: b */
    public final Publisher<? extends T> f36942b;

    /* renamed from: c */
    public final BiPredicate<? super T, ? super T> f36943c;

    /* renamed from: d */
    public final int f36944d;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.f36944d, this.f36943c);
        singleObserver.mo4477a(equalCoordinator);
        equalCoordinator.m5298a(this.f36941a, this.f36942b);
    }

    /* loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable, FlowableSequenceEqual.EqualCoordinatorHelper {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f36945a;

        /* renamed from: b */
        public final BiPredicate<? super T, ? super T> f36946b;

        /* renamed from: c */
        public final FlowableSequenceEqual.EqualSubscriber<T> f36947c;

        /* renamed from: d */
        public final FlowableSequenceEqual.EqualSubscriber<T> f36948d;

        /* renamed from: e */
        public final AtomicThrowable f36949e = new AtomicThrowable();

        /* renamed from: f */
        public T f36950f;

        /* renamed from: g */
        public T f36951g;

        public EqualCoordinator(SingleObserver<? super Boolean> singleObserver, int i, BiPredicate<? super T, ? super T> biPredicate) {
            this.f36945a = singleObserver;
            this.f36946b = biPredicate;
            this.f36947c = new FlowableSequenceEqual.EqualSubscriber<>(this, i);
            this.f36948d = new FlowableSequenceEqual.EqualSubscriber<>(this, i);
        }

        /* renamed from: a */
        public void m5298a(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
            publisher.mo292a(this.f36947c);
            publisher2.mo292a(this.f36948d);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* renamed from: b */
        public void mo5297b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                do {
                    SimpleQueue<T> simpleQueue = this.f36947c.f36938e;
                    SimpleQueue<T> simpleQueue2 = this.f36948d.f36938e;
                    if (simpleQueue != null && simpleQueue2 != null) {
                        while (!mo123d()) {
                            if (this.f36949e.get() != null) {
                                m5295c();
                                this.f36945a.mo4475a(this.f36949e.m4695b());
                                return;
                            }
                            boolean z = this.f36947c.f36939f;
                            T t = this.f36950f;
                            if (t == null) {
                                try {
                                    t = simpleQueue.poll();
                                    this.f36950f = t;
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    m5295c();
                                    this.f36949e.m4696a(th);
                                    this.f36945a.mo4475a(this.f36949e.m4695b());
                                    return;
                                }
                            }
                            boolean z2 = t == null;
                            boolean z3 = this.f36948d.f36939f;
                            T t2 = this.f36951g;
                            if (t2 == null) {
                                try {
                                    t2 = simpleQueue2.poll();
                                    this.f36951g = t2;
                                } catch (Throwable th2) {
                                    Exceptions.m5628b(th2);
                                    m5295c();
                                    this.f36949e.m4696a(th2);
                                    this.f36945a.mo4475a(this.f36949e.m4695b());
                                    return;
                                }
                            }
                            boolean z4 = t2 == null;
                            if (z && z3 && z2 && z4) {
                                this.f36945a.mo4472c(true);
                                return;
                            } else if (z && z3 && z2 != z4) {
                                m5295c();
                                this.f36945a.mo4472c(false);
                                return;
                            } else if (!z2 && !z4) {
                                try {
                                    if (!this.f36946b.test(t, t2)) {
                                        m5295c();
                                        this.f36945a.mo4472c(false);
                                        return;
                                    }
                                    this.f36950f = null;
                                    this.f36951g = null;
                                    this.f36947c.m5299e();
                                    this.f36948d.m5299e();
                                } catch (Throwable th3) {
                                    Exceptions.m5628b(th3);
                                    m5295c();
                                    this.f36949e.m4696a(th3);
                                    this.f36945a.mo4475a(this.f36949e.m4695b());
                                    return;
                                }
                            }
                        }
                        this.f36947c.m5300d();
                        this.f36948d.m5300d();
                        return;
                    } else if (mo123d()) {
                        this.f36947c.m5300d();
                        this.f36948d.m5300d();
                        return;
                    } else if (this.f36949e.get() != null) {
                        m5295c();
                        this.f36945a.mo4475a(this.f36949e.m4695b());
                        return;
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        /* renamed from: c */
        public void m5295c() {
            this.f36947c.m5301b();
            this.f36947c.m5300d();
            this.f36948d.m5301b();
            this.f36948d.m5300d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36947c.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36947c.m5301b();
            this.f36948d.m5301b();
            if (getAndIncrement() == 0) {
                this.f36947c.m5300d();
                this.f36948d.m5300d();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* renamed from: b */
        public void mo5296b(Throwable th) {
            if (this.f36949e.m4696a(th)) {
                mo5297b();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }
}
