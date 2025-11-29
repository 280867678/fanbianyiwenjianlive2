package org.xutils.p122ex;

import java.io.IOException;

/* renamed from: org.xutils.ex.BaseException */
public class BaseException extends IOException {
    public BaseException() {
    }

    public BaseException(String str) {
        super(str);
    }

    public BaseException(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public BaseException(Throwable th) {
        super(th.getMessage());
        initCause(th);
    }
}
