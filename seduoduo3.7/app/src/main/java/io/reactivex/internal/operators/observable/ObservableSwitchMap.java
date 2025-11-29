package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableSwitchMap<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<? extends R>> f38867b;

    /* renamed from: c */
    public final int f38868c;

    /* renamed from: d */
    public final boolean f38869d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        if (!ObservableScalarXMap.m4945a(this.f37911a, observer, this.f38867b)) {
            this.f37911a.mo4970a(new SwitchMapObserver(observer, this.f38867b, this.f38868c, this.f38869d));
        }
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final SwitchMapInnerObserver<Object, Object> f38875a = new SwitchMapInnerObserver<>(null, -1, 1);

        /* renamed from: b */
        public final Observer<? super R> f38876b;

        /* renamed from: c */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f38877c;

        /* renamed from: d */
        public final int f38878d;

        /* renamed from: e */
        public final boolean f38879e;

        /* renamed from: g */
        public volatile boolean f38881g;

        /* renamed from: h */
        public volatile boolean f38882h;

        /* renamed from: i */
        public Disposable f38883i;

        /* renamed from: k */
        public volatile long f38885k;

        /* renamed from: j */
        public final AtomicReference<SwitchMapInnerObserver<T, R>> f38884j = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicThrowable f38880f = new AtomicThrowable();

        static {
            f38875a.m4933b();
        }

        public SwitchMapObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
            this.f38876b = observer;
            this.f38877c = function;
            this.f38878d = i;
            this.f38879e = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38883i, disposable)) {
                this.f38883i = disposable;
                this.f38876b.mo119a((Disposable) this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m4931b() {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.f38884j.get();
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver3 = f38875a;
            if (switchMapInnerObserver2 != switchMapInnerObserver3 && (switchMapInnerObserver = (SwitchMapInnerObserver) this.f38884j.getAndSet(switchMapInnerObserver3)) != f38875a && switchMapInnerObserver != null) {
                switchMapInnerObserver.m4933b();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38881g) {
                this.f38881g = true;
                m4930e();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38882h;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x000f A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00e9 A[SYNTHETIC] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m4930e() {
            /*
                Method dump skipped, instructions count: 241
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSwitchMap.SwitchMapObserver.m4930e():void");
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            SwitchMapInnerObserver<T, R> switchMapInnerObserver;
            long j = this.f38885k + 1;
            this.f38885k = j;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.f38884j.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.m4933b();
            }
            try {
                ObservableSource<? extends R> apply = this.f38877c.apply(t);
                ObjectHelper.m5573a(apply, "The ObservableSource returned is null");
                ObservableSource<? extends R> observableSource = apply;
                SwitchMapInnerObserver<T, R> switchMapInnerObserver3 = new SwitchMapInnerObserver<>(this, j, this.f38878d);
                do {
                    switchMapInnerObserver = this.f38884j.get();
                    if (switchMapInnerObserver == f38875a) {
                        return;
                    }
                } while (!this.f38884j.compareAndSet(switchMapInnerObserver, switchMapInnerObserver3));
                observableSource.mo4970a(switchMapInnerObserver3);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38883i.mo124a();
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38881g || !this.f38880f.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f38879e) {
                m4931b();
            }
            this.f38881g = true;
            m4930e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38882h) {
                this.f38882h = true;
                this.f38883i.mo124a();
                m4931b();
            }
        }

        /* renamed from: a */
        public void m4932a(SwitchMapInnerObserver<T, R> switchMapInnerObserver, Throwable th) {
            if (switchMapInnerObserver.f38871b != this.f38885k || !this.f38880f.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f38879e) {
                this.f38883i.mo124a();
            }
            switchMapInnerObserver.f38874e = true;
            m4930e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SwitchMapInnerObserver<T, R> extends AtomicReference<Disposable> implements Observer<R> {

        /* renamed from: a */
        public final SwitchMapObserver<T, R> f38870a;

        /* renamed from: b */
        public final long f38871b;

        /* renamed from: c */
        public final int f38872c;

        /* renamed from: d */
        public volatile SimpleQueue<R> f38873d;

        /* renamed from: e */
        public volatile boolean f38874e;

        public SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j, int i) {
            this.f38870a = switchMapObserver;
            this.f38871b = j;
            this.f38872c = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int a = queueDisposable.mo4461a(7);
                    if (a == 1) {
                        this.f38873d = queueDisposable;
                        this.f38874e = true;
                        this.f38870a.m4930e();
                        return;
                    } else if (a == 2) {
                        this.f38873d = queueDisposable;
                        return;
                    }
                }
                this.f38873d = new SpscLinkedArrayQueue(this.f38872c);
            }
        }

        /* renamed from: b */
        public void m4933b() {
            DisposableHelper.m5617a(this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f38871b == this.f38870a.f38885k) {
                this.f38874e = true;
                this.f38870a.m4930e();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(R r) {
            if (this.f38871b == this.f38870a.f38885k) {
                if (r != null) {
                    this.f38873d.offer(r);
                }
                this.f38870a.m4930e();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38870a.m4932a(this, th);
        }
    }
}
