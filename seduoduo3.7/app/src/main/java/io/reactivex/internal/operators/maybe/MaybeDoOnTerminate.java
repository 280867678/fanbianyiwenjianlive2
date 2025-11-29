package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

/* loaded from: classes2.dex */
public final class MaybeDoOnTerminate<T> extends Maybe<T> {

    /* renamed from: a */
    public final MaybeSource<T> f37468a;

    /* renamed from: b */
    public final Action f37469b;

    /* loaded from: classes2.dex */
    final class DoOnTerminate implements MaybeObserver<T> {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37470a;

        public DoOnTerminate(MaybeObserver<? super T> maybeObserver) {
            this.f37470a = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            this.f37470a.mo4502a(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                MaybeDoOnTerminate.this.f37469b.run();
                this.f37470a.mo4496c(t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37470a.mo4500a(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            try {
                MaybeDoOnTerminate.this.f37469b.run();
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f37470a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            try {
                MaybeDoOnTerminate.this.f37469b.run();
                this.f37470a.mo4497c();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37470a.mo4500a(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37468a.mo5723a(new DoOnTerminate(maybeObserver));
    }
}
