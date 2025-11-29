package com.slzhibo.library.http.function;

import com.slzhibo.library.http.exception.ExceptionEngine;
import p481f.p482a.Observable;
import p481f.p482a.p483a0.Function;

/* loaded from: classes2.dex */
public class HttpResultFunction<T> implements Function<Throwable, Observable<T>> {
    public Observable<T> apply(Throwable th) {
        return Observable.m502a((Throwable) ExceptionEngine.handleException(th));
    }
}
