package io1.reactivex.disposables;

import io.reactivex.disposables.RunnableDisposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io1.reactivex.p484b0.p486b.Functions;
import io1.reactivex.p484b0.p486b.ObjectHelper;

/* renamed from: f.a.y.c */
/* loaded from: classes2.dex */
public final class Disposables {
    /* renamed from: a */
    public static Disposable m443a(Runnable runnable) {
        ObjectHelper.m694a(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    /* renamed from: b */
    public static Disposable m442b() {
        return m443a(Functions.f20527b);
    }

    /* renamed from: a */
    public static Disposable m444a() {
        return EmptyDisposable.INSTANCE;
    }
}
