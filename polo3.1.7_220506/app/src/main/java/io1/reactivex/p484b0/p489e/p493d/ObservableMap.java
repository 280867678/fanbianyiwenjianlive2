package io1.reactivex.p484b0.p489e.p493d;

import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p488d.BasicFuseableObserver;

/* renamed from: f.a.b0.e.d.p */
/* loaded from: classes2.dex */
public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: c */
    public final Function<? super T, ? extends U> f20643c;

    /* compiled from: ObservableMap.java */
    /* renamed from: f.a.b0.e.d.p$a */
    /* loaded from: classes2.dex */
    public static final class C6181a<T, U> extends BasicFuseableObserver<T, U> {

        /* renamed from: g */
        public final Function<? super T, ? extends U> f20644g;

        public C6181a(Observer<? super U> rVar, Function<? super T, ? extends U> hVar) {
            super(rVar);
            this.f20644g = hVar;
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.f20541e) {
                if (this.f20542f != 0) {
                    this.f20538b.onNext(null);
                    return;
                }
                try {
                    Object apply = this.f20644g.apply(t);
                    ObjectHelper.m694a(apply, "The mapper function returned a null value.");
                    this.f20538b.onNext(apply);
                } catch (Throwable th) {
                    m691a(th);
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public U poll() throws Exception {
            T poll = this.f20540d.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.f20644g.apply(poll);
            ObjectHelper.m694a(u, "The mapper function returned a null value.");
            return u;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m692a(i);
        }
    }

    public ObservableMap(ObservableSource<T> pVar, Function<? super T, ? extends U> hVar) {
        super(pVar);
        this.f20643c = hVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super U> rVar) {
        this.f20595b.mo118a(new C6181a(rVar, this.f20643c));
    }
}
