package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableDoOnEach<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Consumer<? super T> f36248c;

    /* renamed from: d */
    public final Consumer<? super Throwable> f36249d;

    /* renamed from: e */
    public final Action f36250e;

    /* renamed from: f */
    public final Action f36251f;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f35855b.m5745a((FlowableSubscriber) new DoOnEachConditionalSubscriber((ConditionalSubscriber) subscriber, this.f36248c, this.f36249d, this.f36250e, this.f36251f));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new DoOnEachSubscriber(subscriber, this.f36248c, this.f36249d, this.f36250e, this.f36251f));
        }
    }

    /* loaded from: classes2.dex */
    static final class DoOnEachConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* renamed from: f */
        public final Consumer<? super T> f36252f;

        /* renamed from: g */
        public final Consumer<? super Throwable> f36253g;

        /* renamed from: h */
        public final Action f36254h;

        /* renamed from: i */
        public final Action f36255i;

        public DoOnEachConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
            super(conditionalSubscriber);
            this.f36252f = consumer;
            this.f36253g = consumer2;
            this.f36254h = action;
            this.f36255i = action2;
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
                    this.f36252f.accept(t);
                    this.f39725a.mo291a((FlowableSubscriber) t);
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
                this.f36252f.accept(t);
                return this.f39725a.mo4858b(t);
            } catch (Throwable th) {
                m4743b(th);
                return false;
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber, org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39728d) {
                try {
                    this.f36254h.run();
                    this.f39728d = true;
                    this.f39725a.mo288c();
                    try {
                        this.f36255i.run();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        RxJavaPlugins.m4582b(th);
                    }
                } catch (Throwable th2) {
                    m4743b(th2);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            try {
                T poll = this.f39727c.poll();
                if (poll != null) {
                    try {
                        this.f36252f.accept(poll);
                    } catch (Throwable th) {
                        try {
                            Exceptions.m5628b(th);
                            this.f36253g.accept(th);
                            throw ExceptionHelper.m4676a(th);
                        } finally {
                            this.f36255i.run();
                        }
                    }
                } else if (this.f39729e == 1) {
                    this.f36254h.run();
                }
                return poll;
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                try {
                    this.f36253g.accept(th2);
                    throw ExceptionHelper.m4676a(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39728d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            boolean z = true;
            this.f39728d = true;
            try {
                this.f36253g.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f39725a.mo290a(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f39725a.mo290a(th);
            }
            try {
                this.f36255i.run();
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                RxJavaPlugins.m4582b(th3);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4744b(i);
        }
    }

    /* loaded from: classes2.dex */
    static final class DoOnEachSubscriber<T> extends BasicFuseableSubscriber<T, T> {

        /* renamed from: f */
        public final Consumer<? super T> f36256f;

        /* renamed from: g */
        public final Consumer<? super Throwable> f36257g;

        /* renamed from: h */
        public final Action f36258h;

        /* renamed from: i */
        public final Action f36259i;

        public DoOnEachSubscriber(Subscriber<? super T> subscriber, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
            super(subscriber);
            this.f36256f = consumer;
            this.f36257g = consumer2;
            this.f36258h = action;
            this.f36259i = action2;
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
                    this.f36256f.accept(t);
                    this.f39730a.mo291a((Subscriber<? super R>) t);
                } catch (Throwable th) {
                    m4739b(th);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39733d) {
                try {
                    this.f36258h.run();
                    this.f39733d = true;
                    this.f39730a.mo288c();
                    try {
                        this.f36259i.run();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        RxJavaPlugins.m4582b(th);
                    }
                } catch (Throwable th2) {
                    m4739b(th2);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            try {
                T poll = this.f39732c.poll();
                if (poll != null) {
                    try {
                        this.f36256f.accept(poll);
                    } catch (Throwable th) {
                        try {
                            Exceptions.m5628b(th);
                            this.f36257g.accept(th);
                            throw ExceptionHelper.m4676a(th);
                        } finally {
                            this.f36259i.run();
                        }
                    }
                } else if (this.f39734e == 1) {
                    this.f36258h.run();
                }
                return poll;
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                try {
                    this.f36257g.accept(th2);
                    throw ExceptionHelper.m4676a(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39733d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            boolean z = true;
            this.f39733d = true;
            try {
                this.f36257g.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f39730a.mo290a((Throwable) new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f39730a.mo290a(th);
            }
            try {
                this.f36259i.run();
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                RxJavaPlugins.m4582b(th3);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m4740b(i);
        }
    }
}
