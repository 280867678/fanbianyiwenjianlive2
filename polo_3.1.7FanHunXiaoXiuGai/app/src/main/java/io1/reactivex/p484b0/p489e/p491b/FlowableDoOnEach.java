package io1.reactivex.p484b0.p489e.p491b;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p487c.ConditionalSubscriber;
import io1.reactivex.p484b0.p496h.BasicFuseableConditionalSubscriber;
import io1.reactivex.p484b0.p496h.BasicFuseableSubscriber;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.c */
/* loaded from: classes2.dex */
public final class FlowableDoOnEach<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: d */
    public final Consumer<? super T> f20564d;

    /* renamed from: e */
    public final Consumer<? super Throwable> f20565e;

    /* renamed from: f */
    public final Action f20566f;

    /* renamed from: g */
    public final Action f20567g;

    /* compiled from: FlowableDoOnEach.java */
    /* renamed from: f.a.b0.e.b.c$a */
    /* loaded from: classes2.dex */
    public static final class C6164a<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* renamed from: g */
        public final Consumer<? super T> f20568g;

        /* renamed from: h */
        public final Consumer<? super Throwable> f20569h;

        /* renamed from: i */
        public final Action f20570i;

        /* renamed from: j */
        public final Action f20571j;

        public C6164a(ConditionalSubscriber<? super T> aVar, Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar2, Action aVar3) {
            super(aVar);
            this.f20568g = eVar;
            this.f20569h = eVar2;
            this.f20570i = aVar2;
            this.f20571j = aVar3;
        }

        @Override // p481f.p482a.p484b0.p487c.ConditionalSubscriber
        /* renamed from: a */
        public boolean mo689a(T t) {
            if (this.f20754e) {
                return false;
            }
            try {
                this.f20568g.accept(t);
                return this.f20751b.mo689a(t);
            } catch (Throwable th) {
                m639a(th);
                return false;
            }
        }

        @Override // p481f.p482a.p484b0.p496h.BasicFuseableConditionalSubscriber, p522h.p534b.Subscriber
        public void onComplete() {
            if (!this.f20754e) {
                try {
                    this.f20570i.run();
                    this.f20754e = true;
                    this.f20751b.onComplete();
                    try {
                        this.f20571j.run();
                    } catch (Throwable th) {
                        Exceptions.m440b(th);
                        RxJavaPlugins.m586b(th);
                    }
                } catch (Throwable th2) {
                    m639a(th2);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p496h.BasicFuseableConditionalSubscriber, p522h.p534b.Subscriber
        public void onError(Throwable th) {
            if (this.f20754e) {
                RxJavaPlugins.m586b(th);
                return;
            }
            boolean z = true;
            this.f20754e = true;
            try {
                this.f20569h.accept(th);
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                this.f20751b.onError(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f20751b.onError(th);
            }
            try {
                this.f20571j.run();
            } catch (Throwable th3) {
                Exceptions.m440b(th3);
                RxJavaPlugins.m586b(th3);
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!this.f20754e) {
                if (this.f20755f != 0) {
                    this.f20751b.onNext(null);
                    return;
                }
                try {
                    this.f20568g.accept(t);
                    this.f20751b.onNext(t);
                } catch (Throwable th) {
                    m639a(th);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            try {
                T poll = this.f20753d.poll();
                if (poll != null) {
                    try {
                        this.f20568g.accept(poll);
                    } catch (Throwable th) {
                        try {
                            Exceptions.m440b(th);
                            this.f20569h.accept(th);
                            throw ExceptionHelper.m105a(th);
                        } finally {
                            this.f20571j.run();
                        }
                    }
                } else if (this.f20755f == 1) {
                    this.f20570i.run();
                }
                return poll;
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                try {
                    this.f20569h.accept(th2);
                    throw ExceptionHelper.m105a(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m640a(i);
        }
    }

    /* compiled from: FlowableDoOnEach.java */
    /* renamed from: f.a.b0.e.b.c$b */
    /* loaded from: classes2.dex */
    public static final class C6165b<T> extends BasicFuseableSubscriber<T, T> {

        /* renamed from: g */
        public final Consumer<? super T> f20572g;

        /* renamed from: h */
        public final Consumer<? super Throwable> f20573h;

        /* renamed from: i */
        public final Action f20574i;

        /* renamed from: j */
        public final Action f20575j;

        public C6165b(Subscriber<? super T> bVar, Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Action aVar2) {
            super(bVar);
            this.f20572g = eVar;
            this.f20573h = eVar2;
            this.f20574i = aVar;
            this.f20575j = aVar2;
        }

        @Override // p481f.p482a.p484b0.p496h.BasicFuseableSubscriber, p522h.p534b.Subscriber
        public void onComplete() {
            if (!this.f20759e) {
                try {
                    this.f20574i.run();
                    this.f20759e = true;
                    this.f20756b.onComplete();
                    try {
                        this.f20575j.run();
                    } catch (Throwable th) {
                        Exceptions.m440b(th);
                        RxJavaPlugins.m586b(th);
                    }
                } catch (Throwable th2) {
                    m635a(th2);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p496h.BasicFuseableSubscriber, p522h.p534b.Subscriber
        public void onError(Throwable th) {
            if (this.f20759e) {
                RxJavaPlugins.m586b(th);
                return;
            }
            boolean z = true;
            this.f20759e = true;
            try {
                this.f20573h.accept(th);
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                this.f20756b.onError(new CompositeException(th, th2));
                z = false;
            }
            if (z) {
                this.f20756b.onError(th);
            }
            try {
                this.f20575j.run();
            } catch (Throwable th3) {
                Exceptions.m440b(th3);
                RxJavaPlugins.m586b(th3);
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!this.f20759e) {
                if (this.f20760f != 0) {
                    this.f20756b.onNext(null);
                    return;
                }
                try {
                    this.f20572g.accept(t);
                    this.f20756b.onNext(t);
                } catch (Throwable th) {
                    m635a(th);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            try {
                T poll = this.f20758d.poll();
                if (poll != null) {
                    try {
                        this.f20572g.accept(poll);
                    } catch (Throwable th) {
                        try {
                            Exceptions.m440b(th);
                            this.f20573h.accept(th);
                            throw ExceptionHelper.m105a(th);
                        } finally {
                            this.f20575j.run();
                        }
                    }
                } else if (this.f20760f == 1) {
                    this.f20574i.run();
                }
                return poll;
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                try {
                    this.f20573h.accept(th2);
                    throw ExceptionHelper.m105a(th2);
                } catch (Throwable th3) {
                    throw new CompositeException(th2, th3);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m636a(i);
        }
    }

    public FlowableDoOnEach(Flowable<T> fVar, Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Action aVar2) {
        super(fVar);
        this.f20564d = eVar;
        this.f20565e = eVar2;
        this.f20566f = aVar;
        this.f20567g = aVar2;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        if (bVar instanceof ConditionalSubscriber) {
            this.f20548c.m564a((FlowableSubscriber) new C6164a((ConditionalSubscriber) bVar, this.f20564d, this.f20565e, this.f20566f, this.f20567g));
        } else {
            this.f20548c.m564a((FlowableSubscriber) new C6165b(bVar, this.f20564d, this.f20565e, this.f20566f, this.f20567g));
        }
    }
}
