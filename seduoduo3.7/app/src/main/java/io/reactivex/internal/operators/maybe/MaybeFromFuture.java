package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class MaybeFromFuture<T> extends Maybe<T> {

    /* renamed from: a */
    public final Future<? extends T> f37549a;

    /* renamed from: b */
    public final long f37550b;

    /* renamed from: c */
    public final TimeUnit f37551c;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        Object obj;
        Disposable b = Disposables.m5639b();
        maybeObserver.mo4502a(b);
        if (!b.mo123d()) {
            try {
                if (this.f37550b <= 0) {
                    obj = (T) this.f37549a.get();
                } else {
                    obj = (T) this.f37549a.get(this.f37550b, this.f37551c);
                }
                if (b.mo123d()) {
                    return;
                }
                if (obj == null) {
                    maybeObserver.mo4497c();
                } else {
                    maybeObserver.mo4496c(obj);
                }
            } catch (Throwable th) {
                th = th;
                if (th instanceof ExecutionException) {
                    th = th.getCause();
                }
                Exceptions.m5628b(th);
                if (!b.mo123d()) {
                    maybeObserver.mo4500a(th);
                }
            }
        }
    }
}
