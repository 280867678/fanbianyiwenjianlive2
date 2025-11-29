package io1.reactivex.p484b0.p489e.p493d;

import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.p484b0.p488d.BasicFuseableObserver;

/* renamed from: f.a.b0.e.d.h */
/* loaded from: classes2.dex */
public final class ObservableFilter<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final AbstractC6140j<? super T> f20624c;

    /* compiled from: ObservableFilter.java */
    /* renamed from: f.a.b0.e.d.h$a */
    /* loaded from: classes2.dex */
    public static final class C6177a<T> extends BasicFuseableObserver<T, T> {

        /* renamed from: g */
        public final AbstractC6140j<? super T> f20625g;

        public C6177a(Observer<? super T> rVar, AbstractC6140j<? super T> jVar) {
            super(rVar);
            this.f20625g = jVar;
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (this.f20542f == 0) {
                try {
                    if (this.f20625g.test(t)) {
                        this.f20538b.onNext(t);
                    }
                } catch (Throwable th) {
                    m691a(th);
                }
            } else {
                this.f20538b.onNext(null);
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            T poll;
            do {
                poll = this.f20540d.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f20625g.test(poll));
            return poll;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            return m692a(i);
        }
    }

    public ObservableFilter(ObservableSource<T> pVar, AbstractC6140j<? super T> jVar) {
        super(pVar);
        this.f20624c = jVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6177a(rVar, this.f20624c));
    }
}
