package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18587w;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.Callable;

@AbstractC17757d
/* renamed from: io.reactivex.internal.operators.mixed.a */
/* loaded from: classes.dex */
final class C18189a {
    private C18189a() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> boolean m16786a(Object obj, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar, AbstractC17785d dVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        AbstractC17814g gVar = null;
        try {
            Object obj2 = (Object) ((Callable) obj).call();
            if (obj2 != 0) {
                gVar = (AbstractC17814g) C17871a.m16931a(hVar.apply(obj2), "The mapper returned a null CompletableSource");
            }
            if (gVar == null) {
                EmptyDisposable.complete(dVar);
            } else {
                gVar.mo16999a(dVar);
            }
            return true;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, dVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T, R> boolean m16787a(Object obj, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar, AbstractC17742ag<? super R> agVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        AbstractC18587w wVar = null;
        try {
            Object obj2 = (Object) ((Callable) obj).call();
            if (obj2 != 0) {
                wVar = (AbstractC18587w) C17871a.m16931a(hVar.apply(obj2), "The mapper returned a null MaybeSource");
            }
            if (wVar == null) {
                EmptyDisposable.complete(agVar);
            } else {
                wVar.mo15538a(MaybeToObservable.m16800b((AbstractC17742ag) agVar));
            }
            return true;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static <T, R> boolean m16785b(Object obj, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar, AbstractC17742ag<? super R> agVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        AbstractC17761ao aoVar = null;
        try {
            Object obj2 = (Object) ((Callable) obj).call();
            if (obj2 != 0) {
                aoVar = (AbstractC17761ao) C17871a.m16931a(hVar.apply(obj2), "The mapper returned a null SingleSource");
            }
            if (aoVar == null) {
                EmptyDisposable.complete(agVar);
            } else {
                aoVar.mo17163a(SingleToObservable.m16668b((AbstractC17742ag) agVar));
            }
            return true;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
            return true;
        }
    }
}
