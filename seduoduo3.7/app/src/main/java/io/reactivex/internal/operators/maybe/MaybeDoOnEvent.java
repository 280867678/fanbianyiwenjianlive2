package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class MaybeDoOnEvent<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final BiConsumer<? super T, ? super Throwable> f37464b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new DoOnEventMaybeObserver(maybeObserver, this.f37464b));
    }

    /* loaded from: classes2.dex */
    static final class DoOnEventMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37465a;

        /* renamed from: b */
        public final BiConsumer<? super T, ? super Throwable> f37466b;

        /* renamed from: c */
        public Disposable f37467c;

        public DoOnEventMaybeObserver(MaybeObserver<? super T> maybeObserver, BiConsumer<? super T, ? super Throwable> biConsumer) {
            this.f37465a = maybeObserver;
            this.f37466b = biConsumer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37467c.mo124a();
            this.f37467c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37467c = DisposableHelper.DISPOSED;
            try {
                this.f37466b.accept(t, null);
                this.f37465a.mo4496c(t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37465a.mo4500a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37467c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37467c, disposable)) {
                this.f37467c = disposable;
                this.f37465a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37467c = DisposableHelper.DISPOSED;
            try {
                this.f37466b.accept(null, th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f37465a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37467c = DisposableHelper.DISPOSED;
            try {
                this.f37466b.accept(null, null);
                this.f37465a.mo4497c();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37465a.mo4500a(th);
            }
        }
    }
}
