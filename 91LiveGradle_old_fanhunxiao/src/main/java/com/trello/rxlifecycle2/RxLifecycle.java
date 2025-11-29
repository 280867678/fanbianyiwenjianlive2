package com.trello.rxlifecycle2;

import com.trello.rxlifecycle2.internal.Preconditions;
import p114io.reactivex.Observable;
import p114io.reactivex.functions.BiFunction;
import p114io.reactivex.functions.Function;

public class RxLifecycle {
    public static <T, R> LifecycleTransformer<T> bind(Observable<R> observable) {
        return new LifecycleTransformer<>(observable);
    }

    public static <T, R> LifecycleTransformer<T> bind(Observable<R> observable, Function<R, R> function) {
        Preconditions.checkNotNull(observable, "lifecycle == null");
        Preconditions.checkNotNull(function, "correspondingEvents == null");
        return bind(takeUntilCorrespondingEvent(observable.share(), function));
    }

    private static <R> Observable<Boolean> takeUntilCorrespondingEvent(Observable<R> observable, Function<R, R> function) {
        return Observable.combineLatest(observable.take(1).map(function), observable.skip(1), new BiFunction<R, R, Boolean>() {
            /* class com.trello.rxlifecycle2.RxLifecycle.C48062 */

            @Override // p114io.reactivex.functions.BiFunction
            public Boolean apply(R r, R r2) throws Exception {
                return Boolean.valueOf(r2.equals(r));
            }
        }).onErrorReturn(Functions.RESUME_FUNCTION).filter(Functions.SHOULD_COMPLETE);
    }
}
