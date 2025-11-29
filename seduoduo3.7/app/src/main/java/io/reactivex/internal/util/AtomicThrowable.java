package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    /* renamed from: a */
    public boolean m4696a(Throwable th) {
        return ExceptionHelper.m4674a(this, th);
    }

    /* renamed from: b */
    public Throwable m4695b() {
        return ExceptionHelper.m4675a(this);
    }
}
