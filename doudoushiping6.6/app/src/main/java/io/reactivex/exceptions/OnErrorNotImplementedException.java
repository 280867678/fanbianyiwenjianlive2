package io.reactivex.exceptions;

import io.reactivex.annotations.AbstractC17755b;
import io.reactivex.annotations.AbstractC17758e;

@AbstractC17755b
/* loaded from: classes3.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    private static final long serialVersionUID = -6298857009889503852L;

    public OnErrorNotImplementedException(String str, @AbstractC17758e Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public OnErrorNotImplementedException(@AbstractC17758e Throwable th) {
        super(th != null ? th.getMessage() : null, th == null ? new NullPointerException() : th);
    }
}
