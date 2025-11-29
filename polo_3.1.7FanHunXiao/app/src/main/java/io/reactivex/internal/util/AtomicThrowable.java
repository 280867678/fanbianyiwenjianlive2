package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    public static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th) {
        return ExceptionHelper.m103a(this, th);
    }

    public boolean isTerminated() {
        return get() == ExceptionHelper.f21241a;
    }

    public Throwable terminate() {
        return ExceptionHelper.m104a(this);
    }
}
