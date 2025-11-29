package io1.reactivex.p484b0.p489e.p491b;

import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.p484b0.p487c.ConditionalSubscriber;
import io1.reactivex.p484b0.p487c.QueueSubscription;
import io1.reactivex.p484b0.p496h.BasicFuseableConditionalSubscriber;
import io1.reactivex.p484b0.p496h.BasicFuseableSubscriber;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.f */
/* loaded from: classes2.dex */
public final class FlowableFilter<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: d */
    public final AbstractC6140j<? super T> f20585d;

    /* compiled from: FlowableFilter.java */
    /* renamed from: f.a.b0.e.b.f$a */
    /* loaded from: classes2.dex */
    public static final class C6167a<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* renamed from: g */
        public final AbstractC6140j<? super T> f20586g;

        public C6167a(ConditionalSubscriber<? super T> aVar, AbstractC6140j<? super T> jVar) {
            super(aVar);
            this.f20586g = jVar;
        }

        @Override // p481f.p482a.p484b0.p487c.ConditionalSubscriber
        /* renamed from: a */
        public boolean mo689a(T t) {
            if (this.f20754e) {
                return false;
            }
            if (this.f20755f != 0) {
                return this.f20751b.mo689a(null);
            }
            try {
                return this.f20586g.test(t) && this.f20751b.mo689a(t);
            } catch (Throwable th) {
                m639a(th);
                return true;
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!mo689a((C6167a<T>) t)) {
                this.f20752c.request(1L);
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            QueueSubscription<T> hVar = this.f20753d;
            AbstractC6140j<? super T> jVar = this.f20586g;
            while (true) {
                T poll = hVar.poll();
                if (poll == null) {
                    return null;
                }
                if (jVar.test(poll)) {
                    return poll;
                }
                if (this.f20755f == 2) {
                    hVar.request(1L);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m640a(i);
        }
    }

    /* compiled from: FlowableFilter.java */
    /* renamed from: f.a.b0.e.b.f$b */
    /* loaded from: classes2.dex */
    public static final class C6168b<T> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {

        /* renamed from: g */
        public final AbstractC6140j<? super T> f20587g;

        public C6168b(Subscriber<? super T> bVar, AbstractC6140j<? super T> jVar) {
            super(bVar);
            this.f20587g = jVar;
        }

        @Override // p481f.p482a.p484b0.p487c.ConditionalSubscriber
        /* renamed from: a */
        public boolean mo689a(T t) {
            if (this.f20759e) {
                return false;
            }
            if (this.f20760f != 0) {
                this.f20756b.onNext(null);
                return true;
            }
            try {
                boolean test = this.f20587g.test(t);
                if (test) {
                    this.f20756b.onNext(t);
                }
                return test;
            } catch (Throwable th) {
                m635a(th);
                return true;
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!mo689a((C6168b<T>) t)) {
                this.f20757c.request(1L);
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            QueueSubscription<T> hVar = this.f20758d;
            AbstractC6140j<? super T> jVar = this.f20587g;
            while (true) {
                T poll = hVar.poll();
                if (poll == null) {
                    return null;
                }
                if (jVar.test(poll)) {
                    return poll;
                }
                if (this.f20760f == 2) {
                    hVar.request(1L);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m636a(i);
        }
    }

    public FlowableFilter(Flowable<T> fVar, AbstractC6140j<? super T> jVar) {
        super(fVar);
        this.f20585d = jVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        if (bVar instanceof ConditionalSubscriber) {
            this.f20548c.m564a((FlowableSubscriber) new C6167a((ConditionalSubscriber) bVar, this.f20585d));
        } else {
            this.f20548c.m564a((FlowableSubscriber) new C6168b(bVar, this.f20585d));
        }
    }
}
