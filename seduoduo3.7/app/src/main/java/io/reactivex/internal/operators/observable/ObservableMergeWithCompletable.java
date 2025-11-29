package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableMergeWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final CompletableSource f38541b;

    /* loaded from: classes2.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38542a;

        /* renamed from: b */
        public final AtomicReference<Disposable> f38543b = new AtomicReference<>();

        /* renamed from: c */
        public final OtherObserver f38544c = new OtherObserver(this);

        /* renamed from: d */
        public final AtomicThrowable f38545d = new AtomicThrowable();

        /* renamed from: e */
        public volatile boolean f38546e;

        /* renamed from: f */
        public volatile boolean f38547f;

        /* loaded from: classes2.dex */
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final MergeWithObserver<?> f38548a;

            public OtherObserver(MergeWithObserver<?> mergeWithObserver) {
                this.f38548a = mergeWithObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f38548a.m5016b();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f38548a.m5015b(th);
            }
        }

        public MergeWithObserver(Observer<? super T> observer) {
            this.f38542a = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f38543b, disposable);
        }

        /* renamed from: b */
        public void m5015b(Throwable th) {
            DisposableHelper.m5617a(this.f38543b);
            HalfSerializer.m4671a((Observer<?>) this.f38542a, th, (AtomicInteger) this, this.f38545d);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38546e = true;
            if (this.f38547f) {
                HalfSerializer.m4670a(this.f38542a, this, this.f38545d);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f38543b.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            HalfSerializer.m4672a(this.f38542a, t, this, this.f38545d);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5617a(this.f38543b);
            HalfSerializer.m4671a((Observer<?>) this.f38542a, th, (AtomicInteger) this, this.f38545d);
        }

        /* renamed from: b */
        public void m5016b() {
            this.f38547f = true;
            if (this.f38546e) {
                HalfSerializer.m4670a(this.f38542a, this, this.f38545d);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38543b);
            DisposableHelper.m5617a(this.f38544c);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.mo119a((Disposable) mergeWithObserver);
        this.f37911a.mo4970a(mergeWithObserver);
        this.f38541b.mo5750a(mergeWithObserver.f38544c);
    }
}
