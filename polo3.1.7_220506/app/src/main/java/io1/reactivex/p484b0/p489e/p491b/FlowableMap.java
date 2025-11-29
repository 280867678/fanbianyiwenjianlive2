package io1.reactivex.p484b0.p489e.p491b;

import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.Function;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p487c.ConditionalSubscriber;
import io1.reactivex.p484b0.p496h.BasicFuseableConditionalSubscriber;
import io1.reactivex.p484b0.p496h.BasicFuseableSubscriber;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.i */
/* loaded from: classes2.dex */
public final class FlowableMap<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: d */
    public final Function<? super T, ? extends U> f20592d;

    /* compiled from: FlowableMap.java */
    /* renamed from: f.a.b0.e.b.i$a */
    /* loaded from: classes2.dex */
    public static final class C6170a<T, U> extends BasicFuseableConditionalSubscriber<T, U> {

        /* renamed from: g */
        public final Function<? super T, ? extends U> f20593g;

        public C6170a(ConditionalSubscriber<? super U> aVar, Function<? super T, ? extends U> hVar) {
            super(aVar);
            this.f20593g = hVar;
        }

        @Override // p481f.p482a.p484b0.p487c.ConditionalSubscriber
        /* renamed from: a */
        public boolean mo689a(T t) {
            if (this.f20754e) {
                return false;
            }
            try {
                Object apply = this.f20593g.apply(t);
                ObjectHelper.m694a(apply, "The mapper function returned a null value.");
                return this.f20751b.mo689a(apply);
            } catch (Throwable th) {
                m639a(th);
                return true;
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
                    Object apply = this.f20593g.apply(t);
                    ObjectHelper.m694a(apply, "The mapper function returned a null value.");
                    this.f20751b.onNext(apply);
                } catch (Throwable th) {
                    m639a(th);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public U poll() throws Exception {
            T poll = this.f20753d.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.f20593g.apply(poll);
            ObjectHelper.m694a(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m640a(i);
        }
    }

    /* compiled from: FlowableMap.java */
    /* renamed from: f.a.b0.e.b.i$b */
    /* loaded from: classes2.dex */
    public static final class C6171b<T, U> extends BasicFuseableSubscriber<T, U> {

        /* renamed from: g */
        public final Function<? super T, ? extends U> f20594g;

        public C6171b(Subscriber<? super U> bVar, Function<? super T, ? extends U> hVar) {
            super(bVar);
            this.f20594g = hVar;
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            if (!this.f20759e) {
                if (this.f20760f != 0) {
                    this.f20756b.onNext(null);
                    return;
                }
                try {
                    Object apply = this.f20594g.apply(t);
                    ObjectHelper.m694a(apply, "The mapper function returned a null value.");
                    this.f20756b.onNext(apply);
                } catch (Throwable th) {
                    m635a(th);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public U poll() throws Exception {
            T poll = this.f20758d.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.f20594g.apply(poll);
            ObjectHelper.m694a(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m636a(i);
        }
    }

    public FlowableMap(Flowable<T> fVar, Function<? super T, ? extends U> hVar) {
        super(fVar);
        this.f20592d = hVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super U> bVar) {
        if (bVar instanceof ConditionalSubscriber) {
            this.f20548c.m564a((FlowableSubscriber) new C6170a((ConditionalSubscriber) bVar, this.f20592d));
        } else {
            this.f20548c.m564a((FlowableSubscriber) new C6171b(bVar, this.f20592d));
        }
    }
}
