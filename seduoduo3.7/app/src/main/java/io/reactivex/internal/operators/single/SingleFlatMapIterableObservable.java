package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class SingleFlatMapIterableObservable<T, R> extends Observable<R> {

    /* renamed from: a */
    public final SingleSource<T> f39472a;

    /* renamed from: b */
    public final Function<? super T, ? extends Iterable<? extends R>> f39473b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f39472a.mo5655a(new FlatMapIterableObserver(observer, this.f39473b));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements SingleObserver<T> {

        /* renamed from: a */
        public final Observer<? super R> f39474a;

        /* renamed from: b */
        public final Function<? super T, ? extends Iterable<? extends R>> f39475b;

        /* renamed from: c */
        public Disposable f39476c;

        /* renamed from: d */
        public volatile Iterator<? extends R> f39477d;

        /* renamed from: e */
        public volatile boolean f39478e;

        /* renamed from: f */
        public boolean f39479f;

        public FlatMapIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.f39474a = observer;
            this.f39475b = function;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39476c, disposable)) {
                this.f39476c = disposable;
                this.f39474a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            Observer<? super R> observer = this.f39474a;
            try {
                Iterator<? extends R> it = this.f39475b.apply(t).iterator();
                if (!it.hasNext()) {
                    observer.mo115c();
                } else if (this.f39479f) {
                    this.f39477d = it;
                    observer.mo118a((Observer<? super R>) null);
                    observer.mo115c();
                } else {
                    while (!this.f39478e) {
                        try {
                            observer.mo118a((Observer<? super R>) ((R) it.next()));
                            if (!this.f39478e) {
                                try {
                                    if (!it.hasNext()) {
                                        observer.mo115c();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    observer.mo117a(th);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            observer.mo117a(th2);
                            return;
                        }
                    }
                }
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                this.f39474a.mo117a(th3);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f39477d = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39478e;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f39477d == null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f39477d;
            if (it == null) {
                return null;
            }
            R next = it.next();
            ObjectHelper.m5573a(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f39477d = null;
            }
            return next;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39476c = DisposableHelper.DISPOSED;
            this.f39474a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39478e = true;
            this.f39476c.mo124a();
            this.f39476c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f39479f = true;
            return 2;
        }
    }
}
