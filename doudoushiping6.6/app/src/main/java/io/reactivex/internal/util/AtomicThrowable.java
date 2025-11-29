package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th) {
        return ExceptionHelper.m16587a(this, th);
    }

    public Throwable terminate() {
        return ExceptionHelper.m16588a(this);
    }

    public boolean isTerminated() {
        return get() == ExceptionHelper.f58984a;
    }
}
