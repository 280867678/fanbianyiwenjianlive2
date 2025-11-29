package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ScalarXMapZHelper {
    public ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T> boolean m5142a(Object obj, Function<? super T, ? extends CompletableSource> function, CompletableObserver completableObserver) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        CompletableSource completableSource = null;
        try {
            Object obj2 = (Object) ((Callable) obj).call();
            if (obj2 != 0) {
                CompletableSource apply = function.apply(obj2);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                completableSource = apply;
            }
            if (completableSource == null) {
                EmptyDisposable.m5611a(completableObserver);
            } else {
                completableSource.mo5750a(completableObserver);
            }
            return true;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5608a(th, completableObserver);
            return true;
        }
    }

    /* renamed from: b */
    public static <T, R> boolean m5140b(Object obj, Function<? super T, ? extends SingleSource<? extends R>> function, Observer<? super R> observer) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        SingleSource<? extends R> singleSource = null;
        try {
            Object obj2 = (Object) ((Callable) obj).call();
            if (obj2 != 0) {
                SingleSource<? extends R> apply = function.apply(obj2);
                ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                singleSource = apply;
            }
            if (singleSource == null) {
                EmptyDisposable.m5609a(observer);
            } else {
                singleSource.mo5655a(SingleToObservable.m4827c((Observer) observer));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
            return true;
        }
    }

    /* renamed from: a */
    public static <T, R> boolean m5141a(Object obj, Function<? super T, ? extends MaybeSource<? extends R>> function, Observer<? super R> observer) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        MaybeSource<? extends R> maybeSource = null;
        try {
            Object obj2 = (Object) ((Callable) obj).call();
            if (obj2 != 0) {
                MaybeSource<? extends R> apply = function.apply(obj2);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                maybeSource = apply;
            }
            if (maybeSource == null) {
                EmptyDisposable.m5609a(observer);
            } else {
                maybeSource.mo5723a(MaybeToObservable.m5202c((Observer) observer));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
            return true;
        }
    }
}
