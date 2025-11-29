package com.slzhibo.library.http.function;

import com.slzhibo.library.http.exception.ExceptionEngine;
import p114io.reactivex.Observable;
import p114io.reactivex.functions.Function;

public class HttpResultFunction<T> implements Function<Throwable, Observable<T>> {
    public Observable<T> apply(Throwable th) {
        return Observable.error(ExceptionEngine.handleException(th));
    }
}
