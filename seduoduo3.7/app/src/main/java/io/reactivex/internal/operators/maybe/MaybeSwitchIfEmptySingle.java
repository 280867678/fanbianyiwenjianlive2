package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeSwitchIfEmptySingle<T> extends Single<T> implements HasUpstreamMaybeSource<T> {

    /* renamed from: a */
    public final MaybeSource<T> f37629a;

    /* renamed from: b */
    public final SingleSource<? extends T> f37630b;

    /* loaded from: classes2.dex */
    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f37631a;

        /* renamed from: b */
        public final SingleSource<? extends T> f37632b;

        /* loaded from: classes2.dex */
        static final class OtherSingleObserver<T> implements SingleObserver<T> {

            /* renamed from: a */
            public final SingleObserver<? super T> f37633a;

            /* renamed from: b */
            public final AtomicReference<Disposable> f37634b;

            public OtherSingleObserver(SingleObserver<? super T> singleObserver, AtomicReference<Disposable> atomicReference) {
                this.f37633a = singleObserver;
                this.f37634b = atomicReference;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this.f37634b, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(T t) {
                this.f37633a.mo4472c(t);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f37633a.mo4475a(th);
            }
        }

        public SwitchIfEmptyMaybeObserver(SingleObserver<? super T> singleObserver, SingleSource<? extends T> singleSource) {
            this.f37631a = singleObserver;
            this.f37632b = singleSource;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37631a.mo4472c(t);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f37631a.mo4477a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            Disposable disposable = get();
            if (disposable != DisposableHelper.DISPOSED && compareAndSet(disposable, null)) {
                this.f37632b.mo5655a(new OtherSingleObserver(this.f37631a, this));
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37631a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f37629a.mo5723a(new SwitchIfEmptyMaybeObserver(singleObserver, this.f37630b));
    }
}
