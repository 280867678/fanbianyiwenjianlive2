package com.slzhibo.library.http.function;

import com.slzhibo.library.http.exception.ExceptionEngine;
import io1.reactivex.Observable;
import io1.reactivex.functions.Function;

/* loaded from: classes2.dex */
public class HttpResultFunction<T> implements Function<Throwable, Observable<T>> {
    public Observable<T> apply(Throwable th) {
        return Observable.m502a((Throwable) ExceptionEngine.handleException(th));
    }
}
