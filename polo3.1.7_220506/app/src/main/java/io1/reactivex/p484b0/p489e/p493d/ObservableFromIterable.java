package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p488d.BasicQueueDisposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.e.d.k */
/* loaded from: classes2.dex */
public final class ObservableFromIterable<T> extends Observable<T> {

    /* renamed from: b */
    public final Iterable<? extends T> f20632b;

    /* compiled from: ObservableFromIterable.java */
    /* renamed from: f.a.b0.e.d.k$a */
    /* loaded from: classes2.dex */
    public static final class C6179a<T> extends BasicQueueDisposable<T> {

        /* renamed from: b */
        public final Observer<? super T> f20633b;

        /* renamed from: c */
        public final Iterator<? extends T> f20634c;

        /* renamed from: d */
        public volatile boolean f20635d;

        /* renamed from: e */
        public boolean f20636e;

        /* renamed from: f */
        public boolean f20637f;

        /* renamed from: g */
        public boolean f20638g;

        public C6179a(Observer<? super T> rVar, Iterator<? extends T> it) {
            this.f20633b = rVar;
            this.f20634c = it;
        }

        /* renamed from: a */
        public void m687a() {
            while (!isDisposed()) {
                try {
                    Object next = this.f20634c.next();
                    ObjectHelper.m694a(next, "The iterator returned a null value");
                    this.f20633b.onNext(next);
                    if (!isDisposed()) {
                        try {
                            if (!this.f20634c.hasNext()) {
                                if (!isDisposed()) {
                                    this.f20633b.onComplete();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m440b(th);
                            this.f20633b.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m440b(th2);
                    this.f20633b.onError(th2);
                    return;
                }
            }
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public void clear() {
            this.f20637f = true;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20635d = true;
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20635d;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public boolean isEmpty() {
            return this.f20637f;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() {
            if (this.f20637f) {
                return null;
            }
            if (!this.f20638g) {
                this.f20638g = true;
            } else if (!this.f20634c.hasNext()) {
                this.f20637f = true;
                return null;
            }
            T t = (T) this.f20634c.next();
            ObjectHelper.m694a((Object) t, "The iterator returned a null value");
            return t;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f20636e = true;
            return 1;
        }
    }

    public ObservableFromIterable(Iterable<? extends T> iterable) {
        this.f20632b = iterable;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        try {
            Iterator<? extends T> it = this.f20632b.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(rVar);
                    return;
                }
                C6179a aVar = new C6179a(rVar, it);
                rVar.onSubscribe(aVar);
                if (!aVar.f20636e) {
                    aVar.m687a();
                }
            } catch (Throwable th) {
                Exceptions.m440b(th);
                EmptyDisposable.error(th, rVar);
            }
        } catch (Throwable th2) {
            Exceptions.m440b(th2);
            EmptyDisposable.error(th2, rVar);
        }
    }
}
