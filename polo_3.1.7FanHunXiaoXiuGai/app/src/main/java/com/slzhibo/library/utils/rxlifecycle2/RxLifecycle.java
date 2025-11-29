package com.slzhibo.library.utils.rxlifecycle2;

import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import io1.reactivex.Observable;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.functions.Function;

/* loaded from: classes2.dex */
public class RxLifecycle {
    public RxLifecycle() {
        throw new AssertionError("No instances");
    }

    public static <T, R> LifecycleTransformer<T> bind(Observable<R> mVar) {
        return new LifecycleTransformer<>(mVar);
    }

    public static <T, R> LifecycleTransformer<T> bindUntilEvent(Observable<R> mVar, R r) {
        Preconditions.checkNotNull(mVar, "lifecycle == null");
        Preconditions.checkNotNull(r, "event == null");
        return bind(takeUntilEvent(mVar, r));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R> Observable<Boolean> takeUntilCorrespondingEvent(Observable<R> mVar, Function<R, R> hVar) {
        return Observable.m511a(mVar.m481d(1L).m484c((Function<? super R, ? extends R>) hVar), mVar.m487c(1L), new BiFunction<R, R, Boolean>() { // from class: com.slzhibo.library.utils.rxlifecycle2.RxLifecycle.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p481f.p482a.p483a0.BiFunction
            public Boolean apply(R r, R r2) throws Exception {
                return Boolean.valueOf(r2.equals(r));
            }
        }).m476e(Functions.RESUME_FUNCTION).m516a((AbstractC6140j) Functions.SHOULD_COMPLETE);
    }

    public static <R> Observable<R> takeUntilEvent(Observable<R> mVar, final R r) {
        return mVar.m516a((AbstractC6140j<? super R>) new AbstractC6140j<R>() { // from class: com.slzhibo.library.utils.rxlifecycle2.RxLifecycle.1
            @Override // p481f.p482a.p483a0.AbstractC6140j
            public boolean test(R r2) throws Exception {
                return r2.equals(r);
            }
        });
    }

    public static <T, R> LifecycleTransformer<T> bind(Observable<R> mVar, Function<R, R> hVar) {
        Preconditions.checkNotNull(mVar, "lifecycle == null");
        Preconditions.checkNotNull(hVar, "correspondingEvents == null");
        return bind(takeUntilCorrespondingEvent(mVar.m473g(), hVar));
    }
}
