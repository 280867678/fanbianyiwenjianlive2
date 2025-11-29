package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class MaybeFlatMapIterableObservable<T, R> extends Observable<R> {

    /* renamed from: a */
    public final MaybeSource<T> f37512a;

    /* renamed from: b */
    public final Function<? super T, ? extends Iterable<? extends R>> f37513b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f37512a.mo5723a(new FlatMapIterableObserver(observer, this.f37513b));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicQueueDisposable<R> implements MaybeObserver<T> {

        /* renamed from: a */
        public final Observer<? super R> f37514a;

        /* renamed from: b */
        public final Function<? super T, ? extends Iterable<? extends R>> f37515b;

        /* renamed from: c */
        public Disposable f37516c;

        /* renamed from: d */
        public volatile Iterator<? extends R> f37517d;

        /* renamed from: e */
        public volatile boolean f37518e;

        /* renamed from: f */
        public boolean f37519f;

        public FlatMapIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.f37514a = observer;
            this.f37515b = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37516c, disposable)) {
                this.f37516c = disposable;
                this.f37514a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            Observer<? super R> observer = this.f37514a;
            try {
                Iterator<? extends R> it = this.f37515b.apply(t).iterator();
                if (!it.hasNext()) {
                    observer.mo115c();
                    return;
                }
                this.f37517d = it;
                if (this.f37519f) {
                    observer.mo118a((Observer<? super R>) null);
                    observer.mo115c();
                    return;
                }
                while (!this.f37518e) {
                    try {
                        observer.mo118a((Observer<? super R>) ((R) it.next()));
                        if (!this.f37518e) {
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
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                observer.mo117a(th3);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f37517d = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37518e;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f37517d == null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f37517d;
            if (it == null) {
                return null;
            }
            R next = it.next();
            ObjectHelper.m5573a(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f37517d = null;
            }
            return next;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37516c = DisposableHelper.DISPOSED;
            this.f37514a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37518e = true;
            this.f37516c.mo124a();
            this.f37516c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f37519f = true;
            return 2;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37514a.mo115c();
        }
    }
}
