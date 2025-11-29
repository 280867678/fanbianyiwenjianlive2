package com.tomatolive.library.http.function;

import com.tomatolive.library.http.exception.ExceptionEngine;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.p468c.AbstractC17774h;

/* loaded from: classes3.dex */
public class HttpResultFunction<T> implements AbstractC17774h<Throwable, AbstractC18590z<T>> {
    public AbstractC18590z<T> apply(@AbstractC17758e Throwable th) {
        return AbstractC18590z.m15357a((Throwable) ExceptionEngine.handleException(th));
    }
}
