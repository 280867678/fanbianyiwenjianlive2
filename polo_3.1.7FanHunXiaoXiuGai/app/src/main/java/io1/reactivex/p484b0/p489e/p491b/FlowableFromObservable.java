package io1.reactivex.p484b0.p489e.p491b;

import io1.reactivex.Flowable;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.disposables.Disposable;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.g */
/* loaded from: classes2.dex */
public final class FlowableFromObservable<T> extends Flowable<T> {

    /* renamed from: c */
    public final Observable<T> f20588c;

    /* compiled from: FlowableFromObservable.java */
    /* renamed from: f.a.b0.e.b.g$a */
    /* loaded from: classes2.dex */
    public static final class C6169a<T> implements Observer<T>, AbstractC6273c {

        /* renamed from: b */
        public final Subscriber<? super T> f20589b;

        /* renamed from: c */
        public Disposable f20590c;

        public C6169a(Subscriber<? super T> bVar) {
            this.f20589b = bVar;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            this.f20590c.dispose();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f20589b.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f20589b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.f20589b.onNext(t);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            this.f20590c = bVar;
            this.f20589b.onSubscribe(this);
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
        }
    }

    public FlowableFromObservable(Observable<T> mVar) {
        this.f20588c = mVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f20588c.mo118a((Observer) new C6169a(bVar));
    }
}
