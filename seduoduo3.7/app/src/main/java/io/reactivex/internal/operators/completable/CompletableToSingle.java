package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class CompletableToSingle<T> extends Single<T> {

    /* renamed from: a */
    public final CompletableSource f35843a;

    /* renamed from: b */
    public final Callable<? extends T> f35844b;

    /* renamed from: c */
    public final T f35845c;

    /* loaded from: classes2.dex */
    final class ToSingle implements CompletableObserver {

        /* renamed from: a */
        public final SingleObserver<? super T> f35846a;

        public ToSingle(SingleObserver<? super T> singleObserver) {
            this.f35846a = singleObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35846a.mo4475a(th);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            T call;
            CompletableToSingle completableToSingle = CompletableToSingle.this;
            Callable<? extends T> callable = completableToSingle.f35844b;
            if (callable != null) {
                try {
                    call = callable.call();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35846a.mo4475a(th);
                    return;
                }
            } else {
                call = completableToSingle.f35845c;
            }
            if (call == null) {
                this.f35846a.mo4475a(new NullPointerException("The value supplied is null"));
            } else {
                this.f35846a.mo4472c(call);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35846a.mo4477a(disposable);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f35843a.mo5750a(new ToSingle(singleObserver));
    }
}
