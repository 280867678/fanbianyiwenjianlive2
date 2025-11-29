package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableDoFinally<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Action f38245b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DoFinallyObserver(observer, this.f38245b));
    }

    /* loaded from: classes2.dex */
    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38246a;

        /* renamed from: b */
        public final Action f38247b;

        /* renamed from: c */
        public Disposable f38248c;

        /* renamed from: d */
        public QueueDisposable<T> f38249d;

        /* renamed from: e */
        public boolean f38250e;

        public DoFinallyObserver(Observer<? super T> observer, Action action) {
            this.f38246a = observer;
            this.f38247b = action;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38248c, disposable)) {
                this.f38248c = disposable;
                if (disposable instanceof QueueDisposable) {
                    this.f38249d = (QueueDisposable) disposable;
                }
                this.f38246a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5079b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f38247b.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38246a.mo115c();
            m5079b();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38249d.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38248c.mo123d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f38249d.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll = this.f38249d.poll();
            if (poll == null && this.f38250e) {
                m5079b();
            }
            return poll;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38246a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38246a.mo117a(th);
            m5079b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38248c.mo124a();
            m5079b();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            QueueDisposable<T> queueDisposable = this.f38249d;
            if (queueDisposable == null || (i & 4) != 0) {
                return 0;
            }
            int a = queueDisposable.mo4461a(i);
            if (a != 0) {
                boolean z = true;
                if (a != 1) {
                    z = false;
                }
                this.f38250e = z;
            }
            return a;
        }
    }
}
