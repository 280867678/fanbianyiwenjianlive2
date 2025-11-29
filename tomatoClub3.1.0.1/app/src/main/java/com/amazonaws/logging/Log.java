package com.amazonaws.logging;

/* loaded from: classes.dex */
public interface Log {
    void a(Object obj);

    void a(Object obj, Throwable th);

    void b(Object obj);

    void b(Object obj, Throwable th);

    void c(Object obj);

    void c(Object obj, Throwable th);

    void d(Object obj);

    void e(Object obj);

    boolean isDebugEnabled();

    boolean isErrorEnabled();

    boolean isInfoEnabled();
}
