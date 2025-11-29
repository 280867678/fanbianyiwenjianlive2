package p114io.reactivex;

import p114io.reactivex.internal.functions.ObjectHelper;
import p114io.reactivex.internal.operators.completable.CompletableAmb;
import p114io.reactivex.internal.operators.completable.CompletableEmpty;
import p114io.reactivex.internal.operators.completable.CompletableError;
import p114io.reactivex.internal.operators.completable.CompletableFromUnsafeSource;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.Completable */
public abstract class Completable implements CompletableSource {
    public static Completable ambArray(CompletableSource... completableSourceArr) {
        ObjectHelper.requireNonNull(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return RxJavaPlugins.onAssembly(new CompletableAmb(completableSourceArr, null));
    }

    public static Completable complete() {
        return RxJavaPlugins.onAssembly(CompletableEmpty.INSTANCE);
    }

    public static Completable error(Throwable th) {
        ObjectHelper.requireNonNull(th, "error is null");
        return RxJavaPlugins.onAssembly(new CompletableError(th));
    }

    public static Completable wrap(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "source is null");
        if (completableSource instanceof Completable) {
            return RxJavaPlugins.onAssembly((Completable) completableSource);
        }
        return RxJavaPlugins.onAssembly(new CompletableFromUnsafeSource(completableSource));
    }
}
