package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.e.d.g */
/* loaded from: classes2.dex */
public final class ObservableError<T> extends Observable<T> {

    /* renamed from: b */
    public final Callable<? extends Throwable> f20623b;

    public ObservableError(Callable<? extends Throwable> callable) {
        this.f20623b = callable;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        Throwable th;
        try {
            Object call = this.f20623b.call();
            ObjectHelper.m694a(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = (Throwable) call;
        } catch (Throwable th2) {
            th = th2;
            Exceptions.m440b(th);
        }
        EmptyDisposable.error(th, rVar);
    }
}
