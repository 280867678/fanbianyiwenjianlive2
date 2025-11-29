package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ObservableFromIterable<T> extends Observable<T> {

    /* renamed from: a */
    public final Iterable<? extends T> f38376a;

    /* loaded from: classes2.dex */
    static final class FromIterableDisposable<T> extends BasicQueueDisposable<T> {

        /* renamed from: a */
        public final Observer<? super T> f38377a;

        /* renamed from: b */
        public final Iterator<? extends T> f38378b;

        /* renamed from: c */
        public volatile boolean f38379c;

        /* renamed from: d */
        public boolean f38380d;

        /* renamed from: e */
        public boolean f38381e;

        /* renamed from: f */
        public boolean f38382f;

        public FromIterableDisposable(Observer<? super T> observer, Iterator<? extends T> it) {
            this.f38377a = observer;
            this.f38378b = it;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f38380d = true;
            return 1;
        }

        /* renamed from: b */
        public void m5050b() {
            while (!mo123d()) {
                try {
                    T next = this.f38378b.next();
                    ObjectHelper.m5573a((Object) next, "The iterator returned a null value");
                    this.f38377a.mo118a((Observer<? super T>) next);
                    if (!mo123d()) {
                        try {
                            if (!this.f38378b.hasNext()) {
                                if (!mo123d()) {
                                    this.f38377a.mo115c();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            this.f38377a.mo117a(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f38377a.mo117a(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38381e = true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38379c;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f38381e;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() {
            if (this.f38381e) {
                return null;
            }
            if (!this.f38382f) {
                this.f38382f = true;
            } else if (!this.f38378b.hasNext()) {
                this.f38381e = true;
                return null;
            }
            T next = this.f38378b.next();
            ObjectHelper.m5573a((Object) next, "The iterator returned a null value");
            return next;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38379c = true;
        }
    }

    public ObservableFromIterable(Iterable<? extends T> iterable) {
        this.f38376a = iterable;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        try {
            Iterator<? extends T> it = this.f38376a.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.m5609a(observer);
                    return;
                }
                FromIterableDisposable fromIterableDisposable = new FromIterableDisposable(observer, it);
                observer.mo119a((Disposable) fromIterableDisposable);
                if (!fromIterableDisposable.f38380d) {
                    fromIterableDisposable.m5050b();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5606a(th, observer);
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            EmptyDisposable.m5606a(th2, observer);
        }
    }
}
